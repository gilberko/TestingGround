package com.example.linuxapp.screens.kernel

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ModulePnpScreen(
    onBack: () -> Unit,
    onPlugAndPlay: () -> Unit,
    onNetDevice: () -> Unit,
    onSkBuff: () -> Unit
) {
    val tabs = remember(onPlugAndPlay, onNetDevice, onSkBuff) {
        listOf(
            SectionTab("The Flows") { flowsTab(onPlugAndPlay) },
            SectionTab("USB Driver") { usbDriverTab() },
            SectionTab("PCI Network Driver") { pciNetworkTab(onNetDevice, onSkBuff) },
            SectionTab("USB Network Adapter") { usbNetworkTab() },
            SectionTab("Unplug & Races") { unplugTab() },
            SectionTab("Power & Reset") { powerTab() },
            SectionTab("Test It") { testTab() }
        )
    }
    TabbedSectionScreen(title = "PNP", onBack = onBack, tabs = tabs)
}

@Composable
private fun Gap() = Spacer(Modifier.height(8.dp))

private fun LazyListScope.flowsTab(onPlugAndPlay: () -> Unit) {
    item {
        SectionCard(title = "Writing a Driver for a New Device") {
            BodyText("A plug and play driver doesn't look for its device. It gives the kernel a list of the devices it supports and a few functions. The kernel calls them when such a device appears, disappears or changes its power state.")
            Gap()
            BodyText("How the kernel finds the device and loads the module is explained in \"Plug And Play\". This screen is about what you write.")
        }
    }
    item {
        SectionCard(title = "The Flows You Have to Write") {
            CodeBlock(
                """ 1. Register      tell the bus about the driver
 2. ID table      which devices it supports
 3. Probe         a device appeared: set it up
 4. Open / start  somebody begins to use it
 5. Data path     read, write, send, receive,
                  interrupts or USB completions
 6. Close / stop  the last user is done
 7. Disconnect    the device is gone, or the driver
    / remove      is being unloaded: undo the probe
 8. Suspend       save power
    / resume
 9. Reset         the device was reset
10. Errors        in every step above"""
            )
            BodyText("Flows 1 to 7 are needed in almost every driver. 8 and 9 are optional at first, but laptops need them.")
        }
    }
    item {
        SectionCard(title = "The Same Flow on Two Buses") {
            CodeBlock(
                """Flow        USB                  PCI network card
Register    module_usb_driver    module_pci_driver
ID table    usb_device_id        pci_device_id
Appears     .probe               .probe
Start       file .open           ndo_open
Send        file .write          ndo_start_xmit
            + usb_submit_urb     + DMA
Receive     URB completion       interrupt + NAPI poll
Stop        file .release        ndo_stop
Goes away   .disconnect          .remove
Power       .suspend, .resume    .driver.pm
Reset       .pre_reset,          err_handler
            .post_reset"""
            )
        }
    }
    item {
        SectionCard(title = "In Which Context Is Each One Called?") {
            CodeBlock(
                """Function               Context         May sleep?
probe, disconnect,     process         yes
remove
suspend, resume        process         yes
file open, read,       process         yes
write, release
ndo_open, ndo_stop     process,        yes
                       holding a lock
                       (usually RTNL)
ndo_start_xmit         softirq or      NO
                       process, with
                       softirqs off
interrupt handler      hard IRQ        NO
NAPI poll              softirq         NO
URB completion         softirq or      NO
                       hard IRQ"""
            )
            BodyText("probe() may sleep, but don't wait there for many seconds. It can hold up the boot, or other devices on the same USB hub.")
        }
    }
    item {
        SectionCard(title = "Does the Device Need a Driver at All?") {
            BodyText("Check this first. Keyboards, USB sticks, webcams, serial adapters and many USB network adapters follow a standard (a device class), and the kernel already has a driver for the class. A simple USB device can also be used from a normal program with libusb, without a kernel module.")
        }
    }
    item {
        RelatedScreensCard("Plug And Play: How the Kernel Finds the Driver" to onPlugAndPlay)
    }
}

private fun LazyListScope.usbDriverTab() {
    item {
        SectionCard(title = "The Example Device") {
            BodyText("An invented USB device with two bulk endpoints: one receives bytes from the computer, one sends bytes back. The driver creates /dev/pipe0, and programs use read() and write() on it.")
            Gap()
            BodyText("The structure follows the kernel's own template, drivers/usb/usb-skeleton.c, but it is simpler. Read that file next.")
        }
    }
    item {
        SectionCard(title = "1. Data and ID Table") {
            CodeBlock(
                """// SPDX-License-Identifier: GPL-2.0
#include <linux/module.h>
#include <linux/kref.h>
#include <linux/mutex.h>
#include <linux/semaphore.h>
#include <linux/slab.h>
#include <linux/uaccess.h>
#include <linux/usb.h>

#define MAX_WRITE    4096
#define MAX_PENDING  8          /* writes at one time */

struct pipe_dev {
    struct usb_device    *udev;
    struct usb_interface *intf;
    struct kref           kref;    /* who still uses us */
    struct mutex          lock;    /* I/O and disconnect */
    bool                  gone;    /* unplugged */
    struct usb_anchor     writes;  /* writes on the way */
    struct semaphore      slots;   /* limits the writes */
    u8                    in_ep, out_ep;
    u8                   *in_buf;
    size_t                in_size;
};

/* Invented numbers: use those that lsusb shows */
static const struct usb_device_id pipe_ids[] = {
    { USB_DEVICE(0x1234, 0x5678) },
    { }
};
MODULE_DEVICE_TABLE(usb, pipe_ids);

static struct usb_driver pipe_driver;

static void pipe_free(struct kref *kref)
{
    struct pipe_dev *p =
        container_of(kref, struct pipe_dev, kref);

    usb_put_intf(p->intf);
    usb_put_dev(p->udev);
    kfree(p->in_buf);
    kfree(p);
}"""
            )
            BodyText("MODULE_DEVICE_TABLE puts the numbers into the module file. This is how the module is loaded automatically when the device is plugged in.")
        }
    }
    item {
        SectionCard(title = "2. Open and Release") {
            CodeBlock(
                """static int pipe_open(struct inode *inode, struct file *f)
{
    struct usb_interface *intf;
    struct pipe_dev *p;

    intf = usb_find_interface(&pipe_driver, iminor(inode));
    if (!intf)
        return -ENODEV;

    p = usb_get_intfdata(intf);
    if (!p)
        return -ENODEV;

    kref_get(&p->kref);         /* this open file uses p */
    f->private_data = p;
    return 0;
}

static int pipe_release(struct inode *inode, struct file *f)
{
    struct pipe_dev *p = f->private_data;

    kref_put(&p->kref, pipe_free);
    return 0;
}"""
            )
        }
    }
    item {
        SectionCard(title = "3. Read: the Simple Way") {
            BodyText("usb_bulk_msg() sends the request and waits for the result, up to the timeout.")
            CodeBlock(
                """static ssize_t pipe_read(struct file *f, char __user *ubuf,
                         size_t count, loff_t *pos)
{
    struct pipe_dev *p = f->private_data;
    int got = 0, ret;

    /* The device may send a full buffer */
    if (count < p->in_size)
        return -EINVAL;

    if (mutex_lock_interruptible(&p->lock))
        return -ERESTARTSYS;

    if (p->gone) {
        ret = -ENODEV;
        goto out;
    }

    ret = usb_bulk_msg(p->udev,
                       usb_rcvbulkpipe(p->udev, p->in_ep),
                       p->in_buf, p->in_size, &got, 2000);
    if (ret)
        goto out;

    ret = copy_to_user(ubuf, p->in_buf, got) ? -EFAULT : got;
out:
    mutex_unlock(&p->lock);
    return ret;
}"""
            )
            BodyText("The buffer must come from kmalloc(). The USB controller uses it for DMA, so a buffer on the stack isn't allowed.")
        }
    }
    item {
        SectionCard(title = "4. Write: With an URB and a Completion") {
            BodyText("An URB is one request to the USB system. usb_submit_urb() doesn't wait. The kernel calls the completion function when the transfer is finished.")
            CodeBlock(
                """/* Interrupt context: must not sleep */
static void pipe_write_done(struct urb *urb)
{
    struct pipe_dev *p = urb->context;

    switch (urb->status) {
    case 0:
    case -ENOENT:           /* cancelled by us */
    case -ECONNRESET:
    case -ESHUTDOWN:        /* unplugged */
        break;
    default:
        dev_err_ratelimited(&p->intf->dev,
                            "write failed: %d\n", urb->status);
    }
    up(&p->slots);
}

static ssize_t pipe_write(struct file *f,
                          const char __user *ubuf,
                          size_t count, loff_t *pos)
{
    struct pipe_dev *p = f->private_data;
    struct urb *urb;
    void *buf;
    int ret;

    if (!count)
        return 0;
    count = min_t(size_t, count, MAX_WRITE);

    if (down_interruptible(&p->slots))
        return -ERESTARTSYS;

    buf = memdup_user(ubuf, count);     /* kmalloc + copy */
    if (IS_ERR(buf)) {
        ret = PTR_ERR(buf);
        goto err_slot;
    }

    urb = usb_alloc_urb(0, GFP_KERNEL);
    if (!urb) {
        kfree(buf);
        ret = -ENOMEM;
        goto err_slot;
    }

    usb_fill_bulk_urb(urb, p->udev,
                      usb_sndbulkpipe(p->udev, p->out_ep),
                      buf, count, pipe_write_done, p);
    urb->transfer_flags |= URB_FREE_BUFFER; /* buf too */

    mutex_lock(&p->lock);
    if (p->gone) {
        ret = -ENODEV;
    } else {
        usb_anchor_urb(urb, &p->writes);
        ret = usb_submit_urb(urb, GFP_KERNEL);
        if (ret)
            usb_unanchor_urb(urb);
    }
    mutex_unlock(&p->lock);

    usb_free_urb(urb);  /* our reference. While it is on
                           the way, the USB core has one */
    if (!ret)
        return count;
err_slot:
    up(&p->slots);
    return ret;
}

static const struct file_operations pipe_fops = {
    .owner   = THIS_MODULE,
    .open    = pipe_open,
    .release = pipe_release,
    .read    = pipe_read,
    .write   = pipe_write,
};

static struct usb_class_driver pipe_class = {
    .name       = "pipe%d",
    .fops       = &pipe_fops,
    .minor_base = 192,      /* as in usb-skeleton.c */
};"""
            )
            BodyText("The anchor is a list of all URBs on the way, so that they can be cancelled together. The semaphore stops a program from filling the memory with thousands of writes.")
            Gap()
            BodyText("write() returns before the data has arrived. An error that comes later only goes to the log here. usb-skeleton.c shows how to report it in the next call.")
        }
    }
    item {
        SectionCard(title = "5. Probe and Disconnect") {
            CodeBlock(
                """static int pipe_probe(struct usb_interface *intf,
                      const struct usb_device_id *id)
{
    struct usb_endpoint_descriptor *in, *out;
    struct pipe_dev *p;
    int ret;

    p = kzalloc(sizeof(*p), GFP_KERNEL);
    if (!p)
        return -ENOMEM;

    kref_init(&p->kref);
    mutex_init(&p->lock);
    sema_init(&p->slots, MAX_PENDING);
    init_usb_anchor(&p->writes);
    p->udev = usb_get_dev(interface_to_usbdev(intf));
    p->intf = usb_get_intf(intf);

    /* the first bulk endpoint in each direction */
    ret = usb_find_common_endpoints(intf->cur_altsetting,
                                    &in, &out, NULL, NULL);
    if (ret)
        goto err;

    p->in_ep   = in->bEndpointAddress;
    p->out_ep  = out->bEndpointAddress;
    p->in_size = usb_endpoint_maxp(in);
    p->in_buf  = kmalloc(p->in_size, GFP_KERNEL);
    if (!p->in_buf) {
        ret = -ENOMEM;
        goto err;
    }

    usb_set_intfdata(intf, p);

    /* Last step: from here on, programs can open it */
    ret = usb_register_dev(intf, &pipe_class);
    if (ret) {
        usb_set_intfdata(intf, NULL);
        goto err;
    }
    dev_info(&intf->dev, "attached as minor %d\n",
             intf->minor);
    return 0;
err:
    kref_put(&p->kref, pipe_free);
    return ret;
}

static void pipe_disconnect(struct usb_interface *intf)
{
    struct pipe_dev *p = usb_get_intfdata(intf);

    usb_deregister_dev(intf, &pipe_class); /* no new open */

    mutex_lock(&p->lock);                  /* no new I/O */
    p->gone = true;
    mutex_unlock(&p->lock);

    usb_kill_anchored_urbs(&p->writes);    /* and wait */

    kref_put(&p->kref, pipe_free);
    dev_info(&intf->dev, "detached\n");
}

static struct usb_driver pipe_driver = {
    .name       = "pipe_example",
    .id_table   = pipe_ids,
    .probe      = pipe_probe,
    .disconnect = pipe_disconnect,
};
module_usb_driver(pipe_driver);

MODULE_LICENSE("GPL");
MODULE_DESCRIPTION("Example driver for a bulk USB device");"""
            )
            BodyText("module_usb_driver() writes the init and exit functions, which only register and deregister the driver.")
            Gap()
            BodyText("The code was checked against the Linux 7.4 source, but it wasn't compiled or run, and the device doesn't exist.")
        }
    }
}

private fun LazyListScope.pciNetworkTab(onNetDevice: () -> Unit, onSkBuff: () -> Unit) {
    item {
        SectionCard(title = "The Example Card") {
            BodyText("This is a skeleton for a PCI Express network card. The card, its numbers and its registers are invented. In a real driver they come from the manufacturer's data sheet.")
            Gap()
            BodyText("The driver and the card share two rings (circular lists) in memory. Each entry says where a packet is. The card reads and writes the packets itself, using DMA.")
            CodeBlock(
                """send:    stack --> ndo_start_xmit --> TX ring --> card
receive: card --> RX ring --> interrupt --> NAPI --> stack"""
            )
            BodyText("These functions depend completely on the card, so they are only named here:")
            CodeBlock(
                """mynic_rings_alloc()  allocates both rings with
                     dma_alloc_coherent() and fills the RX
                     ring with empty buffers
mynic_rings_free()   unmaps and frees everything
mynic_tx_post()      writes one TX entry and tells the card
mynic_tx_full()      is there no free TX entry?
mynic_tx_clean()     frees packets that were sent, and calls
                     netif_wake_queue() if there is room
mynic_rx()           gives received packets to the stack
                     with napi_gro_receive(), at most
                     "budget" of them. Returns the number"""
            )
        }
    }
    item {
        SectionCard(title = "1. Data and Interrupt") {
            CodeBlock(
                """#include <linux/module.h>
#include <linux/dma-mapping.h>
#include <linux/etherdevice.h>
#include <linux/interrupt.h>
#include <linux/netdevice.h>
#include <linux/pci.h>

#define REG_IRQ_ENABLE  0x10    /* invented */
#define REG_MAC         0x20
#define IRQ_ALL         0x03

struct mynic {
    struct net_device  *ndev;
    struct pci_dev     *pdev;
    void __iomem       *regs;
    struct napi_struct  napi;
    int                 irq;
    /* the rings ... */
};

/* Hard IRQ: turn the card's interrupts off, and let
   NAPI do the work */
static irqreturn_t mynic_irq(int irq, void *data)
{
    struct mynic *nic = data;

    writel(0, nic->regs + REG_IRQ_ENABLE);
    napi_schedule(&nic->napi);
    return IRQ_HANDLED;
}

/* Softirq */
static int mynic_poll(struct napi_struct *napi, int budget)
{
    struct mynic *nic =
        container_of(napi, struct mynic, napi);
    int done;

    mynic_tx_clean(nic, budget);
    done = mynic_rx(nic, budget);

    /* Less than the budget: nothing is left to do */
    if (done < budget && napi_complete_done(napi, done))
        writel(IRQ_ALL, nic->regs + REG_IRQ_ENABLE);

    return done;
}"""
            )
            BodyText("This is why NAPI exists: under heavy traffic the interrupts stay off, and the kernel collects packets in groups. With one interrupt for each packet, the CPU would do nothing but handle interrupts.")
            Gap()
            BodyText("A packet can arrive between the last check and turning the interrupts on. The card must then raise an interrupt at once. If yours doesn't, check the ring again.")
        }
    }
    item {
        SectionCard(title = "2. Open, Stop and Send") {
            CodeBlock(
                """/* ip link set eth1 up */
static int mynic_open(struct net_device *ndev)
{
    struct mynic *nic = netdev_priv(ndev);
    int err;

    err = mynic_rings_alloc(nic);
    if (err)
        return err;

    err = request_irq(nic->irq, mynic_irq, 0,
                      ndev->name, nic);
    if (err) {
        mynic_rings_free(nic);
        return err;
    }

    napi_enable(&nic->napi);
    writel(IRQ_ALL, nic->regs + REG_IRQ_ENABLE);
    netif_start_queue(ndev);
    return 0;
}

/* ip link set eth1 down */
static int mynic_stop(struct net_device *ndev)
{
    struct mynic *nic = netdev_priv(ndev);

    netif_tx_disable(ndev);           /* no more sending */
    napi_disable(&nic->napi);         /* waits for poll */
    writel(0, nic->regs + REG_IRQ_ENABLE);
    free_irq(nic->irq, nic);          /* waits for the IRQ */
    mynic_rings_free(nic);
    return 0;
}

static netdev_tx_t mynic_xmit(struct sk_buff *skb,
                              struct net_device *ndev)
{
    struct mynic *nic = netdev_priv(ndev);
    dma_addr_t dma;

    if (eth_skb_pad(skb))       /* at least 60 bytes */
        return NETDEV_TX_OK;    /* it freed the skb */

    dma = dma_map_single(&nic->pdev->dev, skb->data,
                         skb->len, DMA_TO_DEVICE);
    if (dma_mapping_error(&nic->pdev->dev, dma)) {
        dev_kfree_skb_any(skb);
        dev_core_stats_tx_dropped_inc(ndev);
        return NETDEV_TX_OK;
    }

    mynic_tx_post(nic, skb, dma);
    if (mynic_tx_full(nic))
        netif_stop_queue(ndev);
    return NETDEV_TX_OK;
}

static const struct net_device_ops mynic_ops = {
    .ndo_open            = mynic_open,
    .ndo_stop            = mynic_stop,
    .ndo_start_xmit      = mynic_xmit,
    .ndo_validate_addr   = eth_validate_addr,
    .ndo_set_mac_address = eth_mac_addr,
};"""
            )
            BodyText(
                "• The skb must stay alive until the card has read it. mynic_tx_clean() frees it later.\n\n" +
                "• skb->data with skb->len is correct only for a linear packet. The driver doesn't set NETIF_F_SG, so it gets only linear ones. A fast driver sets it and maps each fragment.\n\n" +
                "• After stopping the queue, a real driver checks the ring once more. Otherwise mynic_tx_clean() on another CPU may have run just before, and nobody wakes the queue again."
            )
        }
    }
    item {
        SectionCard(title = "3. Probe and Remove") {
            CodeBlock(
                """static int mynic_probe(struct pci_dev *pdev,
                       const struct pci_device_id *id)
{
    struct net_device *ndev;
    struct mynic *nic;
    u8 mac[ETH_ALEN];
    int err;

    err = pcim_enable_device(pdev);
    if (err)
        return err;

    /* The card can use 64-bit addresses for DMA */
    err = dma_set_mask_and_coherent(&pdev->dev,
                                    DMA_BIT_MASK(64));
    if (err)
        return err;
    pci_set_master(pdev);           /* allow DMA */

    ndev = devm_alloc_etherdev(&pdev->dev, sizeof(*nic));
    if (!ndev)
        return -ENOMEM;
    SET_NETDEV_DEV(ndev, &pdev->dev);

    nic = netdev_priv(ndev);
    nic->ndev = ndev;
    nic->pdev = pdev;

    nic->regs = pcim_iomap_region(pdev, 0, "mynic");
    if (IS_ERR(nic->regs))
        return PTR_ERR(nic->regs);

    memcpy_fromio(mac, nic->regs + REG_MAC, ETH_ALEN);
    if (is_valid_ether_addr(mac))
        eth_hw_addr_set(ndev, mac);
    else
        eth_hw_addr_random(ndev);

    err = pci_alloc_irq_vectors(pdev, 1, 1,
                                PCI_IRQ_MSIX | PCI_IRQ_MSI);
    if (err < 0)
        return err;
    nic->irq = pci_irq_vector(pdev, 0);

    ndev->netdev_ops = &mynic_ops;
    netif_napi_add(ndev, &nic->napi, mynic_poll);
    pci_set_drvdata(pdev, ndev);

    /* Last step: from here on ndo_open can be called */
    err = register_netdev(ndev);
    if (err)
        pci_free_irq_vectors(pdev);
    return err;
}

static void mynic_remove(struct pci_dev *pdev)
{
    struct net_device *ndev = pci_get_drvdata(pdev);

    unregister_netdev(ndev);        /* calls ndo_stop */
    pci_free_irq_vectors(pdev);
}   /* devm_ and pcim_ resources are freed after this */

static const struct pci_device_id mynic_ids[] = {
    { PCI_DEVICE(0x1234, 0xabcd) },     /* invented */
    { }
};
MODULE_DEVICE_TABLE(pci, mynic_ids);

static struct pci_driver mynic_driver = {
    .name     = "mynic",
    .id_table = mynic_ids,
    .probe    = mynic_probe,
    .remove   = mynic_remove,
};
module_pci_driver(mynic_driver);
MODULE_LICENSE("GPL");"""
            )
            BodyText("A real driver also tells the kernel whether the cable is connected, with netif_carrier_on() and netif_carrier_off(), and offers settings and statistics to ethtool.")
            Gap()
            BodyText("Checked against the Linux 7.4 source, but not compiled or run. In older kernels the function to map the registers is pcim_iomap_regions().")
        }
    }
    item {
        RelatedScreensCard(
            "Net Device: a Virtual Driver You Can Run" to onNetDevice,
            "OS Structs: sk_buff" to onSkBuff
        )
    }
}

private fun LazyListScope.usbNetworkTab() {
    item {
        SectionCard(title = "USB and Network Together") {
            BodyText("A USB network adapter needs both sides: usb_driver towards the USB system, and net_device towards the network. You don't have to write all of it. The usbnet module in the kernel already has the URBs, the queues, open, stop and send.")
            Gap()
            BodyText("Your driver only describes what is special about the device.")
            Gap()
            BodyText("If the adapter follows the CDC ECM or CDC NCM standard, you need no driver at all. cdc_ether and cdc_ncm support it already.")
        }
    }
    item {
        SectionCard(title = "Example") {
            BodyText("An invented adapter that wants two bytes with the length before each packet, and sends packets in the same form.")
            CodeBlock(
                """#include <linux/module.h>
#include <linux/etherdevice.h>
#include <linux/unaligned.h>
#include <linux/usb.h>
#include <linux/usb/usbnet.h>

#define HDR 2

static int myeth_bind(struct usbnet *dev,
                      struct usb_interface *intf)
{
    int err = usbnet_get_endpoints(dev, intf);

    if (err)
        return err;

    /* room for our two bytes */
    dev->net->hard_header_len += HDR;
    dev->hard_mtu = dev->net->mtu +
                    dev->net->hard_header_len;
    return 0;
}

/* Before sending: add the length */
static struct sk_buff *myeth_tx(struct usbnet *dev,
                                struct sk_buff *skb,
                                gfp_t flags)
{
    u16 len = skb->len;

    if (skb_cow_head(skb, HDR)) {   /* room in front */
        dev_kfree_skb_any(skb);
        return NULL;
    }
    put_unaligned_le16(len, skb_push(skb, HDR));
    return skb;
}

/* After receiving: check and remove the length.
   Returns 1 = good packet, 0 = throw it away */
static int myeth_rx(struct usbnet *dev, struct sk_buff *skb)
{
    u16 len;

    if (skb->len < HDR)
        return 0;
    len = get_unaligned_le16(skb->data);
    skb_pull(skb, HDR);
    if (len < ETH_HLEN || len > skb->len)
        return 0;
    skb_trim(skb, len);
    return 1;
}

static const struct driver_info myeth_info = {
    .description = "Example USB Ethernet",
    .flags       = FLAG_ETHER,
    .bind        = myeth_bind,
    .tx_fixup    = myeth_tx,
    .rx_fixup    = myeth_rx,
};

static const struct usb_device_id myeth_ids[] = {
    { USB_DEVICE(0x1234, 0x9abc),           /* invented */
      .driver_info = (unsigned long)&myeth_info },
    { }
};
MODULE_DEVICE_TABLE(usb, myeth_ids);

static struct usb_driver myeth_driver = {
    .name       = "myeth",
    .id_table   = myeth_ids,
    .probe      = usbnet_probe,
    .disconnect = usbnet_disconnect,
    .suspend    = usbnet_suspend,
    .resume     = usbnet_resume,
};
module_usb_driver(myeth_driver);
MODULE_LICENSE("GPL");"""
            )
            BodyText("probe, disconnect, suspend and resume come from usbnet. Never trust a length that a device sends: without the check, a faulty or hostile device could make the driver use memory that doesn't belong to the packet.")
            Gap()
            BodyText("Checked against the Linux 7.4 source, but not compiled or run. For kernels before 6.12, include <asm/unaligned.h> instead of <linux/unaligned.h>.")
        }
    }
    item {
        SectionCard(title = "Real Drivers to Read") {
            CodeBlock(
                """drivers/net/usb/cdc_ether.c   small usbnet driver
drivers/net/usb/asix_devices.c  a real USB chip
drivers/usb/usb-skeleton.c    template for USB
drivers/net/ethernet/realtek/8139cp.c
                              older, fairly small PCI card"""
            )
        }
    }
}

private fun LazyListScope.unplugTab() {
    item {
        SectionCard(title = "The User Can Pull the Plug at Any Moment") {
            BodyText("Also while a program has the device open, and while data is on the way. This is the hardest part of a plug and play driver. Two things end at different times:")
            CodeBlock(
                """plug in                 unplug        program closes
   |                       |                 |
   |<----- the device ---->|                 |
   |<----- your struct pipe_dev ------------>|"""
            )
            BodyText("If disconnect() freed the struct, the program's next read() would use freed memory. So the struct has a reference count (kref): one reference for the device, and one for each open file. The last one frees it.")
        }
    }
    item {
        SectionCard(title = "What Happens in disconnect()") {
            CodeBlock(
                """1. The USB core stops all URBs of the interface. It does
   this before it calls you (unless you set soft_unbind).
   Submitting new ones now fails.
2. usb_deregister_dev(): no new open()
3. gone = true, under the mutex: read() and write() that
   come later return -ENODEV
4. usb_kill_anchored_urbs(): waits until the completion
   functions have finished
5. kref_put(): gives up the device's reference"""
            )
            BodyText("After disconnect() returns, you may not send anything to the device. The kernel may already have given it to another driver, for example after an unbind.")
        }
    }
    item {
        SectionCard(title = "The General Order") {
            BodyText("Probe builds things up, and remove takes them down in the opposite order.")
            CodeBlock(
                """Probe                       Remove
allocate memory             close the way in
set up the hardware         (unregister)
prepare interrupts          stop the hardware
open the way in             stop interrupts, timers,
(register), LAST            workers, and WAIT for them
                            free the memory, LAST"""
            )
            BodyText("Registering must be the last step of probe(). A program can open the device before probe() has even returned.")
        }
    }
    item {
        SectionCard(title = "Errors in Probe, and devm_") {
            BodyText("If step 4 fails, steps 1 to 3 must be undone. Functions with devm_ or pcim_ in the name do this for you: the kernel frees what they gave you when probe() fails, or after remove().")
            CodeBlock(
                """devm_kzalloc()         memory
devm_request_irq()     interrupt
pcim_iomap_region()    registers of a PCI card
devm_alloc_etherdev()  net_device"""
            )
            BodyText("Two traps:")
            Gap()
            BodyText(
                "• Don't use devm_kzalloc() for a struct that an open file may still use after the unplug. It is freed too early. Use kref, as in the USB example.\n\n" +
                "• They are freed only after remove(). If remove() frees something that a devm_ interrupt handler still uses, there is a gap. Either everything is devm_, or you free the interrupt yourself first."
            )
        }
    }
    item {
        SectionCard(title = "Special Cases") {
            BodyText(
                "• probe() can return -EPROBE_DEFER if something that it needs, such as a clock or a power supply, isn't there yet. The kernel tries again later.\n\n" +
                "• A PCI card can be pulled out too (Thunderbolt, servers). Reading its registers then gives all ones, 0xffffffff. A loop that waits for a bit in a register needs a limit.\n\n" +
                "• Two identical devices can be plugged in. Keep all data in your struct, not in global variables."
            )
        }
    }
}

private fun LazyListScope.powerTab() {
    item {
        SectionCard(title = "Suspend and Resume for USB") {
            BodyText("When the laptop goes to sleep, the kernel calls suspend(). The driver has to stop all transfers. These functions go with the USB example:")
            CodeBlock(
                """static int pipe_suspend(struct usb_interface *intf,
                        pm_message_t msg)
{
    struct pipe_dev *p = usb_get_intfdata(intf);

    /* wait up to 1 second for writes on the way */
    if (!usb_wait_anchor_empty_timeout(&p->writes, 1000))
        usb_kill_anchored_urbs(&p->writes);
    return 0;
}

static int pipe_resume(struct usb_interface *intf)
{
    return 0;       /* start again what you stopped */
}"""
            )
            BodyText("The kernel stops (freezes) all programs before it suspends the devices, so no new read() or write() arrives.")
            Gap()
            BodyText("If a driver has no suspend and resume functions, the USB core disconnects it before the sleep, and calls probe() again afterwards. This is safe, but programs lose their open device.")
        }
    }
    item {
        SectionCard(title = "When the Device Lost Its Power") {
            BodyText("Some machines turn off USB power during sleep. The device then comes back with its settings erased. In this case the kernel calls reset_resume() instead of resume(). Set the device up again there. Without that function, the driver is unbound and probed again.")
        }
    }
    item {
        SectionCard(title = "Reset") {
            BodyText("Any driver of the device, or a program, can reset a USB device. The kernel first tells each driver:")
            CodeBlock(
                """static int pipe_pre_reset(struct usb_interface *intf)
{
    struct pipe_dev *p = usb_get_intfdata(intf);

    mutex_lock(&p->lock);       /* holds back new I/O */
    usb_kill_anchored_urbs(&p->writes);
    return 0;
}

static int pipe_post_reset(struct usb_interface *intf)
{
    struct pipe_dev *p = usb_get_intfdata(intf);

    /* set up the device again here */
    mutex_unlock(&p->lock);
    return 0;
}

/* add to pipe_driver: */
    .suspend      = pipe_suspend,
    .resume       = pipe_resume,
    .reset_resume = pipe_resume,
    .pre_reset    = pipe_pre_reset,
    .post_reset   = pipe_post_reset,"""
            )
            BodyText("Using pipe_resume for reset_resume is right only because this invented device has no settings.")
        }
    }
    item {
        SectionCard(title = "Autosuspend") {
            BodyText("USB can also turn off a single device that nobody uses while the computer is running. Set .supports_autosuspend = 1, call usb_autopm_get_interface() in open() and usb_autopm_put_interface() in release(). The device then sleeps while it isn't open.")
        }
    }
    item {
        SectionCard(title = "The Network Card") {
            CodeBlock(
                """static int mynic_suspend(struct device *dev)
{
    struct net_device *ndev = dev_get_drvdata(dev);

    rtnl_lock();
    netif_device_detach(ndev);      /* "not here now" */
    if (netif_running(ndev))
        mynic_stop(ndev);
    rtnl_unlock();
    return 0;
}

static int mynic_resume(struct device *dev)
{
    struct net_device *ndev = dev_get_drvdata(dev);
    int err = 0;

    rtnl_lock();
    if (netif_running(ndev))
        err = mynic_open(ndev);
    if (!err)
        netif_device_attach(ndev);
    rtnl_unlock();
    return err;
}

static DEFINE_SIMPLE_DEV_PM_OPS(mynic_pm,
                                mynic_suspend, mynic_resume);

/* add to mynic_driver: */
    .driver.pm = pm_sleep_ptr(&mynic_pm),"""
            )
            BodyText("The PCI system itself saves and restores the card's PCI settings. netif_running() still says \"up\" during the sleep, because the user didn't take the interface down. If opening fails in resume, a real driver must remember that, so that mynic_stop() doesn't free everything a second time.")
        }
    }
}

private fun LazyListScope.testTab() {
    item {
        SectionCard(title = "Find Your Device") {
            CodeBlock(
                """lsusb                       # USB: ID 1234:5678
lsusb -t                    # tree, with drivers
lsusb -v -d 1234:5678       # endpoints and more
lspci -nnk                  # PCI: numbers and driver

sudo dmesg -w               # then plug it in
udevadm monitor --kernel --udev --property"""
            )
        }
    }
    item {
        SectionCard(title = "Check the Module") {
            CodeBlock(
                """modinfo ./pipe_example.ko | grep alias
# alias: usb:v1234p5678d*dc*dsc*dp*ic*isc*ip*in*

sudo make -C /lib/modules/`uname -r`/build \
     M=`pwd` modules_install
sudo depmod -a
# now it is loaded when you plug in the device"""
            )
            BodyText("The alias is made from the ID table. If it is missing, you forgot MODULE_DEVICE_TABLE, and the module isn't loaded automatically.")
        }
    }
    item {
        SectionCard(title = "Plug and Unplug Without Touching the Cable") {
            BodyText("Run these as root:")
            CodeBlock(
                """cd /sys/bus/usb/drivers/pipe_example
ls                          # interfaces, like 1-2:1.0

echo 1-2:1.0 > unbind       # calls disconnect()
echo 1-2:1.0 > bind         # calls probe()

# Use the driver for another device, for testing:
echo 1234 5679 > new_id

# If another driver has it, take it away first:
echo 1-2:1.0 > ../OTHER_DRIVER/unbind"""
            )
            BodyText("PCI has the same files in /sys/bus/pci/drivers/. Also useful there, with the number that lspci -D shows:")
            CodeBlock(
                """echo 1 > /sys/bus/pci/devices/0000:03:00.0/remove
echo 1 > /sys/bus/pci/rescan"""
            )
        }
    }
    item {
        SectionCard(title = "What to Test") {
            CodeBlock(
                """[ ] plug in, use, unplug
[ ] unplug while a program reads
[ ] unplug while a program writes a lot
[ ] unplug, and only then close the program
[ ] rmmod while the device is open (must be refused)
[ ] bind and unbind 100 times in a loop
[ ] two devices at the same time
[ ] suspend the computer while the device is open
[ ] network: ip link up and down during iperf3"""
            )
            BodyText("Do it with a kernel that has CONFIG_KASAN (use of freed memory), CONFIG_PROVE_LOCKING (deadlocks) and CONFIG_DEBUG_KMEMLEAK (leaks). Most mistakes in the unplug flow are visible only this way.")
        }
    }
    item {
        SectionCard(title = "No Hardware?") {
            BodyText(
                "• dummy_hcd with a USB gadget module (for example g_zero) makes a USB device in software, on the same machine.\n\n" +
                "• QEMU can give a real USB device to a virtual machine (usb-host), and it has a small PCI device for learning driver development, called edu."
            )
        }
    }
    item {
        SectionCard(title = "Common Mistakes") {
            BodyText(
                "• Registering before everything is ready.\n\n" +
                "• Freeing the struct in disconnect() while a file is open.\n\n" +
                "• A buffer on the stack for USB or DMA.\n\n" +
                "• GFP_KERNEL in a completion function or in ndo_start_xmit.\n\n" +
                "• Submitting the URB again when its status is -ESHUTDOWN or -ENOENT.\n\n" +
                "• Trusting lengths that the device sends.\n\n" +
                "• Returning an error from ndo_start_xmit after freeing the skb."
            )
        }
    }
}
