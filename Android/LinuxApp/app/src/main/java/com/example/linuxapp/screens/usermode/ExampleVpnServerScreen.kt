package com.example.linuxapp.screens.usermode

import androidx.compose.runtime.Composable
import com.example.linuxapp.screens.kernel.BodyText
import com.example.linuxapp.screens.kernel.CodeBlock
import com.example.linuxapp.screens.kernel.ModuleExampleScaffold
import com.example.linuxapp.screens.kernel.SectionCard

private const val SERVER_SOURCE = """/* vpn_server.c - minimal TUN VPN server, one client.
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
#include <unistd.h>

#define TUN_NAME "vpn0"
#define BUF_SIZE 2048           /* the TUN MTU is 1400 */
#define OFF_SRC  12             /* offsets in the IPv4 header */
#define OFF_DST  16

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

/* The only address we accept inside the tunnel */
static const uint8_t CLIENT_IP[4] = { 10, 8, 0, 2 };

static int tun_fd, udp_fd, stop_fd;
static uint8_t password[PASS_LEN];

/* The registered client: the address and port its
 * datagrams come from. Both workers use it. */
static pthread_mutex_t peer_lock = PTHREAD_MUTEX_INITIALIZER;
static struct sockaddr_in peer;
static int have_peer;

/* A complete IPv4 packet with the client's address? */
static int is_client_packet(const uint8_t *p, size_t len,
                            int addr_off)
{
    return len >= 20 && p[0] >> 4 == 4 &&
           (size_t)(p[2] << 8 | p[3]) == len &&
           memcmp(p + addr_off, CLIENT_IP, 4) == 0;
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

static int is_registration(const uint8_t *msg, size_t len)
{
    return len == REG_LEN && memcmp(msg, MAGIC, 4) == 0 &&
           msg[4] == MSG_REGISTER;
}

/* Does it have the right tunnel address and password? */
static int registration_ok(const uint8_t *msg)
{
    return memcmp(msg + 5, CLIENT_IP, 4) == 0 &&
           memcmp(msg + 9, password, PASS_LEN) == 0;
}

static void remember_peer(const struct sockaddr_in *from)
{
    char ip[INET_ADDRSTRLEN];
    int changed;

    pthread_mutex_lock(&peer_lock);
    changed = !have_peer ||
              peer.sin_addr.s_addr != from->sin_addr.s_addr ||
              peer.sin_port != from->sin_port;
    peer = *from;
    have_peer = 1;
    pthread_mutex_unlock(&peer_lock);

    if (changed) {
        inet_ntop(AF_INET, &from->sin_addr, ip, sizeof(ip));
        printf("Client registered from %s:%u\n", ip,
               (unsigned)ntohs(from->sin_port));
    }
}

/* The client's public address and port are taken from the
 * datagram. The client itself does not know them if it is
 * behind a router. */
static void handle_registration(const uint8_t *msg,
                                const struct sockaddr_in *from)
{
    uint8_t reply[REPLY_LEN];

    memcpy(reply, MAGIC, 4);
    if (registration_ok(msg)) {
        remember_peer(from);
        reply[4] = MSG_ACCEPTED;
    } else {
        reply[4] = MSG_REFUSED;
    }
    sendto(udp_fd, reply, sizeof(reply), MSG_DONTWAIT,
           (const struct sockaddr *)from, sizeof(*from));
}

static int is_from_peer(const struct sockaddr_in *from)
{
    int same;

    pthread_mutex_lock(&peer_lock);
    same = have_peer &&
           peer.sin_addr.s_addr == from->sin_addr.s_addr &&
           peer.sin_port == from->sin_port;
    pthread_mutex_unlock(&peer_lock);
    return same;
}

/* -------------------- Workers -------------------- */

/* Wait for data on fd. 1 = data, 0 = try again,
 * -1 = time to stop */
static int wait_for(int fd)
{
    struct pollfd p[2] = {
        { .fd = fd,      .events = POLLIN },
        { .fd = stop_fd, .events = POLLIN },
    };
    int n = poll(p, 2, -1);

    if (n < 0)
        return errno == EINTR ? 0 : -1;
    if (p[1].revents)
        return -1;
    return n > 0;
}

/* Client -> UDP -> TUN -> kernel (forwarding and NAT) */
static void *udp_to_tun(void *arg)
{
    uint8_t buf[BUF_SIZE];
    int r;

    (void)arg;
    while ((r = wait_for(udp_fd)) >= 0) {
        struct sockaddr_in from;
        socklen_t from_len = sizeof(from);
        ssize_t n;

        if (r == 0)
            continue;
        n = recvfrom(udp_fd, buf, sizeof(buf), MSG_DONTWAIT,
                     (struct sockaddr *)&from, &from_len);
        if (n <= 0)
            continue;
        if (is_registration(buf, (size_t)n)) {
            handle_registration(buf, &from);
            continue;
        }
        /* Only the registered client may use the tunnel */
        if (!is_from_peer(&from) ||
            !is_client_packet(buf, (size_t)n, OFF_SRC))
            continue;
        if (write(tun_fd, buf, (size_t)n) < 0 &&
            errno != EAGAIN)
            perror("write to TUN");
    }
    return NULL;
}

/* Kernel (after reverse NAT) -> TUN -> UDP -> client */
static void *tun_to_udp(void *arg)
{
    uint8_t buf[BUF_SIZE];
    int r;

    (void)arg;
    while ((r = wait_for(tun_fd)) >= 0) {
        struct sockaddr_in to;
        int known;
        ssize_t n;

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
        if (!is_client_packet(buf, (size_t)n, OFF_DST))
            continue;

        pthread_mutex_lock(&peer_lock);
        to = peer;
        known = have_peer;
        pthread_mutex_unlock(&peer_lock);

        /* A lost packet is normal: TCP will resend it */
        if (known)
            sendto(udp_fd, buf, (size_t)n, MSG_DONTWAIT,
                   (struct sockaddr *)&to, sizeof(to));
    }
    return NULL;
}

/* --------------------- Setup --------------------- */

/* Attach to the device that server_setup.sh created */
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

static int open_udp(uint16_t port)
{
    struct sockaddr_in local = {
        .sin_family = AF_INET,
        .sin_port = htons(port),
        .sin_addr.s_addr = htonl(INADDR_ANY),
    };
    int fd = socket(AF_INET, SOCK_DGRAM, 0);

    if (fd < 0) {
        perror("socket");
        return -1;
    }
    if (bind(fd, (struct sockaddr *)&local,
             sizeof(local)) < 0) {
        perror("bind");
        close(fd);
        return -1;
    }
    return fd;
}

int main(int argc, char **argv)
{
    pthread_t in, out;
    sigset_t set;
    char *end;
    long port;
    int sig;

    if (argc != 2) {
        fprintf(stderr, "Usage: %s <listen_port>\n", argv[0]);
        return 1;
    }
    port = strtol(argv[1], &end, 10);
    if (end == argv[1] || *end || port < 1 || port > 65535) {
        fprintf(stderr, "Port must be 1 to 65535\n");
        return 1;
    }
    if (load_password() < 0)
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
    tun_fd = open_tun(TUN_NAME);
    if (tun_fd < 0)
        return 1;
    udp_fd = open_udp((uint16_t)port);
    if (udp_fd < 0)
        return 1;

    if (pthread_create(&in, NULL, udp_to_tun, NULL) ||
        pthread_create(&out, NULL, tun_to_udp, NULL)) {
        fprintf(stderr, "Cannot create the threads\n");
        return 1;
    }
    printf("Listening on UDP port %ld. Ctrl+C stops it.\n",
           port);

    sigwait(&set, &sig);
    printf("Stopping\n");

    /* stop_fd stays readable, so both workers see it */
    if (eventfd_write(stop_fd, 1) < 0)
        return 1;
    pthread_join(in, NULL);
    pthread_join(out, NULL);
    close(udp_fd);
    close(tun_fd);
    close(stop_fd);
    return 0;
}"""

private const val SERVER_SETUP = """#!/bin/bash
# Usage: sudo ./server_setup.sh <listen_port>
set -euo pipefail

STATE=/run/minimal_vpn_server
[ ${'$'}# -eq 1 ] || { echo "Usage: ${'$'}0 <listen_port>"; exit 1; }
[ "${'$'}(id -u)" -eq 0 ] || { echo "Run with sudo"; exit 1; }
[ ! -e "${'$'}STATE" ] || { echo "Run server_stop.sh first"; exit 1; }
PORT=${'$'}1

# 1. The interface that leads to the internet
WAN=${'$'}(ip -4 route show default |
      sed -n '1s/.* dev \([^ ]*\).*/\1/p')
[ -n "${'$'}WAN" ] || { echo "No default route"; exit 1; }

# 2. Create the TUN device
ip tuntap add dev vpn0 mode tun user "${'$'}{SUDO_USER:-root}"
echo "${'$'}PORT ${'$'}WAN ${'$'}(sysctl -n net.ipv4.ip_forward)" \
    > "${'$'}STATE"
ip addr add 10.8.0.1/24 dev vpn0
ip link set dev vpn0 mtu 1400 up

# 3. Let the kernel pass packets between vpn0 and WAN
sysctl -qw net.ipv4.ip_forward=1
iptables -I FORWARD -i vpn0 -o "${'$'}WAN" -s 10.8.0.2 -j ACCEPT
iptables -I FORWARD -i "${'$'}WAN" -o vpn0 -m conntrack \
    --ctstate ESTABLISHED,RELATED -j ACCEPT

# 4. The second NAT: 10.8.0.2 -> this server's own address
iptables -t nat -A POSTROUTING -s 10.8.0.0/24 -o "${'$'}WAN" \
    -j MASQUERADE

# 5. Open the UDP port. The client can come from any
#    address: vpn_server checks its registration.
iptables -I INPUT -p udp --dport "${'$'}PORT" -j ACCEPT

echo "Ready. Start vpn_server now.""""

private const val SERVER_STOP = """#!/bin/bash
# Usage: sudo ./server_stop.sh
STATE=/run/minimal_vpn_server
[ "${'$'}(id -u)" -eq 0 ] || { echo "Run with sudo"; exit 1; }
[ -e "${'$'}STATE" ] || { echo "Nothing to stop"; exit 0; }
read -r PORT WAN OLD_FORWARD < "${'$'}STATE"

pkill -TERM -x vpn_server && sleep 1

# The same rules as in the setup, with -D (delete)
iptables -D INPUT -p udp --dport "${'$'}PORT" -j ACCEPT
iptables -t nat -D POSTROUTING -s 10.8.0.0/24 -o "${'$'}WAN" \
    -j MASQUERADE
iptables -D FORWARD -i "${'$'}WAN" -o vpn0 -m conntrack \
    --ctstate ESTABLISHED,RELATED -j ACCEPT
iptables -D FORWARD -i vpn0 -o "${'$'}WAN" -s 10.8.0.2 -j ACCEPT

sysctl -qw net.ipv4.ip_forward="${'$'}OLD_FORWARD"
ip link del dev vpn0
rm -f "${'$'}STATE"
echo "Stopped""""

@Composable
fun ExampleVpnServerScreen(onBack: () -> Unit) {
    ModuleExampleScaffold(title = "VPN Server", onBack = onBack) {
        item {
            SectionCard(title = "What This Program Does") {
                BodyText("It is the other end of the VPN Client example. It runs on a Linux machine with internet access and serves one client:")
                BodyText("• Worker 1 receives UDP datagrams. A registration message tells it who the client is. From any other datagram it takes out the IP packet and writes it to the TUN device vpn0, but only if it came from the registered client and its source is 10.8.0.2.")
                BodyText("• Worker 2 reads from the TUN the packets addressed to 10.8.0.2, and sends each one inside a UDP datagram to the client.")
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
            SectionCard(title = "Registration") {
                BodyText("The server does not need to know the client's address in advance. The client's first UDP message introduces it:")
                CodeBlock(
                    """"VPN1" | type (1) | 10.8.0.2 | password (32 bytes)"""
                )
                BodyText("• If the tunnel address and the password are right, the server remembers the address and port that the datagram came from, and answers \"accepted\". Otherwise it answers \"refused\".")
                BodyText("• The public address and port come from the datagram and not from the message, because a client behind a router does not know them.")
                BodyText("• Packets from any other address or port are dropped.")
                BodyText("• The client registers again every 20 seconds. If its public address or port changed, the new one replaces the old one.")
                BodyText("• The password matters: without it, anyone who finds the port could register and use the server's internet connection.")
            }
        }
        item {
            SectionCard(title = "The Path Of A Packet") {
                CodeBlock(
                    """UDP datagram from the client
  | recvfrom() removes the outer headers
  v
vpn_server: registered client? source 10.8.0.2?
  | write()
  v
vpn0 -> kernel: ip_forward -> FORWARD rules
  | MASQUERADE: 10.8.0.2 -> server address
  v
real interface -> 1.1.1.1

reply from 1.1.1.1
  | conntrack: server address -> 10.8.0.2
  v
route 10.8.0.0/24 -> vpn0
  | read()
  v
vpn_server -> UDP -> client"""
                )
            }
        }
        item {
            SectionCard(title = "Who Does The NAT Here?") {
                BodyText("The kernel does. The program only moves packets between UDP and the TUN. Once a packet is written to the TUN, the kernel treats it like a packet from any network card: it forwards it, and the MASQUERADE rule replaces 10.8.0.2 with the server's own address.")
                BodyText("Connection tracking remembers each connection, including its ports, and reverses the change for replies. Writing this part in user space would need a table of all connections.")
            }
        }
        item {
            SectionCard(title = "vpn_server.c") {
                CodeBlock(SERVER_SOURCE)
            }
        }
        item {
            SectionCard(title = "Compile") {
                CodeBlock(
                    """gcc -Wall -Wextra -O2 -pthread -o vpn_server vpn_server.c
chmod +x server_setup.sh server_stop.sh"""
                )
            }
        }
        item {
            SectionCard(title = "Setup: server_setup.sh") {
                CodeBlock(SERVER_SETUP)
            }
        }
        item {
            SectionCard(title = "Before The Setup") {
                BodyText("• The script needs iptables. It is not installed on every distribution.")
                BodyText("• On Fedora and Red Hat, firewalld has its own rules and must also allow the UDP port and the forwarding.")
                BodyText("• On a cloud server, open the UDP port in the provider's firewall too. Behind a home router, forward the port to this machine.")
            }
        }
        item {
            SectionCard(title = "Start") {
                BodyText("The only parameter of the program is the UDP port to listen on. With port 5555:")
                CodeBlock(
                    """# The same password on both machines. read -s does
# not show it and keeps it out of the shell history.
read -rsp "VPN password: " VPN_PASSWORD
export VPN_PASSWORD

sudo ./server_setup.sh 5555
./vpn_server 5555"""
                )
                BodyText("When the client registers, it prints the client's address and port. The port can differ from the client's local port, because the client's router may change it. That is why the server replies to the address it saw and not to a fixed one.")
            }
        }
        item {
            SectionCard(title = "Stop: server_stop.sh") {
                CodeBlock(SERVER_STOP)
            }
        }
        item {
            SectionCard(title = "How To Stop") {
                BodyText("Press Ctrl+C in the server, then undo the setup. This removes the rules and the TUN device, and restores the previous ip_forward value:")
                CodeBlock(
                    """sudo ./server_stop.sh"""
                )
                BodyText("The rules and the device also disappear after a reboot, so run the setup again.")
            }
        }
        item {
            SectionCard(title = "Test And Debug") {
                CodeBlock(
                    """# Do datagrams arrive from the client?
sudo tcpdump -ni any udp port 5555

# The packets inside the tunnel
sudo tcpdump -ni vpn0

# Do the rules count packets?
sudo iptables -t nat -L POSTROUTING -nv
sudo iptables -L FORWARD -nv

# Is forwarding on? Must print 1
sysctl -n net.ipv4.ip_forward"""
                )
                BodyText("If datagrams arrive but there is no reply, check the FORWARD and MASQUERADE counters. If nothing arrives, check the firewalls and the port. If the client prints Refused, the passwords differ.")
            }
        }
        item {
            SectionCard(title = "Limitations") {
                BodyText("• One client. For more, keep a table from tunnel address (10.8.0.2, 10.8.0.3 ...) to UDP address.")
                BodyText("• IPv4 only.")
                BodyText("• After a change of the client's public address, the tunnel can be down for up to 20 seconds, until the next registration.")
                BodyText("• If the server has several IPv4 addresses, replies may leave from a different one than the client used. The client then ignores them. Bind the socket to one address to fix it.")
                BodyText("• The client and the server must run on two machines, because both use the device name vpn0.")
            }
        }
    }
}
