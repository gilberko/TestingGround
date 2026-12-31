package com.example.linuxapp.screens.kernel

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ModuleNetfilterScreen(
    onBack: () -> Unit,
    onIptables: () -> Unit,
    onMonitorExample: () -> Unit,
    onSkBuff: () -> Unit,
    onPerCpu: () -> Unit,
    onExecutionContext: () -> Unit
) {
    val tabs = remember(onIptables, onMonitorExample, onSkBuff, onPerCpu, onExecutionContext) {
        listOf(
            SectionTab("What Is It") { whatIsItTab(onIptables) },
            SectionTab("Write a Filter") { writeFilterTab(onMonitorExample) },
            SectionTab("Monitoring skb") { monitoringTab(onSkBuff, onPerCpu) },
            SectionTab("Execution Context") { contextTab(onExecutionContext) },
            SectionTab("Modifying Packets") { modifyingTab() },
            SectionTab("Limits & Performance") { limitsTab() }
        )
    }
    TabbedSectionScreen(title = "Netfilter", onBack = onBack, tabs = tabs)
}

@Composable
private fun Gap() = Spacer(Modifier.height(8.dp))

private fun LazyListScope.whatIsItTab(onIptables: () -> Unit) {
    item {
        SectionCard(title = "What Is Netfilter?") {
            BodyText("Netfilter is a set of places (hooks) in the kernel's network code where other code can look at each packet and decide what happens to it. nftables, iptables, connection tracking and NAT are all built on it. Your module can use the same hooks.")
            CodeBlock(
                """arriving --> PRE_ROUTING --> routing decision
                                |          |
                         for this host   for another host
                                |          |
                                v          v
                            LOCAL_IN    FORWARD
                                |          |
                                v          v
                             program    POST_ROUTING --> out
                                |          ^
                                v          |
                            LOCAL_OUT -----'"""
            )
            BodyText("A hook function gets the packet (struct sk_buff) and returns a verdict, for example NF_ACCEPT or NF_DROP.")
            Gap()
            BodyText("Each hook point, each verdict and the iptables command are explained in \"iptables & netfilter\". This screen is about writing the module well.")
        }
    }
    item {
        SectionCard(title = "Registering a Hook") {
            CodeBlock(
                """static const struct nf_hook_ops my_ops = {
    .hook     = my_hook,          /* your function */
    .pf       = NFPROTO_INET,     /* which protocols */
    .hooknum  = NF_INET_LOCAL_IN, /* where */
    .priority = NF_IP_PRI_FILTER, /* in what order */
};

err = nf_register_net_hook(&init_net, &my_ops);
nf_unregister_net_hook(&init_net, &my_ops);"""
            )
            BodyText(
                "• NFPROTO_IPV4 and NFPROTO_IPV6 are for one protocol. NFPROTO_INET is for both.\n\n" +
                "• NFPROTO_NETDEV, with .dev set, is for one network interface. It has the hooks NF_NETDEV_INGRESS (very early, before IP) and NF_NETDEV_EGRESS, and it sees every protocol, also ARP."
            )
        }
    }
    item {
        SectionCard(title = "Priority: Who Runs First") {
            BodyText("Several users can sit on the same hook. They run in order, from the lowest number to the highest. You also choose what you see: before or after connection tracking and NAT.")
            CodeBlock(
                """NF_IP_PRI_CONNTRACK_DEFRAG  -400  joins IP fragments
NF_IP_PRI_RAW               -300
NF_IP_PRI_CONNTRACK         -200  connection tracking
NF_IP_PRI_MANGLE            -150
NF_IP_PRI_NAT_DST           -100  destination NAT
NF_IP_PRI_FILTER               0  firewall rules
NF_IP_PRI_SECURITY            50
NF_IP_PRI_NAT_SRC            100  source NAT"""
            )
            BodyText("If a hook before yours drops the packet, you never see it. If you accept a packet, a later hook can still drop it.")
        }
    }
    item {
        SectionCard(title = "Network Namespaces") {
            BodyText("A hook is registered for one network namespace. &init_net is the main one. Containers usually have their own, and a hook in init_net doesn't see the traffic inside them. It may still see it when the host forwards it.")
            Gap()
            BodyText("To cover all namespaces, register the hook in each one. The kernel calls your init function for every namespace that exists or is created later:")
            CodeBlock(
                """static int __net_init my_net_init(struct net *net)
{
    return nf_register_net_hook(net, &my_ops);
}

static void __net_exit my_net_exit(struct net *net)
{
    nf_unregister_net_hook(net, &my_ops);
}

static struct pernet_operations my_net_ops = {
    .init = my_net_init,
    .exit = my_net_exit,
};

/* in module init: register_pernet_subsys(&my_net_ops);
   in module exit: unregister_pernet_subsys(&my_net_ops); */"""
            )
        }
    }
    item {
        RelatedScreensCard("iptables & netfilter: Hook Points and Verdicts" to onIptables)
    }
}

private fun LazyListScope.writeFilterTab(onMonitorExample: () -> Unit) {
    item {
        SectionCard(title = "What the Filter Does") {
            BodyText("This module drops new incoming TCP connections to one port, over IPv4. The port is a module parameter. It counts the dropped packets and prints the number when it is unloaded.")
            Gap()
            BodyText("It reads the headers with skb_header_pointer(), so it also works when they aren't in the linear part of the packet.")
        }
    }
    item {
        SectionCard(title = "portdrop.c") {
            CodeBlock(
                """// SPDX-License-Identifier: GPL-2.0
#include <linux/module.h>
#include <linux/atomic.h>
#include <linux/ip.h>
#include <linux/netfilter.h>
#include <linux/netfilter_ipv4.h>
#include <linux/skbuff.h>
#include <linux/tcp.h>
#include <net/ip.h>
#include <net/net_namespace.h>

static ushort port = 8080;
module_param(port, ushort, 0444);
MODULE_PARM_DESC(port, "TCP port to block");

static atomic64_t dropped = ATOMIC64_INIT(0);

static unsigned int portdrop_hook(void *priv,
                struct sk_buff *skb,
                const struct nf_hook_state *state)
{
    const struct iphdr *iph = ip_hdr(skb);
    const struct tcphdr *th;
    struct tcphdr buf;

    if (iph->protocol != IPPROTO_TCP)
        return NF_ACCEPT;

    /* Only the first fragment has the TCP header */
    if (ntohs(iph->frag_off) & IP_OFFSET)
        return NF_ACCEPT;

    th = skb_header_pointer(skb,
                    skb_network_offset(skb) + ip_hdrlen(skb),
                    sizeof(buf), &buf);
    if (!th)
        return NF_ACCEPT;       /* too short, not ours */

    /* SYN without ACK = the start of a connection */
    if (ntohs(th->dest) != port || !th->syn || th->ack)
        return NF_ACCEPT;

    atomic64_inc(&dropped);
    return NF_DROP;
}

static const struct nf_hook_ops portdrop_ops = {
    .hook     = portdrop_hook,
    .pf       = NFPROTO_IPV4,
    .hooknum  = NF_INET_LOCAL_IN,
    .priority = NF_IP_PRI_FILTER,
};

static int __init portdrop_init(void)
{
    int err = nf_register_net_hook(&init_net,
                                   &portdrop_ops);

    if (!err)
        pr_info("portdrop: blocking port %u\n", port);
    return err;
}

static void __exit portdrop_exit(void)
{
    nf_unregister_net_hook(&init_net, &portdrop_ops);
    pr_info("portdrop: dropped %lld packets\n",
            atomic64_read(&dropped));
}

module_init(portdrop_init);
module_exit(portdrop_exit);
MODULE_LICENSE("GPL");
MODULE_DESCRIPTION("Drops new TCP connections to a port");"""
            )
            BodyText("Checked against the Linux 7.4 source, but not compiled or run.")
        }
    }
    item {
        SectionCard(title = "How It Works") {
            BodyText(
                "• At the IPv4 hooks the kernel has already checked the IP header and made it linear, so ip_hdr(skb) is safe. Nothing like that is promised for the TCP header.\n\n" +
                "• ip_hdrlen() is used because an IP header can have options and be longer than 20 bytes.\n\n" +
                "• Existing connections keep working, because only the first packet of a connection is matched.\n\n" +
                "• NF_DROP is silent. The other side tries again until it gives up, so the client seems to hang. To refuse at once, a firewall sends a reset (REJECT). Use nftables for that."
            )
        }
    }
    item {
        SectionCard(title = "Build and Test") {
            CodeBlock(
                """# Makefile
obj-m := portdrop.o

all:
	make -C /lib/modules/`uname -r`/build M=`pwd` modules
clean:
	make -C /lib/modules/`uname -r`/build M=`pwd` clean"""
            )
            CodeBlock(
                """make
python3 -m http.server 8080 &

curl -m 3 http://127.0.0.1:8080/    # works

sudo insmod portdrop.ko port=8080
curl -m 3 http://127.0.0.1:8080/    # times out

sudo rmmod portdrop
sudo dmesg | tail -2"""
            )
            BodyText("Use a virtual machine. A mistake in a hook can crash the kernel, or cut your own SSH connection. Never test with port 22.")
        }
    }
    item {
        SectionCard(title = "Unloading Safely") {
            BodyText("When nf_unregister_net_hook() returns, no new packet gets to your hook, but another CPU may still be inside it. The function doesn't wait for that.")
            Gap()
            BodyText("The module's code itself is safe, because the kernel waits (synchronize_rcu) before it frees a module. But if your exit function frees memory that the hook uses, wait first:")
            CodeBlock(
                """nf_unregister_net_hook(&init_net, &my_ops);
synchronize_net();      /* wait for running hooks */
kfree(my_table);        /* now nobody uses it */"""
            )
        }
    }
    item {
        RelatedScreensCard("Example: Netfilter Network Monitoring" to onMonitorExample)
    }
}

private fun LazyListScope.monitoringTab(onSkBuff: () -> Unit, onPerCpu: () -> Unit) {
    item {
        SectionCard(title = "What You Can Learn From the skb") {
            BodyText("A monitor is a hook that looks at the packet and always returns NF_ACCEPT.")
            CodeBlock(
                """skb->len              size of the whole packet
skb->data_len         size of the non-linear part
skb->protocol         ETH_P_IP, ETH_P_IPV6 (big endian)
skb->mark             mark set by firewall rules
skb->sk               the socket, often NULL when receiving
skb_shinfo(skb)->gso_segs
                      number of merged packets, or 0
ip_hdr(skb), ipv6_hdr(skb)
                      the IP header

state->hook           which hook point this is
state->pf             NFPROTO_IPV4 or NFPROTO_IPV6
state->in, state->out the interfaces, either can be NULL
state->net            the network namespace"""
            )
            BodyText("At these hooks skb->data points to the IP header. The Ethernet header is already behind it when receiving, and doesn't exist yet when sending.")
            Gap()
            BodyText("The struct itself, with its linear and non-linear data, is explained in OS Structs → sk_buff. The button below opens that tab.")
        }
    }
    item {
        SectionCard(title = "Count, Don't Print") {
            BodyText("Printing one line for each packet makes the machine slow and fills the log. If you log over SSH, each line causes new packets, which cause new lines.")
            Gap()
            BodyText("Count instead, with counters for each CPU. Each CPU changes only its own, so they don't slow each other down:")
            CodeBlock(
                """struct mon_stats {
    u64 packets;
    u64 bytes;
    u64 nonlinear;
};
static struct mon_stats __percpu *stats;

static unsigned int mon_hook(void *priv,
                struct sk_buff *skb,
                const struct nf_hook_state *state)
{
    this_cpu_inc(stats->packets);
    this_cpu_add(stats->bytes, skb->len);
    if (skb_is_nonlinear(skb))
        this_cpu_inc(stats->nonlinear);
    return NF_ACCEPT;
}"""
            )
            BodyText("Read them by adding up all CPUs:")
            CodeBlock(
                """static void mon_print(void)
{
    struct mon_stats sum = { };
    int cpu;

    for_each_possible_cpu(cpu) {
        const struct mon_stats *s = per_cpu_ptr(stats, cpu);

        sum.packets   += READ_ONCE(s->packets);
        sum.bytes     += READ_ONCE(s->bytes);
        sum.nonlinear += READ_ONCE(s->nonlinear);
    }
    pr_info("packets=%llu bytes=%llu nonlinear=%llu\n",
            sum.packets, sum.bytes, sum.nonlinear);
}"""
            )
            BodyText("Load and unload:")
            CodeBlock(
                """static int __init mon_init(void)
{
    int err;

    stats = alloc_percpu(struct mon_stats);
    if (!stats)
        return -ENOMEM;

    err = nf_register_net_hook(&init_net, &mon_ops);
    if (err)
        free_percpu(stats);
    return err;
}

static void __exit mon_exit(void)
{
    nf_unregister_net_hook(&init_net, &mon_ops);
    synchronize_net();      /* hooks may still run */
    mon_print();
    free_percpu(stats);
}"""
            )
            BodyText("On a 32-bit kernel a 64-bit counter can be read while it is half written. There, use u64_stats_t with u64_stats_update_begin().")
        }
    }
    item {
        SectionCard(title = "When You Need Details of Each Packet") {
            BodyText("Do as little as possible in the hook, and the slow part in a worker thread:")
            CodeBlock(
                """1. The hook copies the few fields it needs into a small
   record (addresses, ports, length).
2. It puts the record into a queue, such as a kfifo with
   a lock. If the queue is full, it drops the RECORD and
   counts that. It never waits.
3. It calls schedule_work().
4. The worker takes the records out. It may sleep, write
   to a file, or send them to a program over netlink."""
            )
            BodyText("Don't keep the skb pointer for the worker. After NF_ACCEPT the skb belongs to the network stack, which may free it at any moment. If you really need the packet, make your own with skb_clone(skb, GFP_ATOMIC), and free it later with consume_skb().")
            Gap()
            BodyText("If you print, use pr_info_ratelimited(), which limits the number of lines.")
        }
    }
    item {
        SectionCard(title = "Ways Without a Module") {
            CodeBlock(
                """tcpdump            sees packets at the interface
nft ... counter    counts packets that match a rule
nft monitor trace  follows a packet through the rules
bpftrace, eBPF     your own code, checked by the kernel
/proc/net/dev      totals for each interface"""
            )
            BodyText("Try these first. They can't crash the kernel.")
        }
    }
    item {
        RelatedScreensCard(
            "OS Structs: sk_buff" to onSkBuff,
            "Per CPU: How the Counters Work" to onPerCpu
        )
    }
}

private fun LazyListScope.contextTab(onExecutionContext: () -> Unit) {
    item {
        SectionCard(title = "Are the Callbacks Called in Atomic Context?") {
            BodyText("Treat them as atomic, always. A hook function must never sleep.")
            Gap()
            BodyText("The reason is the same for every hook point: the kernel calls the hooks inside rcu_read_lock(). Sleeping in such a section isn't allowed, no matter who the caller is.")
            CodeBlock(
                """/* include/linux/netfilter.h, simplified */
rcu_read_lock();
hook_head = rcu_dereference(...);
if (hook_head)
    ret = nf_hook_slow(skb, &state, hook_head, 0);
rcu_read_unlock();"""
            )
        }
    }
    item {
        SectionCard(title = "Who Is the Caller?") {
            CodeBlock(
                """Hook          Usually runs in
PRE_ROUTING   softirq (NET_RX), after a packet arrived
LOCAL_IN      softirq
FORWARD       softirq
LOCAL_OUT     process context: the program that called
              send(). Also softirq: TCP answers, timers
POST_ROUTING  either: softirq for forwarded packets,
              either one for local packets"""
            )
            BodyText(
                "• In softirq, current is whatever program was interrupted. It has nothing to do with the packet. Don't use current->pid or current->comm to find out who a received packet belongs to.\n\n" +
                "• At LOCAL_OUT, current is often the sender, but not always. A TCP packet can be sent later, by a timer or when an answer arrives.\n\n" +
                "• The softirq can also run in the ksoftirqd thread, and NAPI can run in its own thread. The rules stay the same."
            )
        }
    }
    item {
        SectionCard(title = "What Is Allowed") {
            CodeBlock(
                """Allowed                    Not allowed
kmalloc(.., GFP_ATOMIC)    kmalloc(.., GFP_KERNEL)
spin_lock_bh()             mutex_lock()
rcu_dereference()          synchronize_rcu()
this_cpu_inc()             copy_from_user()
schedule_work()            msleep(), wait_event()
mod_timer()                reading or writing a file"""
            )
            BodyText("GFP_ATOMIC allocations fail more often. Always check the result, and decide what happens to the packet then.")
        }
    }
    item {
        SectionCard(title = "Locks") {
            BodyText("The same hook can run on several CPUs at once, so shared data needs a lock, RCU or per-CPU data.")
            Gap()
            BodyText("Use spin_lock_bh(), not plain spin_lock(). At LOCAL_OUT your hook may hold the lock in process context. If a packet arrives on the same CPU, the softirq interrupts it and runs your hook again, which waits for a lock that can't be released. This is a deadlock. The _bh form keeps softirqs away while you hold the lock.")
            CodeBlock(
                """static DEFINE_SPINLOCK(table_lock);

spin_lock_bh(&table_lock);
/* change the shared table */
spin_unlock_bh(&table_lock);"""
            )
            BodyText("For a table that is read for every packet and rarely changed, use RCU. You are already in a read section, so reading needs only rcu_dereference().")
        }
    }
    item {
        SectionCard(title = "Can the Hook Be Interrupted or Moved?") {
            BodyText("Yes, hardware interrupts can interrupt it. At LOCAL_OUT, in a preemptible kernel, another task can also run in the middle, and the hook can continue on another CPU.")
            Gap()
            BodyText("So don't read smp_processor_id() once and use the number later. this_cpu_inc() and this_cpu_add() are safe, because each one is a single step.")
        }
    }
    item {
        RelatedScreensCard("Execution Context Types" to onExecutionContext)
    }
}

private fun LazyListScope.modifyingTab() {
    item {
        SectionCard(title = "Who Owns the Packet") {
            CodeBlock(
                """You return   Afterwards the skb belongs to
NF_ACCEPT    the network stack. Don't touch it again
NF_DROP      the kernel, which frees it. Don't free it
NF_STOLEN    you. You must free it or send it on
NF_QUEUE     the queue for a program in user space"""
            )
            BodyText("Typical mistakes: calling kfree_skb() and then returning NF_DROP frees it twice, which corrupts memory. Returning NF_STOLEN and forgetting to free it is a memory leak.")
            Gap()
            BodyText("Newer kernels also have NF_DROP_REASON(), which frees the packet and records why, so that tools can show it.")
        }
    }
    item {
        SectionCard(title = "Changing a Header") {
            BodyText("The data may be shared with tcpdump or another user. Make it writable, take the header pointer again, change it, and correct the checksum. This example lowers the TTL limit of a packet:")
            CodeBlock(
                """static unsigned int ttl_hook(void *priv,
                struct sk_buff *skb,
                const struct nf_hook_state *state)
{
    struct iphdr *iph;

    if (ip_hdr(skb)->ttl <= 32)
        return NF_ACCEPT;

    /* At this hook skb->data is the IP header */
    if (skb_ensure_writable(skb, sizeof(*iph)))
        return NF_DROP;

    iph = ip_hdr(skb);          /* may have moved */
    csum_replace2(&iph->check,
                  htons(iph->ttl << 8), htons(32 << 8));
    iph->ttl = 32;
    return NF_ACCEPT;
}"""
            )
            BodyText("The checksum is calculated over 16-bit words. The TTL is the high byte of its word, which is why it is shifted.")
        }
    }
    item {
        SectionCard(title = "Changing Addresses, Ports or Payload") {
            BodyText(
                "This is much harder:\n\n" +
                "• The TCP and UDP checksums also cover the IP addresses.\n\n" +
                "• The answers need the opposite change. This is what NAT with connection tracking does.\n\n" +
                "• If the payload changes its length, all later TCP sequence numbers are wrong.\n\n" +
                "Use nftables NAT rules, or give the packet to a program with NF_QUEUE. Don't write this yourself."
            )
        }
    }
}

private fun LazyListScope.limitsTab() {
    item {
        SectionCard(title = "What the Hooks Don't See") {
            BodyText(
                "• Other protocols: the IPv4 and IPv6 hooks don't see ARP and other non-IP traffic.\n\n" +
                "• Bridged traffic: packets that a software bridge passes between its ports don't normally go through the IP hooks.\n\n" +
                "• Other network namespaces, unless you register there.\n\n" +
                "• Packets handled earlier: XDP programs run before netfilter and may drop or redirect a packet. Flow offload can send packets of known connections past most hooks, or leave them to the network card.\n\n" +
                "• Programs that skip the kernel's network stack, such as DPDK. Raw packet sockets (AF_PACKET) also send without passing the IP hooks.\n\n" +
                "• What is inside encrypted traffic. With TLS you see addresses, ports and sizes, but not the content."
            )
        }
    }
    item {
        SectionCard(title = "What You See May Not Be What Was on the Wire") {
            BodyText(
                "• Merged packets: with GRO one skb can hold many received packets, and with GSO one skb is cut into many later. So skb->len can be about 64,000 although the MTU is 1500, and counting skbs isn't counting packets. gso_segs helps.\n\n" +
                "• IP fragments: only the first one has ports. If connection tracking is active, the fragments are joined before your hook. Otherwise you get them one by one.\n\n" +
                "• Streams: a message of a program can be split over several TCP packets. Searching for a word in one packet misses it if it is cut in the middle."
            )
        }
    }
    item {
        SectionCard(title = "Performance") {
            BodyText("If nobody uses a hook point, it costs almost nothing. The kernel patches its own code so that the check is skipped (a static key).")
            Gap()
            BodyText("Once you register, your function runs for every packet at that point, on the CPU that handles the packet. A calculation shows how little time there is:")
            CodeBlock(
                """10 Gbit/s with the smallest packets:
  14.88 million packets per second
  = 67 nanoseconds for each packet, on one CPU

10 Gbit/s with 1500-byte packets:
  about 0.8 million packets per second
  = about 1200 nanoseconds each"""
            )
            BodyText("One access to main memory takes roughly 100 nanoseconds. GRO helps a lot here, because a merged packet passes the hook only once.")
        }
    }
    item {
        SectionCard(title = "What Makes a Hook Slow") {
            CodeBlock(
                """Slow                          Better
printk for each packet        per-CPU counters
one lock for all CPUs         per-CPU data or RCU
one shared atomic counter     this_cpu_inc()
skb_linearize()               skb_header_pointer()
reading the whole payload     only the headers
searching a long list         a hash table
kmalloc for each packet       memory allocated earlier"""
            )
            BodyText("Test the cheapest condition first, and leave with NF_ACCEPT as early as you can. portdrop's shared atomic counter is fine, because it only counts dropped packets, which are rare.")
            Gap()
            BodyText("A slow hook doesn't only delay its own packets. It keeps the softirq busy, so the CPU's receive queue fills up and packets are lost.")
            CodeBlock(
                """# Measure with and without the module
iperf3 -c SERVER            # throughput
sudo perf top               # which functions use the CPU
cat /proc/net/softnet_stat  # 2nd column: packets dropped"""
            )
        }
    }
    item {
        SectionCard(title = "Which Tool to Use") {
            CodeBlock(
                """Tool             Where             Good for
nftables         netfilter         firewall, NAT
eBPF with XDP    in the driver     dropping very many
                                   packets quickly
eBPF with tc     before and after  looking at and
                 the IP layer      changing packets
NF_QUEUE         a user program    slow, complicated
                                   decisions
own module       netfilter         special needs, and
                                   learning"""
            )
            BodyText("eBPF programs are checked by the kernel before they run, so they can't crash it, and they work without rebuilding a module for each kernel. For new projects, look at nftables and eBPF first.")
        }
    }
}
