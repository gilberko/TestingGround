package com.example.linuxapp.screens.kernel

import androidx.compose.runtime.Composable

private const val KTASK_HEADER = """/* ktask_ioctl.h - shared by module and program */
#ifndef KTASK_IOCTL_H
#define KTASK_IOCTL_H

#include <linux/ioctl.h>
#include <linux/types.h>

struct ktask_request {
    __u32 iterations;   /* 1 to 5 */
    __u32 number;       /* n, the number to print */
    __u32 delay_ms;     /* sleep before each print */
};

#define KTASK_START _IOW('K', 1, struct ktask_request)

#endif"""

private const val KTASK_SOURCE = """// SPDX-License-Identifier: GPL-2.0
/* ktask_mod.c - run small tasks in kernel threads,
 * started by an ioctl on /dev/ktask */

#define pr_fmt(fmt) "ktask: " fmt

#include <linux/err.h>
#include <linux/fs.h>
#include <linux/jiffies.h>
#include <linux/kernel.h>
#include <linux/kthread.h>
#include <linux/miscdevice.h>
#include <linux/module.h>
#include <linux/mutex.h>
#include <linux/sched.h>
#include <linux/sched/task.h>
#include <linux/uaccess.h>
#include <linux/wait.h>

#include "ktask_ioctl.h"

#define MAX_THREADS    10
#define MAX_ITERATIONS 5
#define MAX_DELAY_MS   60000

struct ktask_slot {
    struct task_struct *task;    /* NULL = free slot */
    struct ktask_request req;
    bool done;                   /* set by the thread */
};

static struct ktask_slot slots[MAX_THREADS];
static DEFINE_MUTEX(slots_lock);

/* Nobody wakes this queue. It only gives the threads a
 * place to sleep until the timeout or kthread_stop(). */
static DECLARE_WAIT_QUEUE_HEAD(sleep_queue);

/* ---------- The kernel thread ---------- */

static int ktask_thread(void *data)
{
    struct ktask_slot *slot = data;
    const struct ktask_request *req = &slot->req;
    u32 i;

    for (i = 1; i <= req->iterations; i++) {
        /* Sleep, but wake at once if asked to stop */
        wait_event_interruptible_timeout(sleep_queue,
                kthread_should_stop(),
                msecs_to_jiffies(req->delay_ms));
        if (kthread_should_stop())
            break;

        pr_info("[%s tid=%d] number %u, iteration %u/%u\n",
                current->comm, current->pid,
                req->number, i, req->iterations);
    }

    WRITE_ONCE(slot->done, true);
    return 0;
}

/* ---------- Slots (call with slots_lock held) ---------- */

/* Wait for the thread to end and free its slot */
static void ktask_release(struct ktask_slot *slot)
{
    kthread_stop(slot->task);
    put_task_struct(slot->task);
    slot->task = NULL;
}

/* Return a free slot, or NULL if 10 threads are running */
static struct ktask_slot *ktask_get_slot(void)
{
    int i;

    for (i = 0; i < MAX_THREADS; i++) {
        if (slots[i].task && READ_ONCE(slots[i].done))
            ktask_release(&slots[i]);
        if (!slots[i].task)
            return &slots[i];
    }
    return NULL;
}

static int ktask_start(const struct ktask_request *req)
{
    static unsigned int next_id = 1;
    struct ktask_slot *slot;
    struct task_struct *task;

    slot = ktask_get_slot();
    if (!slot)
        return -EBUSY;

    slot->req = *req;
    slot->done = false;

    /* Created, but not running yet */
    task = kthread_create(ktask_thread, slot,
                          "ktask/%u", next_id);
    if (IS_ERR(task))
        return PTR_ERR(task);
    next_id++;

    /* Keep task valid even after the thread has ended */
    get_task_struct(task);
    slot->task = task;
    wake_up_process(task);
    return 0;
}

/* ---------- The char device ---------- */

static long ktask_ioctl(struct file *file,
                        unsigned int cmd,
                        unsigned long arg)
{
    struct ktask_request req;
    int ret;

    if (cmd != KTASK_START)
        return -ENOTTY;
    if (copy_from_user(&req, (void __user *)arg,
                       sizeof(req)))
        return -EFAULT;
    if (req.iterations < 1 ||
        req.iterations > MAX_ITERATIONS ||
        req.delay_ms > MAX_DELAY_MS)
        return -EINVAL;

    mutex_lock(&slots_lock);
    ret = ktask_start(&req);
    mutex_unlock(&slots_lock);
    return ret;
}

static const struct file_operations ktask_fops = {
    .owner          = THIS_MODULE,
    .unlocked_ioctl = ktask_ioctl,
};

static struct miscdevice ktask_misc = {
    .minor = MISC_DYNAMIC_MINOR,
    .name  = "ktask",
    .fops  = &ktask_fops,
};

/* ---------- Load and unload ---------- */

static int __init ktask_init(void)
{
    int err = misc_register(&ktask_misc);

    if (err)
        return err;
    pr_info("loaded\n");
    return 0;
}

static void __exit ktask_exit(void)
{
    int i;

    /* 1. No new requests */
    misc_deregister(&ktask_misc);

    /* 2. Stop the threads and wait for each one */
    mutex_lock(&slots_lock);
    for (i = 0; i < MAX_THREADS; i++)
        if (slots[i].task)
            ktask_release(&slots[i]);
    mutex_unlock(&slots_lock);

    pr_info("unloaded\n");
}

module_init(ktask_init);
module_exit(ktask_exit);
MODULE_LICENSE("GPL");
MODULE_DESCRIPTION("Kernel threads started by ioctl");"""

private const val KTASK_USER_SOURCE = """/* ktask_run.c - ask the module to start one task */
#include <errno.h>
#include <fcntl.h>
#include <limits.h>
#include <stdio.h>
#include <stdlib.h>
#include <sys/ioctl.h>
#include <unistd.h>

#include "ktask_ioctl.h"

/* Convert text to a 32-bit number, or exit */
static __u32 to_u32(const char *text)
{
    char *end;
    unsigned long long value;

    errno = 0;
    value = strtoull(text, &end, 10);
    if (errno || end == text || *end || *text == '-' ||
        value > UINT_MAX) {
        fprintf(stderr, "Not a valid number: %s\n", text);
        exit(1);
    }
    return (__u32)value;
}

int main(int argc, char **argv)
{
    struct ktask_request req;
    int fd;

    if (argc != 4) {
        fprintf(stderr,
                "Usage: %s <iterations> <number> <ms>\n",
                argv[0]);
        return 1;
    }
    req.iterations = to_u32(argv[1]);
    req.number     = to_u32(argv[2]);
    req.delay_ms   = to_u32(argv[3]);

    fd = open("/dev/ktask", O_RDWR | O_CLOEXEC);
    if (fd < 0) {
        perror("open /dev/ktask");
        return 1;
    }
    if (ioctl(fd, KTASK_START, &req) < 0) {
        perror("KTASK_START");
        close(fd);
        return 1;
    }
    puts("Task started");
    close(fd);
    return 0;
}"""

private const val KTASK_MAKEFILE = """# Makefile (indent the recipe lines with a TAB)
obj-m := ktask_mod.o

KDIR ?= /lib/modules/$(shell uname -r)/build

all:
	$(MAKE) -C $(KDIR) M=$(CURDIR) modules
	gcc -Wall -Wextra -o ktask_run ktask_run.c

clean:
	$(MAKE) -C $(KDIR) M=$(CURDIR) clean
	rm -f ktask_run"""

@Composable
fun ExampleKthreadIoctlScreen(onBack: () -> Unit) {
    ModuleExampleScaffold(title = "KThread And IOCTL Module", onBack = onBack) {
        item {
            SectionCard(title = "What This Module Does") {
                BodyText("It creates the char device /dev/ktask. A program sends it a task with an ioctl, and the module runs the task in a new kernel thread.\n\nA task has three values:\n• iterations: how many times to repeat, from 1 to 5\n• number: the number n to print\n• delay_ms: how long to sleep before each print, up to 60,000\n\nThe ioctl returns as soon as the thread has started. At most 10 threads can run at once. When one finishes, its place becomes free.\n\nThe code was checked against the kernel source, but it has not been compiled or run.")
            }
        }
        item {
            SectionCard(title = "What The IOCTL Returns") {
                CodeBlock(
                    """0         the thread was started
-EBUSY    10 threads are already running
-EINVAL   iterations or delay out of range
-EFAULT   bad pointer from the program
-ENOTTY   unknown ioctl command
other     the thread could not be created"""
                )
                BodyText("The program does not see these values directly. ioctl() returns -1 and errno holds the positive code, for example EBUSY.")
            }
        }
        item {
            SectionCard(title = "ktask_ioctl.h") {
                CodeBlock(KTASK_HEADER)
                BodyText("_IOW builds the command number from a letter, a number and the size of the structure. W means that the program writes data to the kernel. The __u32 type has the same size in the kernel and in every program.")
            }
        }
        item {
            SectionCard(title = "ktask_mod.c") {
                CodeBlock(KTASK_SOURCE)
            }
        }
        item {
            SectionCard(title = "How It Works") {
                BodyText("copy_from_user — copies the request into kernel memory. The values are checked on that copy, so the program cannot change them afterwards.")
                BodyText("\nslots — one entry per thread. The mutex keeps two programs from taking the same slot. A finished thread is cleaned up when a later request looks for a free slot.")
                BodyText("\nkthread_create + wake_up_process — kthread_run does both in one step. Here they are separate so that get_task_struct runs in between. Otherwise a very short thread could end, and its task_struct could be freed, before we take our reference.")
                BodyText("\nwait_event_interruptible_timeout — sleeps for the given time, but wakes early if kthread_should_stop() becomes true. With msleep, rmmod would have to wait until the sleep ends.")
                BodyText("\nkthread_stop — asks the thread to stop and waits until it has ended. It also works on a thread that already ended, as long as we hold the reference.")
                BodyText("\ncurrent — the thread that is running now. current->comm is its name and current->pid is its thread ID.")
            }
        }
        item {
            SectionCard(title = "Is It A PID Or A Thread ID?") {
                BodyText("The kernel gives every thread its own number and calls it pid. User space calls the same number the thread ID (TID). What user space calls the PID is tgid in the kernel, the ID of the whole thread group.\n\nEach kernel thread is a group of its own, so both numbers are equal and ps shows it as a separate process.")
            }
        }
        item {
            SectionCard(title = "Why Unloading Must Wait") {
                BodyText("The code of the threads is part of the module. If the module disappeared while a thread was sleeping, the thread would wake up in memory that no longer holds its code, and the kernel would crash.\n\nktask_exit therefore removes the device first, so no new task can arrive, and then stops every thread. Tasks that are still running are cut short.")
            }
        }
        item {
            SectionCard(title = "ktask_run.c (The Test Program)") {
                CodeBlock(KTASK_USER_SOURCE)
            }
        }
        item {
            SectionCard(title = "Compile And Build") {
                BodyText("Put the three files and this Makefile in one folder, then run make. The module needs Linux 4.11 or newer and no special kernel flags. See Example Char Device In C for installing the kernel headers.")
                CodeBlock(KTASK_MAKEFILE)
            }
        }
        item {
            SectionCard(title = "Load And Watch With dmesg") {
                CodeBlock(
                    """# Terminal 1: follow the kernel log
sudo dmesg -w

# Terminal 2
sudo insmod ktask_mod.ko
sudo ./ktask_run 3 42 1000
# Task started

# Terminal 1, one line per second:
# ktask: loaded
# ktask: [ktask/1 tid=5121] number 42, iteration 1/3
# ktask: [ktask/1 tid=5121] number 42, iteration 2/3
# ktask: [ktask/1 tid=5121] number 42, iteration 3/3"""
                )
                BodyText("printk writes to the kernel log, not to your terminal. dmesg prints that log, and -w keeps it open and shows new lines as they arrive. Press Ctrl+C to leave it.\n\nUseful variations:")
                CodeBlock(
                    """sudo dmesg -wT              # readable times
sudo dmesg -w | grep ktask  # only this module
sudo dmesg -W               # only new messages
journalctl -kf              # the same with systemd"""
                )
                BodyText("The thread IDs on your machine will differ. sudo is needed because /dev/ktask is accessible only to root by default.")
            }
        }
        item {
            SectionCard(title = "Several Threads And The Limit") {
                CodeBlock(
                    """# Start 11 tasks of about 25 seconds each
for i in $(seq 1 11); do
    sudo ./ktask_run 5 ${'$'}i 5000
done
# Task started        (10 times)
# KTASK_START: Device or resource busy

# See the threads while they run
ps -e | grep ktask/

# Too many iterations
sudo ./ktask_run 6 1 100
# KTASK_START: Invalid argument

# Unload while tasks are running
sudo rmmod ktask_mod
# dmesg: ktask: unloaded"""
                )
                BodyText("The messages of the 10 threads are mixed in the log. The thread name and ID show which line belongs to which task.")
            }
        }
        item {
            SectionCard(title = "Good To Know") {
                BodyText("• The delay is a minimum. The thread wakes when the time is over, but it may wait a little longer for a free CPU.\n\n• For real drivers, a workqueue is often simpler than your own threads. The kernel then manages the threads for you.")
            }
        }
    }
}
