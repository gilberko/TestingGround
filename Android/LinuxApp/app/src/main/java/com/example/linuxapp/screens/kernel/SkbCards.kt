package com.example.linuxapp.screens.kernel

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
private fun Gap() = Spacer(Modifier.height(8.dp))

/** Linear and non-linear packet data. Shown in OS Structs, after the general sk_buff card. */
internal fun LazyListScope.skbDataCards(onNetfilter: () -> Unit) {
    item {
        SectionCard(title = "Linear and Non-Linear Data") {
            BodyText("Yes, there are both. The data of one packet can be in two places:")
            Gap()
            BodyText("• The linear part is the buffer between skb->data and skb->tail. It is one continuous piece of memory, so you can read it with a normal pointer.\n\n• The non-linear part (also called paged data) is in other memory pages. The skb only holds a list of them.")
            CodeBlock(
                """struct sk_buff
  |
  |-- data .. tail     linear part
  |   [ IP | TCP | first bytes of the payload ]
  |
  '-- end --> struct skb_shared_info
               |-- frags[0]   page, offset, size
               |-- frags[1]   page, offset, size
               |-- ...
               '-- frag_list  --> skb --> skb"""
            )
            BodyText("A packet with only a linear part is called linear. A packet that also has paged data is called non-linear.")
            CodeBlock(
                """skb->len            all the data
skb->data_len       only the non-linear part
skb_headlen(skb)    len - data_len = the linear part
skb_is_nonlinear(skb)   true if data_len is not 0"""
            )
            BodyText("Example: skb->len is 1500 and skb->data_len is 1400. You can read only 100 bytes through skb->data. Reading byte 101 goes past the linear part, into memory that isn't this packet's data.")
        }
    }
    item {
        SectionCard(title = "The Two Kinds of Non-Linear Data") {
            BodyText("Both are in struct skb_shared_info, which sits right after the linear buffer. You get it with skb_shinfo(skb).")
            CodeBlock(
                """struct skb_shared_info {       /* some of the fields */
    __u8            nr_frags;   /* used entries in frags */
    unsigned short  gso_size;   /* size of each piece  */
    unsigned short  gso_segs;   /* number of pieces    */
    struct sk_buff *frag_list;  /* more skbs           */
    atomic_t        dataref;    /* users of the data   */
    skb_frag_t      frags[MAX_SKB_FRAGS];
};"""
            )
            BodyText("• frags[] is an array of pieces of pages. MAX_SKB_FRAGS is 17 by default and can be changed in the kernel's configuration. This is the usual kind.\n\n• frag_list is a chain of whole skbs, which together hold the rest of the packet. It is used, for example, when IP fragments are put back together, and in some cases when received packets are merged.")
        }
    }
    item {
        SectionCard(title = "Why Not Keep Everything Linear?") {
            BodyText(
                "• Zero copy: sendfile() sends pages of the page cache. The skb points to those pages, so nothing is copied.\n\n" +
                "• Large packets: TCP can hand one packet of about 64 KB to the network card, which cuts it into normal ones (TSO; done in software it is called GSO). When receiving, the kernel merges small packets into a large one (GRO). A continuous 64 KB buffer is hard to allocate, but separate pages are easy.\n\n" +
                "• Receiving: many network cards write straight into pages. The driver puts only the headers in the linear part and attaches the page as a fragment.\n\n" +
                "• DMA: a network card with scatter-gather support can read a packet from several places."
            )
            Gap()
            BodyText("A driver that doesn't set the NETIF_F_SG feature gets only linear packets to send. The network stack makes them linear first, which costs a copy.")
        }
    }
    item {
        SectionCard(title = "Reading a Packet Safely") {
            BodyText("Never assume that the bytes you want are in the linear part. Use one of these:")
            CodeBlock(
                """Function               What it does          Changes skb?
skb_header_pointer()   pointer to the bytes  no
                       if they are linear,
                       otherwise copies them
                       to your buffer
skb_copy_bits()        always copies them    no
pskb_may_pull()        moves bytes into the  yes
                       linear part
skb_linearize()        makes the whole       yes
                       packet linear"""
            )
            BodyText("For reading a header, skb_header_pointer() is the best choice:")
            CodeBlock(
                """struct tcphdr buf;
const struct tcphdr *th;

/* offset is counted from skb->data */
th = skb_header_pointer(skb, offset, sizeof(buf), &buf);
if (!th)
    return;       /* the packet is too short */

pr_debug("port %u\n", ntohs(th->dest));"""
            )
            BodyText("pskb_may_pull(skb, n) promises that the first n bytes are linear. It returns false if the packet is shorter, or if there is no memory:")
            CodeBlock(
                """if (!pskb_may_pull(skb, sizeof(struct iphdr)))
    return -EINVAL;

/* Get header pointers only AFTER the pull: */
iph = ip_hdr(skb);"""
            )
            BodyText("Important: pskb_may_pull(), skb_linearize() and similar functions may move the packet to a new buffer. A header pointer that you took before the call may then point to freed memory. Take it again.")
            Gap()
            BodyText("skb_linearize() is the simplest, but it copies all the paged data and may need a large continuous buffer. It can fail with -ENOMEM. Don't call it for each packet.")
        }
    }
    item {
        SectionCard(title = "Walking Over All the Data") {
            BodyText("To read everything, copy it in steps. This works for every kind of skb:")
            CodeBlock(
                """/* Adds up all the bytes. "buf" is a small buffer. */
static int sum_bytes(const struct sk_buff *skb, u32 *sum)
{
    u8 buf[64];
    int off, i, n;

    *sum = 0;
    for (off = 0; off < skb->len; off += n) {
        n = min_t(int, skb->len - off, sizeof(buf));
        if (skb_copy_bits(skb, off, buf, n))
            return -EFAULT;
        for (i = 0; i < n; i++)
            *sum += buf[i];
    }
    return 0;
}"""
            )
            BodyText("Or look at the fragments themselves, for example to print how a packet is built:")
            CodeBlock(
                """static void show_layout(const struct sk_buff *skb)
{
    const struct skb_shared_info *si = skb_shinfo(skb);
    struct sk_buff *child;
    int i;

    pr_info("len=%u linear=%u paged=%u\n",
            skb->len, skb_headlen(skb), skb->data_len);

    for (i = 0; i < si->nr_frags; i++)
        pr_info("  frag %d: %u bytes\n",
                i, skb_frag_size(&si->frags[i]));

    skb_walk_frags(skb, child)
        pr_info("  frag_list skb: %u bytes\n", child->len);
}"""
            )
            BodyText("In newer kernels the fragments can even be in the memory of a device, such as a GPU. The CPU can't read those. skb_frags_readable(skb) tells you, and skb_copy_bits() fails for them, so check its return value.")
        }
    }
    item {
        SectionCard(title = "Clone, Copy and Changing a Packet") {
            BodyText("Several skbs can point to the same data. That is why you may not simply write to a packet that you were given.")
            CodeBlock(
                """skb_get()     one more reference to the same skb
skb_clone()   new struct sk_buff, SAME data (cheap)
pskb_copy()   new struct and new linear part,
              the pages are shared
skb_copy()    everything is copied, result is linear

skb_shared()  true if others hold this skb
skb_cloned()  true if others share its data"""
            )
            BodyText("tcpdump, for example, gets a clone of each packet. If you write to shared data, tcpdump shows your change, or worse, two users write to the same bytes.")
            Gap()
            BodyText("Before you write to the first n bytes, call:")
            CodeBlock(
                """if (skb_ensure_writable(skb, n))
    return -ENOMEM;

iph = ip_hdr(skb);     /* take the pointer again */
/* now writing to the first n bytes is safe */"""
            )
            BodyText("It makes these bytes linear and private to you. After changing a header you also have to correct the checksum.")
            Gap()
            BodyText("The code on this tab was checked against the Linux 7.4 source, but it wasn't compiled or run.")
        }
    }
    item {
        RelatedScreensCard("Netfilter: Look at Packets in a Module" to onNetfilter)
    }
}
