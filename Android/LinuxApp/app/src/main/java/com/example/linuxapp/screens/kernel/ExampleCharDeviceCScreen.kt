package com.example.linuxapp.screens.kernel

import androidx.compose.runtime.Composable

private const val C_SOURCE = """// SPDX-License-Identifier: GPL-2.0
/* cyclic_c.c - char device over a cyclic buffer */

#include <linux/fs.h>
#include <linux/minmax.h>
#include <linux/miscdevice.h>
#include <linux/module.h>
#include <linux/mutex.h>
#include <linux/spinlock.h>
#include <linux/uaccess.h>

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

static struct miscdevice cyclic_misc = {
    .minor = MISC_DYNAMIC_MINOR,
    .name  = "cyclic_c",
    .fops  = &cyclic_fops,
};

/* ---------- Load and unload ---------- */

static int __init cyclic_init(void)
{
    int err = misc_register(&cyclic_misc);

    if (err)
        return err;
    pr_info("cyclic_c: loaded, lock = %s\n",
            use_spinlock ? "spinlock" : "mutex");
    return 0;
}

static void __exit cyclic_exit(void)
{
    misc_deregister(&cyclic_misc);
    pr_info("cyclic_c: unloaded\n");
}

module_init(cyclic_init);
module_exit(cyclic_exit);
MODULE_LICENSE("GPL");
MODULE_DESCRIPTION("Cyclic buffer char device");"""

private const val C_MAKEFILE = """# Makefile (indent the recipe lines with a TAB)
obj-m := cyclic_c.o

KDIR ?= /lib/modules/$(shell uname -r)/build

all:
	$(MAKE) -C $(KDIR) M=$(CURDIR) modules

clean:
	$(MAKE) -C $(KDIR) M=$(CURDIR) clean"""

@Composable
fun ExampleCharDeviceCScreen(onBack: () -> Unit) {
    ModuleExampleScaffold(title = "Char Device In C", onBack = onBack) {
        item {
            SectionCard(title = "What This Module Does") {
                BodyText("The same device as the Rust example, written in C. It creates /dev/cyclic_c, backed by a 4096-byte cyclic (ring) buffer in the kernel.\n\n• Writing stores bytes. When the buffer is full, the oldest bytes are overwritten.\n• Reading removes the oldest bytes and returns them. An empty buffer returns 0 (end of file).\n• The load parameter use_spinlock chooses a mutex (default) or a spinlock.\n\nThe code was checked against the kernel source, but it has not been compiled or run.")
            }
        }
        item {
            SectionCard(title = "cyclic_c.c") {
                CodeBlock(C_SOURCE)
            }
        }
        item {
            SectionCard(title = "How It Works") {
                BodyText("module_param — creates the load parameter. Mode 0444 makes it readable, but not writable, in /sys/module/cyclic_c/parameters/use_spinlock. It must stay read-only: changing it while the lock is held would unlock the wrong lock.")
                BodyText("\nmiscdevice — the shortest way to make a char device. The kernel picks a minor number, and udev creates the /dev node. No alloc_chrdev_region, cdev or class is needed. Example Char Device In C (Alternative) shows the same module with them.")
                BodyText("\n.owner = THIS_MODULE — keeps the module loaded while the device is open. rmmod then reports that the module is in use.")
                BodyText("\nring_lock / ring_unlock — the only code that knows which lock is in use.")
                BodyText("\nchunk — copy_to_user and copy_from_user may sleep, which is forbidden while holding a spinlock. Data therefore passes through a small buffer on the stack, and the lock is held only while touching the ring.")
            }
        }
        item {
            SectionCard(title = "Kernel Flags You Need") {
                BodyText("No special flags. Any kernel with loadable module support (CONFIG_MODULES=y) works, and practically every distribution enables it. You only need the headers of the running kernel.")
                CodeBlock(
                    """# Debian / Ubuntu
sudo apt install build-essential \
    linux-headers-$(uname -r)

# Fedora
sudo dnf install gcc make \
    kernel-devel-$(uname -r)

# Arch
sudo pacman -S base-devel linux-headers"""
                )
            }
        }
        item {
            SectionCard(title = "Compile And Build") {
                BodyText("Put cyclic_c.c and this Makefile in one folder:")
                CodeBlock(C_MAKEFILE)
                CodeBlock(
                    """make
ls *.ko
# cyclic_c.ko

modinfo ./cyclic_c.ko
# parm: use_spinlock:true=spinlock, ... (bool)"""
                )
                BodyText("make -C switches to the kernel's own build system, and M= tells it where your module is. If the kernel was built with Clang, add LLVM=1.")
            }
        }
        item {
            SectionCard(title = "Load And Test") {
                CodeBlock(
                    """# Load with a mutex (default)
sudo insmod cyclic_c.ko
sudo dmesg | tail -1
# cyclic_c: loaded, lock = mutex

echo "hello" | sudo tee /dev/cyclic_c
echo "world" | sudo tee /dev/cyclic_c
sudo cat /dev/cyclic_c
# hello
# world

# Reload with a spinlock
sudo rmmod cyclic_c
sudo insmod cyclic_c.ko use_spinlock=1
cat /sys/module/cyclic_c/parameters/use_spinlock
# Y

# Overflow: write 5000 bytes, 4096 remain
head -c 5000 /dev/zero | \
    sudo tee /dev/cyclic_c > /dev/null
sudo cat /dev/cyclic_c | wc -c
# 4096

sudo rmmod cyclic_c"""
                )
                BodyText("If insmod says \"Key was rejected by service\", Secure Boot requires signed modules. Sign the module or test in a virtual machine, which is the safer place to try kernel code anyway.")
            }
        }
        item {
            SectionCard(title = "C Compared With Rust") {
                CodeBlock(
                    """Locking
  C     nothing stops you touching ring_buf
        without the lock
  Rust  data is reachable only through lock()

Unlocking
  C     by hand on every path
  Rust  automatic at end of scope

Buffer overrun
  C     silent memory corruption
  Rust  bounds-checked: stops with a kernel BUG

Cleanup
  C     module_exit must undo module_init
  Rust  done by drop

Kernel needed
  C     any with module support
  Rust  CONFIG_RUST=y, 6.19+ for this example

API changes between kernels
  C     occasional
  Rust  frequent, still maturing"""
                )
                BodyText("Rust does not prevent every mistake. Sleeping while holding a spinlock, for example, still compiles in both languages.")
            }
        }
    }
}
