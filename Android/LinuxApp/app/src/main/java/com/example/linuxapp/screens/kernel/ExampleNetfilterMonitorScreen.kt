package com.example.linuxapp.screens.kernel

import androidx.compose.runtime.Composable

private const val NETMON_SOURCE = """// SPDX-License-Identifier: GPL-2.0
/* netmon.c - print every incoming and outgoing
 * IPv4 packet of this machine */

#define pr_fmt(fmt) "netmon: " fmt

#include <linux/ip.h>
#include <linux/kernel.h>
#include <linux/module.h>
#include <linux/netfilter.h>
#include <linux/netfilter_ipv4.h>
#include <linux/skbuff.h>
#include <net/net_namespace.h>

/* Called for every IPv4 packet at both hook points.
 * Must not sleep. */
static unsigned int
netmon_ipv4(void *priv, struct sk_buff *skb,
            const struct nf_hook_state *state)
{
    const struct iphdr *iph = ip_hdr(skb);

    if (state->hook == NF_INET_LOCAL_IN)
        /* Incoming: the sender is the remote side */
        pr_info("incoming, remote address %pI4\n",
                &iph->saddr);
    else
        /* Outgoing: the receiver is the remote side */
        pr_info("outgoing, remote address %pI4\n",
                &iph->daddr);

    return NF_ACCEPT;       /* let the packet continue */
}

static const struct nf_hook_ops netmon_ops[] = {
    {
        .hook     = netmon_ipv4,
        .pf       = NFPROTO_IPV4,
        .hooknum  = NF_INET_LOCAL_IN,
        .priority = NF_IP_PRI_FIRST,
    },
    {
        .hook     = netmon_ipv4,
        .pf       = NFPROTO_IPV4,
        .hooknum  = NF_INET_LOCAL_OUT,
        .priority = NF_IP_PRI_FIRST,
    },
};

/* insmod: start monitoring */
static int __init netmon_init(void)
{
    int err = nf_register_net_hooks(&init_net, netmon_ops,
                                    ARRAY_SIZE(netmon_ops));

    if (err)
        return err;
    pr_info("started\n");
    return 0;
}

/* rmmod: stop monitoring */
static void __exit netmon_exit(void)
{
    nf_unregister_net_hooks(&init_net, netmon_ops,
                            ARRAY_SIZE(netmon_ops));
    pr_info("stopped\n");
}

module_init(netmon_init);
module_exit(netmon_exit);
MODULE_LICENSE("GPL");
MODULE_DESCRIPTION("Simple IPv4 packet monitor");"""

private const val NETMON_MAKEFILE = """# Makefile (indent the recipe lines with a TAB)
obj-m := netmon.o

KDIR ?= /lib/modules/$(shell uname -r)/build

all:
	$(MAKE) -C $(KDIR) M=$(CURDIR) modules

clean:
	$(MAKE) -C $(KDIR) M=$(CURDIR) clean"""

private const val NETMON_IPV6_CODE = """/* 1. Two more headers */
#include <linux/ipv6.h>
#include <linux/netfilter_ipv6.h>

/* 2. A hook function that reads the IPv6 header */
static unsigned int
netmon_ipv6(void *priv, struct sk_buff *skb,
            const struct nf_hook_state *state)
{
    const struct ipv6hdr *ip6h = ipv6_hdr(skb);

    if (state->hook == NF_INET_LOCAL_IN)
        pr_info("incoming, remote address %pI6c\n",
                &ip6h->saddr);
    else
        pr_info("outgoing, remote address %pI6c\n",
                &ip6h->daddr);

    return NF_ACCEPT;
}

/* 3. Two more entries inside netmon_ops[] */
    {
        .hook     = netmon_ipv6,
        .pf       = NFPROTO_IPV6,
        .hooknum  = NF_INET_LOCAL_IN,
        .priority = NF_IP6_PRI_FIRST,
    },
    {
        .hook     = netmon_ipv6,
        .pf       = NFPROTO_IPV6,
        .hooknum  = NF_INET_LOCAL_OUT,
        .priority = NF_IP6_PRI_FIRST,
    },"""

@Composable
fun ExampleNetfilterMonitorScreen(onBack: () -> Unit, onNetfilterModule: () -> Unit) {
    ModuleExampleScaffold(title = "Netfilter Network Monitoring", onBack = onBack) {
        item {
            SectionCard(title = "What This Module Does") {
                BodyText("It watches the IPv4 packets that this machine receives and sends. For each packet it writes one line to the kernel log with the direction (incoming or outgoing) and the remote address.\n\nIt only watches: every packet continues unchanged. Monitoring starts with insmod and stops with rmmod.\n\nThe code was checked against the kernel source, but it has not been compiled or run.")
            }
        }
        item {
            SectionCard(title = "Where The Hooks Sit") {
                CodeBlock(
                    """network card
    |
PRE_ROUTING
    |
 routing ---- FORWARD ---- POST_ROUTING --> card
    |                           |
LOCAL_IN   <- incoming       routing
    |                           |
    |        outgoing ->    LOCAL_OUT
    |                           |
    +------ local programs -----+"""
                )
                BodyText("Netfilter lets a module attach a function to fixed points in the packet path. LOCAL_IN sees packets addressed to this machine. LOCAL_OUT sees packets created by this machine.")
            }
        }
        item {
            SectionCard(title = "netmon.c") {
                CodeBlock(NETMON_SOURCE)
            }
        }
        item {
            SectionCard(title = "How It Works") {
                BodyText("nf_hook_ops — describes one hook: which function, which protocol family, which hook point and which priority. NF_IP_PRI_FIRST runs before the firewall rules, so packets that the firewall later drops at these points are printed too.")
                BodyText("\nnf_register_net_hooks — activates all entries of the array. If one fails, the earlier ones are removed again.")
                BodyText("\ninit_net — the initial network namespace. Containers with their own network namespace have their own hooks.")
                BodyText("\nip_hdr — returns the IPv4 header of the packet. saddr is the source and daddr is the destination.")
                BodyText("\n%pI4 — a kernel-only printk format. It takes a pointer to the address and prints it as 192.0.2.1.")
                BodyText("\nNF_ACCEPT — lets the packet continue. Returning NF_DROP would discard it.")
                BodyText("\nThe hook function can run in softirq context, so it must never sleep: no mutex, no GFP_KERNEL allocation, no msleep.")
            }
        }
        item {
            SectionCard(title = "Compile And Build") {
                BodyText("The kernel needs CONFIG_NETFILTER=y, which distributions enable. The functions used here exist since Linux 4.3. See Example Char Device In C for installing the kernel headers.\n\nPut netmon.c and this Makefile in one folder, then run make:")
                CodeBlock(NETMON_MAKEFILE)
            }
        }
        item {
            SectionCard(title = "Start, Watch And Stop") {
                CodeBlock(
                    """# Terminal 1: follow the kernel log
sudo dmesg -w

# Terminal 2: start monitoring
sudo insmod netmon.ko
ping -c 1 8.8.8.8

# Terminal 1 shows, among other traffic:
# netmon: started
# netmon: outgoing, remote address 8.8.8.8
# netmon: incoming, remote address 8.8.8.8

# Terminal 2: stop monitoring
sudo rmmod netmon
# netmon: stopped"""
                )
                BodyText("Packets to 127.0.0.1 appear twice, once as outgoing and once as incoming, because this machine is both sides.")
            }
        }
        item {
            SectionCard(title = "Too Many Messages") {
                BodyText("One line per packet is fine for learning, but a download produces thousands of lines per second. That slows the machine and pushes older messages out of the kernel log.\n\nOver SSH it can feed itself: showing a line sends a packet, which prints another line. Remote logging has the same problem. Test on a local console or in a virtual machine.\n\nTo limit the output, replace pr_info with pr_info_ratelimited. It skips messages when too many arrive, so not every packet is printed.")
            }
        }
        item {
            SectionCard(title = "Extending It To IPv6") {
                BodyText("Hooks are registered per protocol family. The module asks for NFPROTO_IPV4, so IPv6 packets never reach it. Add this code:")
                CodeBlock(NETMON_IPV6_CODE)
                BodyText("The load and unload functions stay the same, because ARRAY_SIZE counts the new entries. The hook points have the same names for both families.")
            }
        }
        item {
            SectionCard(title = "What Is Different In IPv6") {
                BodyText("• The header is struct ipv6hdr, read with ipv6_hdr(). Using ip_hdr() on an IPv6 packet gives nonsense.")
                BodyText("\n• Addresses are 128 bits (struct in6_addr) instead of 32. %pI6c prints the short form, such as 2001:db8::1. %pI6 prints all the zeros.")
                BodyText("\n• In IPv4, the protocol field says TCP, UDP or ICMP. In IPv6, nexthdr may name an extension header first. Use ipv6_skip_exthdr() to find the real protocol. This module does not need it, because it only prints addresses.")
                BodyText("\n• You will see packets that no program asked for. IPv6 uses ICMPv6 to find neighbours and routers, often with fe80:: (link-local) and ff02:: (multicast) addresses.")
            }
        }
        item {
            SectionCard(title = "Testing IPv6") {
                CodeBlock(
                    """ping -6 -c 1 ::1

# The request and the reply, each seen twice:
# netmon: outgoing, remote address ::1
# netmon: incoming, remote address ::1
# netmon: outgoing, remote address ::1
# netmon: incoming, remote address ::1"""
                )
                BodyText("If ping fails, IPv6 is probably disabled on the machine. Check with: sysctl net.ipv6.conf.all.disable_ipv6 (1 means disabled).")
            }
        }
        item {
            SectionCard(title = "One Hook For Both Families") {
                BodyText("Alternatively, register with .pf = NFPROTO_INET. The kernel then attaches the same function to IPv4 and IPv6, and state->pf tells which one a packet belongs to:")
                CodeBlock(
                    """if (state->pf == NFPROTO_IPV4) {
    /* use ip_hdr(skb) and %pI4 */
} else if (state->pf == NFPROTO_IPV6) {
    /* use ipv6_hdr(skb) and %pI6c */
}"""
                )
                BodyText("Two entries are then enough for both families. In both versions, always check the family before reading the header.")
            }
        }
        item {
            SectionCard(title = "Limits") {
                BodyText("• Packets that this machine only forwards are not shown. A router would also need the NF_INET_FORWARD hook.\n\n• ARP is not IP, so it never reaches these hooks.\n\n• For real monitoring, use tcpdump, nftables logging or eBPF. They need no module of your own and handle heavy traffic better.")
            }
        }
        item { RelatedScreensCard("Netfilter: Filters, Context and Performance" to onNetfilterModule) }
    }
}
