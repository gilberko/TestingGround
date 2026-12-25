package com.example.linuxapp.screens.kernel

import androidx.compose.runtime.Composable

private const val C_ALT_SOURCE = """// SPDX-License-Identifier: GPL-2.0
/* cyclic_c_alt.c - char device over a cyclic buffer,
 * registered with cdev instead of miscdevice */

#include <linux/cdev.h>
#include <linux/device.h>
#include <linux/fs.h>
#include <linux/minmax.h>
#include <linux/module.h>
#include <linux/mutex.h>
#include <linux/slab.h>
#include <linux/spinlock.h>
#include <linux/uaccess.h>

#define DEVICE_NAME "cyclic_c_alt"
#define RING_SIZE 4096
#define CHUNK     256

static bool use_spinlock;
module_param(use_spinlock, bool, 0444);
MODULE_PARM_DESC(use_spinlock,
                 "true=spinlock, false=mutex (default)");

/* ---------- The cyclic buffer ---------- */

static u8 ring_buf[RING_SIZE];
static size_t ring_tail;   /* index of the oldest byte */
static size_t ring_len;    /* number of stored bytes */

/* Only the one chosen at load time is used */
static DEFINE_MUTEX(ring_mutex);
static DEFINE_SPINLOCK(ring_spin);

static void ring_lock(void)
{
    if (use_spinlock)
        spin_lock(&ring_spin);
    else
        mutex_lock(&ring_mutex);
}

static void ring_unlock(void)
{
    if (use_spinlock)
        spin_unlock(&ring_spin);
    else
        mutex_unlock(&ring_mutex);
}

/* Store bytes, overwriting the oldest when full.
 * Call with the lock held. */
static void ring_push(const u8 *data, size_t n)
{
    size_t i;

    for (i = 0; i < n; i++) {
        size_t head = (ring_tail + ring_len) % RING_SIZE;

        ring_buf[head] = data[i];
        if (ring_len < RING_SIZE)
            ring_len++;
        else
            ring_tail = (ring_tail + 1) % RING_SIZE;
    }
}

/* Remove up to room bytes, oldest first.
 * Call with the lock held. */
static size_t ring_pop(u8 *out, size_t room)
{
    size_t n = min(room, ring_len);
    size_t i;

    for (i = 0; i < n; i++) {
        out[i] = ring_buf[ring_tail];
        ring_tail = (ring_tail + 1) % RING_SIZE;
    }
    ring_len -= n;
    return n;
}

/* ---------- The char device ---------- */

static ssize_t cyclic_read(struct file *file,
                           char __user *ubuf,
                           size_t count, loff_t *ppos)
{
    u8 chunk[CHUNK];
    size_t done = 0;

    while (done < count) {
        size_t want = min_t(size_t, CHUNK, count - done);
        size_t n, left;

        /* Locked: ring -> chunk */
        ring_lock();
        n = ring_pop(chunk, want);
        ring_unlock();
        if (n == 0)
            break;          /* ring is empty */

        /* Unlocked: chunk -> user space */
        left = copy_to_user(ubuf + done, chunk, n);
        done += n - left;
        if (left) {
            if (done == 0)
                return -EFAULT;
            break;
        }
    }
    return done;            /* 0 means end of file */
}

static ssize_t cyclic_write(struct file *file,
                            const char __user *ubuf,
                            size_t count, loff_t *ppos)
{
    u8 chunk[CHUNK];
    size_t done = 0;

    while (done < count) {
        size_t n = min_t(size_t, CHUNK, count - done);
        size_t left;

        /* Unlocked: user space -> chunk */
        left = copy_from_user(chunk, ubuf + done, n);
        n -= left;

        /* Locked: chunk -> ring */
        ring_lock();
        ring_push(chunk, n);
        ring_unlock();

        done += n;
        if (left) {
            if (done == 0)
                return -EFAULT;
            break;
        }
    }
    return done;
}

static const struct file_operations cyclic_fops = {
    .owner = THIS_MODULE,
    .read  = cyclic_read,
    .write = cyclic_write,
};

/* ---------- Registration ---------- */

/* The cdev and the device live and die together */
struct cyclic_dev {
    struct device dev;
    struct cdev cdev;
};

static dev_t cyclic_devt;            /* major + minor */
static struct cyclic_dev *cyclic;

static const struct class cyclic_class = {
    .name = "cyclic",
};

/* Runs when the last reference is dropped */
static void cyclic_release(struct device *dev)
{
    kfree(container_of(dev, struct cyclic_dev, dev));
}

/* ---------- Load and unload ---------- */

static int __init cyclic_init(void)
{
    int err;

    /* 1. Reserve a major and one minor */
    err = alloc_chrdev_region(&cyclic_devt, 0, 1,
                              DEVICE_NAME);
    if (err)
        return err;

    /* 2. Create /sys/class/cyclic */
    err = class_register(&cyclic_class);
    if (err)
        goto err_region;

    /* 3. Prepare the device (not visible yet) */
    cyclic = kzalloc(sizeof(*cyclic), GFP_KERNEL);
    if (!cyclic) {
        err = -ENOMEM;
        goto err_class;
    }
    device_initialize(&cyclic->dev);
    cyclic->dev.class = &cyclic_class;
    cyclic->dev.devt = cyclic_devt;
    cyclic->dev.release = cyclic_release;
    err = dev_set_name(&cyclic->dev, DEVICE_NAME);
    if (err)
        goto err_device;

    /* 4. Connect the file operations */
    cdev_init(&cyclic->cdev, &cyclic_fops);
    cyclic->cdev.owner = THIS_MODULE;

    /* 5. Go live: cdev_add() + device_add() */
    err = cdev_device_add(&cyclic->cdev, &cyclic->dev);
    if (err)
        goto err_device;

    pr_info("cyclic_c_alt: loaded, major = %d, lock = %s\n",
            MAJOR(cyclic_devt),
            use_spinlock ? "spinlock" : "mutex");
    return 0;

err_device:
    put_device(&cyclic->dev);   /* not kfree() */
err_class:
    class_unregister(&cyclic_class);
err_region:
    unregister_chrdev_region(cyclic_devt, 1);
    return err;
}

static void __exit cyclic_exit(void)
{
    cdev_device_del(&cyclic->cdev, &cyclic->dev);
    put_device(&cyclic->dev);
    class_unregister(&cyclic_class);
    unregister_chrdev_region(cyclic_devt, 1);
    pr_info("cyclic_c_alt: unloaded\n");
}

module_init(cyclic_init);
module_exit(cyclic_exit);
MODULE_LICENSE("GPL");
MODULE_DESCRIPTION("Cyclic buffer char device (cdev)");"""

private const val C_ALT_MAKEFILE = """# Makefile (indent the recipe lines with a TAB)
obj-m := cyclic_c_alt.o

KDIR ?= /lib/modules/$(shell uname -r)/build

all:
	$(MAKE) -C $(KDIR) M=$(CURDIR) modules

clean:
	$(MAKE) -C $(KDIR) M=$(CURDIR) clean"""

@Composable
fun ExampleCharDeviceCAltScreen(onBack: () -> Unit) {
    ModuleExampleScaffold(title = "Char Device In C (Alternative)", onBack = onBack) {
        item {
            SectionCard(title = "What This Module Does") {
                BodyText("The same cyclic buffer as Example Char Device In C, with the same reads, writes and use_spinlock parameter. Only the registration differs: instead of misc_register(), it uses the full char device API and gets a major number of its own.\n\nThe device is /dev/cyclic_c_alt, so both modules can be loaded together.\n\nThe code was checked against the kernel source, but it has not been compiled or run.")
            }
        }
        item {
            SectionCard(title = "Which API Is The Latest?") {
                CodeBlock(
                    """register_chrdev()
  oldest: takes 256 minors, no /dev node

alloc_chrdev_region() + cdev_add()
  + device_create()
  newer: cdev and device are separate objects

alloc_chrdev_region() + cdev_device_add()
  newest (Linux 4.12): cdev and device are
  added together and share one lifetime"""
                )
                BodyText("This example uses the last one. The kernel documentation recommends it whenever the cdev and the device are members of the same structure.")
            }
        }
        item {
            SectionCard(title = "cyclic_c_alt.c") {
                CodeBlock(C_ALT_SOURCE)
            }
        }
        item {
            SectionCard(title = "How The Registration Works") {
                BodyText("alloc_chrdev_region — reserves device numbers. The kernel picks a free major. Nothing can be opened yet.")
                BodyText("\nclass_register — creates /sys/class/cyclic. udev needs the device to belong to a class in order to create its /dev node.")
                BodyText("\ndevice_initialize — starts reference counting on the device. From here on, free it with put_device(), never with kfree().")
                BodyText("\ncdev_init — connects the cdev to the file_operations.")
                BodyText("\ncdev_device_add — makes the cdev live, then adds the device, which makes udev create /dev/cyclic_c_alt. It also makes the cdev hold a reference on the device.")
                BodyText("\ncyclic_release — frees the structure when the last reference is gone, so it can never disappear under a cdev that is still in use.")
            }
        }
        item {
            SectionCard(title = "Order Matters") {
                CodeBlock(
                    """Load                      Unload
1 alloc_chrdev_region     4 unregister_chrdev_region
2 class_register          3 class_unregister
3 device_initialize       2 put_device
4 cdev_device_add         1 cdev_device_del"""
                )
                BodyText("Unloading runs in the opposite order. The goto labels do the same when loading fails halfway: each label undoes only what already succeeded.\n\ncdev_device_add comes last because a program may open the device before the call even returns. Everything the device needs must be ready by then.")
            }
        }
        item {
            SectionCard(title = "Kernel Version And Flags") {
                BodyText("No special flags: CONFIG_MODULES=y and the headers of the running kernel are enough. See Example Char Device In C for the install commands.\n\nThe listing needs Linux 6.4 or newer, because older kernels do not accept a const class. For 4.12 to 6.3, remove const from cyclic_class.")
            }
        }
        item {
            SectionCard(title = "Compile And Build") {
                BodyText("Put cyclic_c_alt.c and this Makefile in one folder:")
                CodeBlock(C_ALT_MAKEFILE)
                CodeBlock(
                    """make
modinfo ./cyclic_c_alt.ko"""
                )
            }
        }
        item {
            SectionCard(title = "Load And Test") {
                CodeBlock(
                    """sudo insmod cyclic_c_alt.ko
sudo dmesg | tail -1
# cyclic_c_alt: loaded, major = 240, lock = mutex
# (your major may differ)

# The module has its own major number
grep cyclic /proc/devices
# 240 cyclic_c_alt
ls -l /dev/cyclic_c_alt
# crw------- 1 root root 240, 0 ...
ls /sys/class/cyclic
# cyclic_c_alt

echo "hello" | sudo tee /dev/cyclic_c_alt
sudo cat /dev/cyclic_c_alt
# hello

# Reload with a spinlock
sudo rmmod cyclic_c_alt
sudo insmod cyclic_c_alt.ko use_spinlock=1
cat /sys/module/cyclic_c_alt/parameters/use_spinlock
# Y

sudo rmmod cyclic_c_alt"""
                )
            }
        }
        item {
            SectionCard(title = "Compared With The miscdevice Version") {
                CodeBlock(
                    """Major number
  misc  shared major 10
  cdev  its own, chosen by the kernel

Minor numbers
  misc  one per registration
  cdev  as many as you reserve

sysfs class
  misc  /sys/class/misc
  cdev  your own

Calls to load / unload
  misc  1 / 1
  cdev  6 / 4

Listed in
  misc  /proc/misc
  cdev  /proc/devices"""
                )
                BodyText("For a single device like this one, miscdevice is the better choice. The longer way pays off when a driver has many device instances or needs its own class.")
            }
        }
    }
}
