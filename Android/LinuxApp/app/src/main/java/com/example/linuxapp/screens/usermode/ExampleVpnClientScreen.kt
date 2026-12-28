package com.example.linuxapp.screens.usermode

import androidx.compose.runtime.Composable
import com.example.linuxapp.screens.kernel.BodyText
import com.example.linuxapp.screens.kernel.CodeBlock
import com.example.linuxapp.screens.kernel.ModuleExampleScaffold
import com.example.linuxapp.screens.kernel.SectionCard

private const val CLIENT_SOURCE = """/* vpn_client.c - minimal TUN VPN client.
 * Learning example: NO encryption. */
#include <arpa/inet.h>
#include <errno.h>
#include <fcntl.h>
#include <linux/if_tun.h>
#include <net/if.h>
#include <poll.h>
#include <pthread.h>
#include <signal.h>
#include <stdint.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <sys/eventfd.h>
#include <sys/ioctl.h>
#include <sys/socket.h>
#include <time.h>
#include <unistd.h>

#define TUN_NAME     "vpn0"
#define BUF_SIZE     2048       /* the TUN MTU is 1400 */
#define REGISTER_SEC 20         /* register again */
#define OFF_SRC      12         /* offsets in the IPv4 header */
#define OFF_DST      16

/* Registration: "VPN1", type, tunnel address, password.
 * Reply:        "VPN1", type.
 * IPv4 packets start with 4 (0x45...), 'V' is 0x56, so
 * the two cannot be confused. */
#define MAGIC        "VPN1"
#define MSG_REGISTER 1
#define MSG_ACCEPTED 2
#define MSG_REFUSED  3
#define PASS_LEN     32
#define REG_LEN      (4 + 1 + 4 + PASS_LEN)
#define REPLY_LEN    (4 + 1)

/* Address of vpn0 on this machine */
static const uint8_t LOCAL_IP[4]  = { 10, 9, 0, 2 };
/* Address by which the server knows us */
static const uint8_t TUNNEL_IP[4] = { 10, 8, 0, 2 };

static int tun_fd, udp_fd, stop_fd;
static uint8_t password[PASS_LEN];

/* ---------------------- NAT ---------------------- */

static uint16_t get16(const uint8_t *p)
{
    return (uint16_t)(p[0] << 8 | p[1]);
}

static void put16(uint8_t *p, uint16_t v)
{
    p[0] = (uint8_t)(v >> 8);
    p[1] = (uint8_t)v;
}

/* Update a checksum after a 4-byte address changed.
 * RFC 1624: HC' = ~(~HC + ~m + m') */
static void fix_checksum(uint8_t *csum, const uint8_t *from,
                         const uint8_t *to)
{
    uint32_t sum = (uint16_t)~get16(csum);

    for (int i = 0; i < 4; i += 2) {
        sum += (uint16_t)~get16(from + i);
        sum += get16(to + i);
    }
    while (sum >> 16)
        sum = (sum & 0xffff) + (sum >> 16);
    put16(csum, (uint16_t)~sum);
}

/* Size of the IPv4 header, or 0 if this is not valid IPv4 */
static size_t ipv4_header_len(const uint8_t *p, size_t len)
{
    size_t hlen;

    if (len < 20 || p[0] >> 4 != 4)
        return 0;
    hlen = (size_t)(p[0] & 0x0f) * 4;
    return hlen >= 20 && hlen <= len ? hlen : 0;
}

/* Replace the address at addr_off (OFF_SRC or OFF_DST).
 * Returns 0, or -1 if the packet must be dropped. */
static int nat_packet(uint8_t *p, size_t len, int addr_off,
                      const uint8_t *from, const uint8_t *to)
{
    size_t hlen = ipv4_header_len(p, len);
    size_t l4_len;
    uint8_t *l4;

    if (!hlen || get16(p + 2) != len ||
        memcmp(p + addr_off, from, 4) != 0)
        return -1;

    memcpy(p + addr_off, to, 4);
    fix_checksum(p + 10, from, to);

    /* Only the first fragment has a TCP/UDP/ICMP header */
    if (get16(p + 6) & 0x1fff)
        return 0;

    l4 = p + hlen;
    l4_len = len - hlen;

    switch (p[9]) {
    case IPPROTO_TCP:
        if (l4_len >= 20)
            fix_checksum(l4 + 16, from, to);
        break;
    case IPPROTO_UDP:
        /* 0 means "no checksum": leave it alone */
        if (l4_len >= 8 && get16(l4 + 6) != 0) {
            fix_checksum(l4 + 6, from, to);
            if (get16(l4 + 6) == 0)
                put16(l4 + 6, 0xffff);
        }
        break;
    case IPPROTO_ICMP:
        /* Errors (3, 11, 12) quote the packet that caused
         * them. It travelled the other way, so our address
         * is in its opposite field. The new address and the
         * new inner header checksum cancel each other out,
         * so the ICMP checksum stays correct. */
        if (l4_len >= 28 &&
            (l4[0] == 3 || l4[0] == 11 || l4[0] == 12)) {
            uint8_t *in = l4 + 8;
            int off = addr_off == OFF_SRC ? OFF_DST : OFF_SRC;

            if (ipv4_header_len(in, l4_len - 8) &&
                memcmp(in + off, from, 4) == 0) {
                memcpy(in + off, to, 4);
                fix_checksum(in + 10, from, to);
            }
        }
        break;
    }
    return 0;
}

/* ------------------ Registration ------------------ */

/* The password comes from the environment, because other
 * users can see command-line parameters */
static int load_password(void)
{
    const char *s = getenv("VPN_PASSWORD");

    if (!s || !*s || strlen(s) > PASS_LEN) {
        fprintf(stderr, "Set VPN_PASSWORD (1 to %d bytes)\n",
                PASS_LEN);
        return -1;
    }
    memcpy(password, s, strlen(s));     /* rest stays 0 */
    return 0;
}

static void build_registration(uint8_t *msg)
{
    memcpy(msg, MAGIC, 4);
    msg[4] = MSG_REGISTER;
    memcpy(msg + 5, TUNNEL_IP, 4);
    memcpy(msg + 9, password, PASS_LEN);
}

/* The type of the reply, or 0 if this is not a reply */
static int reply_type(const uint8_t *msg, ssize_t len)
{
    if (len != REPLY_LEN || memcmp(msg, MAGIC, 4) != 0)
        return 0;
    return msg[4];
}

static void send_registration(void)
{
    uint8_t msg[REG_LEN];

    build_registration(msg);
    send(udp_fd, msg, sizeof(msg), MSG_DONTWAIT);
}

/* Register and wait for the answer. UDP can lose
 * messages, so try 5 times. */
static int register_client(void)
{
    struct pollfd p = { .fd = udp_fd, .events = POLLIN };
    uint8_t buf[BUF_SIZE];

    for (int i = 0; i < 5; i++) {
        send_registration();
        while (poll(&p, 1, 1000) > 0) {
            ssize_t n = recv(udp_fd, buf, sizeof(buf),
                             MSG_DONTWAIT);

            if (n < 0) {        /* server not running? */
                sleep(1);
                break;
            }
            switch (reply_type(buf, n)) {
            case MSG_ACCEPTED:
                return 0;
            case MSG_REFUSED:
                fprintf(stderr, "Refused: check "
                        "VPN_PASSWORD\n");
                return -1;
            }
        }
    }
    fprintf(stderr, "No answer from the server\n");
    return -1;
}

/* -------------------- Workers -------------------- */

static time_t now(void)
{
    struct timespec ts;

    clock_gettime(CLOCK_MONOTONIC, &ts);
    return ts.tv_sec;
}

/* Wait for data on fd.
 * 1 = data, 0 = timeout, -1 = time to stop */
static int wait_for(int fd, int timeout_ms)
{
    struct pollfd p[2] = {
        { .fd = fd,      .events = POLLIN },
        { .fd = stop_fd, .events = POLLIN },
    };
    int n = poll(p, 2, timeout_ms);

    if (n < 0)
        return errno == EINTR ? 0 : -1;
    if (p[1].revents)
        return -1;
    return n > 0;
}

/* Applications -> TUN -> NAT -> UDP -> server */
static void *tun_to_udp(void *arg)
{
    uint8_t buf[BUF_SIZE];
    time_t registered = now();
    int r;

    (void)arg;
    while ((r = wait_for(tun_fd, 1000)) >= 0) {
        ssize_t n;

        /* Keeps the entry in our router's NAT table alive.
         * Also needed if the server restarted or our
         * public address changed. */
        if (now() - registered >= REGISTER_SEC) {
            send_registration();
            registered = now();
        }
        if (r == 0)
            continue;
        n = read(tun_fd, buf, sizeof(buf));
        if (n < 0) {
            if (errno == EAGAIN || errno == EINTR)
                continue;
            perror("read from TUN");
            kill(getpid(), SIGTERM);
            break;
        }
        /* Drops IPv6 and packets with another source */
        if (nat_packet(buf, (size_t)n, OFF_SRC,
                       LOCAL_IP, TUNNEL_IP) < 0)
            continue;
        /* A lost packet is normal: TCP will resend it */
        send(udp_fd, buf, (size_t)n, MSG_DONTWAIT);
    }
    return NULL;
}

/* Server -> UDP -> NAT -> TUN -> applications */
static void *udp_to_tun(void *arg)
{
    uint8_t buf[BUF_SIZE];
    int r;

    (void)arg;
    while ((r = wait_for(udp_fd, -1)) >= 0) {
        ssize_t n;

        if (r == 0)
            continue;
        /* recv() removes the outer IP and UDP headers.
         * An error (server not running) is temporary. */
        n = recv(udp_fd, buf, sizeof(buf), MSG_DONTWAIT);
        if (n <= 0)
            continue;
        if (reply_type(buf, n) == MSG_REFUSED)
            fprintf(stderr, "Registration refused\n");
        /* Drops everything that is not our IPv4 packet */
        if (nat_packet(buf, (size_t)n, OFF_DST,
                       TUNNEL_IP, LOCAL_IP) < 0)
            continue;
        if (write(tun_fd, buf, (size_t)n) < 0 &&
            errno != EAGAIN)
            perror("write to TUN");
    }
    return NULL;
}

/* --------------------- Setup --------------------- */

/* Attach to the device that client_setup.sh created */
static int open_tun(const char *name)
{
    struct ifreq ifr;
    int fd = open("/dev/net/tun", O_RDWR | O_NONBLOCK);

    if (fd < 0) {
        perror("/dev/net/tun");
        return -1;
    }
    memset(&ifr, 0, sizeof(ifr));
    ifr.ifr_flags = IFF_TUN | IFF_NO_PI;
    snprintf(ifr.ifr_name, sizeof(ifr.ifr_name), "%s", name);
    if (ioctl(fd, TUNSETIFF, &ifr) < 0) {
        perror("TUNSETIFF (did you run the setup?)");
        close(fd);
        return -1;
    }
    return fd;
}

static int open_udp(const struct sockaddr_in *server,
                    uint16_t local_port)
{
    struct sockaddr_in local = {
        .sin_family = AF_INET,
        .sin_port = htons(local_port),
        .sin_addr.s_addr = htonl(INADDR_ANY),
    };
    int fd = socket(AF_INET, SOCK_DGRAM, 0);

    if (fd < 0) {
        perror("socket");
        return -1;
    }
    /* connect(): the kernel now accepts datagrams only
     * from the server's address and port */
    if (bind(fd, (struct sockaddr *)&local,
             sizeof(local)) < 0 ||
        connect(fd, (const struct sockaddr *)server,
                sizeof(*server)) < 0) {
        perror("UDP socket");
        close(fd);
        return -1;
    }
    return fd;
}

static int parse_port(const char *s, uint16_t *port)
{
    char *end;
    long v = strtol(s, &end, 10);

    if (end == s || *end || v < 1 || v > 65535) {
        fprintf(stderr, "Bad port: %s\n", s);
        return -1;
    }
    *port = (uint16_t)v;
    return 0;
}

int main(int argc, char **argv)
{
    struct sockaddr_in server = { .sin_family = AF_INET };
    uint16_t server_port, local_port;
    pthread_t up, down;
    sigset_t set;
    int sig;

    if (argc != 4) {
        fprintf(stderr, "Usage: %s <server_ipv4> "
                "<server_port> <local_port>\n", argv[0]);
        return 1;
    }
    if (inet_pton(AF_INET, argv[1], &server.sin_addr) != 1) {
        fprintf(stderr, "Bad IPv4 address: %s\n", argv[1]);
        return 1;
    }
    if (parse_port(argv[2], &server_port) < 0 ||
        parse_port(argv[3], &local_port) < 0)
        return 1;
    server.sin_port = htons(server_port);
    if (load_password() < 0)
        return 1;

    tun_fd = open_tun(TUN_NAME);
    if (tun_fd < 0)
        return 1;
    udp_fd = open_udp(&server, local_port);
    if (udp_fd < 0)
        return 1;
    if (register_client() < 0)
        return 1;

    /* The workers inherit this mask, so only sigwait()
     * below receives Ctrl+C and kill */
    sigemptyset(&set);
    sigaddset(&set, SIGINT);
    sigaddset(&set, SIGTERM);
    pthread_sigmask(SIG_BLOCK, &set, NULL);

    stop_fd = eventfd(0, 0);
    if (stop_fd < 0) {
        perror("eventfd");
        return 1;
    }
    if (pthread_create(&up, NULL, tun_to_udp, NULL) ||
        pthread_create(&down, NULL, udp_to_tun, NULL)) {
        fprintf(stderr, "Cannot create the threads\n");
        return 1;
    }
    printf("Tunnel to %s:%u is running. Ctrl+C stops it.\n",
           argv[1], (unsigned)server_port);

    sigwait(&set, &sig);
    printf("Stopping\n");

    /* stop_fd stays readable, so both workers see it */
    if (eventfd_write(stop_fd, 1) < 0)
        return 1;
    pthread_join(up, NULL);
    pthread_join(down, NULL);
    close(udp_fd);
    close(tun_fd);
    close(stop_fd);
    return 0;
}"""

private const val CLIENT_SETUP = """#!/bin/bash
# Usage: sudo ./client_setup.sh <server_ipv4>
set -euo pipefail

STATE=/run/minimal_vpn_client
[ ${'$'}# -eq 1 ] || { echo "Usage: ${'$'}0 <server_ipv4>"; exit 1; }
[ "${'$'}(id -u)" -eq 0 ] || { echo "Run with sudo"; exit 1; }
[ ! -e "${'$'}STATE" ] || { echo "Run client_stop.sh first"; exit 1; }
SERVER=${'$'}1

# 1. How do we reach the server now?
ROUTE=${'$'}(ip -4 -o route get "${'$'}SERVER")
GW=${'$'}(sed -n 's/.* via \([^ ]*\).*/\1/p' <<< "${'$'}ROUTE")
DEV=${'$'}(sed -n 's/.* dev \([^ ]*\).*/\1/p' <<< "${'$'}ROUTE")
[ -n "${'$'}DEV" ] && [ "${'$'}DEV" != lo ] ||
    { echo "No usable route to ${'$'}SERVER"; exit 1; }

# 2. Create the TUN device. It belongs to the user who
#    ran sudo, so vpn_client itself does not need root.
ip tuntap add dev vpn0 mode tun user "${'$'}{SUDO_USER:-root}"
echo "${'$'}SERVER ${'$'}DEV" > "${'$'}STATE"
ip addr add 10.9.0.2/32 dev vpn0
ip link set dev vpn0 mtu 1400 up

# 3. Keep the UDP channel out of the tunnel
ip route add "${'$'}SERVER/32" ${'$'}{GW:+via "${'$'}GW"} dev "${'$'}DEV"

# 4. Send all other IPv4 traffic to the TUN. These two
#    halves are more specific than the default route,
#    so they win and the default route stays untouched.
ip route add 0.0.0.0/1   dev vpn0 src 10.9.0.2
ip route add 128.0.0.0/1 dev vpn0 src 10.9.0.2

echo "Ready. Start vpn_client now.""""

private const val CLIENT_STOP = """#!/bin/bash
# Usage: sudo ./client_stop.sh
STATE=/run/minimal_vpn_client
[ "${'$'}(id -u)" -eq 0 ] || { echo "Run with sudo"; exit 1; }
[ -e "${'$'}STATE" ] || { echo "Nothing to stop"; exit 0; }
read -r SERVER DEV < "${'$'}STATE"

pkill -TERM -x vpn_client && sleep 1

# Deleting vpn0 also deletes its address and both routes
ip link del dev vpn0
ip route del "${'$'}SERVER/32" dev "${'$'}DEV"
rm -f "${'$'}STATE"
echo "Stopped. The original default route is in use again.""""

@Composable
fun ExampleVpnClientScreen(onBack: () -> Unit) {
    ModuleExampleScaffold(title = "VPN Client", onBack = onBack) {
        item {
            SectionCard(title = "What This Program Does") {
                BodyText("It sends almost all IPv4 traffic of this computer through the VPN Server. It works in user space with a TUN device, vpn0:")
                BodyText("• First it registers with the server, and stops if the server does not accept it.")
                BodyText("• Worker 1 reads the IP packets that applications send, changes their source address (NAT), and sends each one inside a UDP datagram to the server.")
                BodyText("• Worker 2 receives datagrams from the server, takes out the IP packet, restores the destination address, and writes it to the TUN. The kernel then delivers it to the application.")
                BodyText("• The main thread waits for Ctrl+C or kill, and stops both workers.")
                BodyText("The code compiles without warnings for Linux, and the NAT and registration message code passed tests, but the VPN has not been run end to end.")
            }
        }
        item {
            SectionCard(title = "Not A Secure VPN") {
                BodyText("There is no encryption. Anyone on the path can read and change the packets, and also see the registration password. The password only keeps strangers who find the port from using the server. Use this to learn how a VPN works, not for privacy. A real VPN (WireGuard, OpenVPN) adds keys and encryption around this same idea.")
            }
        }
        item {
            SectionCard(title = "The Path Of A Packet") {
                CodeBlock(
                    """application
  | src 10.9.0.2     dst 1.1.1.1
  v
route 0.0.0.0/1 -> vpn0 (TUN)
  | read()
  v
vpn_client: NAT 10.9.0.2 -> 10.8.0.2
  | the packet is now the data of a UDP datagram
  v
real interface -> UDP -> VPN server
                          | second NAT:
                          | 10.8.0.2 -> server address
                          v
                       1.1.1.1"""
                )
                BodyText("The reply takes the same path back, and every step is reversed.")
            }
        }
        item {
            SectionCard(title = "Registration") {
                BodyText("The first UDP message tells the server who we are. The server needs no address of the client in advance:")
                CodeBlock(
                    """"VPN1" | type (1) | 10.8.0.2 | password (32 bytes)"""
                )
                BodyText("• The server answers \"VPN1\" with accepted or refused. If there is no answer, the client tries 5 times, one second apart.")
                BodyText("• The message does not contain our public address and port. Behind a router we do not know them. The server sees them on the datagram.")
                BodyText("• The client registers again every 20 seconds. This keeps the entry in the router's NAT table alive, and restores the tunnel if the server restarted or our public address changed.")
            }
        }
        item {
            SectionCard(title = "Why Two NATs?") {
                BodyText("The client's NAT translates the local TUN address 10.9.0.2 to 10.8.0.2, the address by which the server knows this client. It changes only the address, one to one, and never the ports.")
                BodyText("This is not enough to reach the internet. 10.8.0.2 is a private address, so 1.1.1.1 could not reply to it. The server therefore does a second NAT to its own public address, and replies come back to the server.")
                BodyText("With a single client we could give 10.8.0.2 directly to vpn0 and skip the first NAT. Most VPNs do that. Here it shows how NAT works, and it lets the local address differ from the one the server uses.")
            }
        }
        item {
            SectionCard(title = "What The NAT Must Fix") {
                BodyText("• The IP header checksum, because the address is part of the header.")
                BodyText("• The TCP and UDP checksums, because they also cover the IP addresses (the pseudo-header). The code updates them from the difference (RFC 1624) and does not read the whole packet.")
                BodyText("• A UDP checksum of 0 means \"not used\", so it stays 0.")
                BodyText("• Fragments after the first have no TCP or UDP header. Only their IP header changes.")
                BodyText("• ICMP errors contain a copy of the start of the packet that caused them. The address inside that copy must change too, or the kernel cannot match the error to a connection.")
            }
        }
        item {
            SectionCard(title = "vpn_client.c") {
                CodeBlock(CLIENT_SOURCE)
            }
        }
        item {
            SectionCard(title = "Compile") {
                CodeBlock(
                    """gcc -Wall -Wextra -O2 -pthread -o vpn_client vpn_client.c
chmod +x client_setup.sh client_stop.sh"""
                )
            }
        }
        item {
            SectionCard(title = "Setup: client_setup.sh") {
                CodeBlock(CLIENT_SETUP)
            }
        }
        item {
            SectionCard(title = "What The Setup Changes") {
                BodyText("• The host route to the server is essential. Without it, the UDP datagrams would also go into the TUN and loop forever.")
                BodyText("• MTU 1400 leaves room for the outer IP and UDP headers (28 bytes), so datagrams fit in a normal 1500-byte packet.")
                BodyText("• vpn0 is persistent: it exists before the program starts and after it ends. Between setup and stop, if vpn_client is not running, the redirected traffic goes nowhere.")
                BodyText("• Do not run this over SSH from another network. The replies of your SSH session would go into the tunnel and you would lose the connection.")
            }
        }
        item {
            SectionCard(title = "Start") {
                BodyText("Set up and start the server first. Then, on the client, with server 203.0.113.10, server port 5555 and local port 5556:")
                CodeBlock(
                    """# The same password on both machines. read -s does
# not show it and keeps it out of the shell history.
read -rsp "VPN password: " VPN_PASSWORD
export VPN_PASSWORD

sudo ./client_setup.sh 203.0.113.10
./vpn_client 203.0.113.10 5555 5556"""
                )
                BodyText("The parameters are the server's IPv4 address, the server's UDP port, and the local UDP port. The client does not need sudo, because vpn0 belongs to your user.")
            }
        }
        item {
            SectionCard(title = "Stop: client_stop.sh") {
                CodeBlock(CLIENT_STOP)
            }
        }
        item {
            SectionCard(title = "How To Stop") {
                BodyText("Press Ctrl+C in the client, then undo the setup. The script also stops the client if it is still running:")
                CodeBlock(
                    """sudo ./client_stop.sh"""
                )
            }
        }
        item {
            SectionCard(title = "Test") {
                CodeBlock(
                    """# 1. The server's end of the tunnel
ping -c 3 10.8.0.1

# 2. The internet, without DNS
ping -c 3 1.1.1.1

# 3. Must print the SERVER's public address
curl -4 https://ifconfig.me

# Which way does a packet go?
ip route get 1.1.1.1          # dev vpn0
ip route get 203.0.113.10     # the real interface

# Watch the packets inside the tunnel
sudo tcpdump -ni vpn0"""
                )
            }
        }
        item {
            SectionCard(title = "What Is Not Redirected") {
                BodyText("• IPv6. If the network has IPv6, those connections bypass the VPN.")
                BodyText("• The local network, because its route is more specific. If your DNS server is the home router, DNS queries also stay outside the tunnel.")
                BodyText("• Traffic to the server's own address, because of the host route.")
                BodyText("• Programs that bind to the real interface's address. If such a packet reaches the TUN, the client drops it.")
                BodyText("If your network already uses 10.8.0.x or 10.9.0.x, choose other addresses in both programs and the scripts.")
            }
        }
    }
}
