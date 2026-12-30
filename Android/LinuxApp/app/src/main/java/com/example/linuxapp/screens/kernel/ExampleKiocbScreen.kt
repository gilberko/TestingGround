package com.example.linuxapp.screens.kernel

import androidx.compose.runtime.Composable

private const val KIOCB_SOURCE = """// SPDX-License-Identifier: GPL-2.0
/* kiocbdemo.c - asynchronous read_iter and write_iter,
 * completed one second later from a workqueue */

#define pr_fmt(fmt) "kiocbdemo: " fmt

#include <linux/fs.h>
#include <linux/jiffies.h>
#include <linux/kthread.h>
#include <linux/miscdevice.h>
#include <linux/module.h>
#include <linux/mutex.h>
#include <linux/sched/mm.h>
#include <linux/slab.h>
#include <linux/uio.h>
#include <linux/workqueue.h>

#define STORE_SIZE 4096
#define DELAY      HZ       /* one second */

/* What the device holds: the last thing written */
static char store[STORE_SIZE];
static size_t store_len;
static DEFINE_MUTEX(store_lock);

static struct workqueue_struct *demo_wq;

/* One asynchronous request that we still have to answer */
struct demo_request {
    struct delayed_work work;
    struct kiocb       *iocb;

    /* write: our copy of the caller's data */
    char               *data;
    size_t              len;

    /* read: where the answer must go */
    struct iov_iter     to;
    const void         *to_free;
    struct mm_struct   *mm;
};

/* ---------- The real work, used by both paths ---------- */

static ssize_t store_read(loff_t *pos, struct iov_iter *to)
{
    size_t n, done;
    ssize_t ret = 0;            /* 0 = end of the data */

    mutex_lock(&store_lock);
    if (*pos < store_len) {
        n = min_t(size_t, store_len - *pos,
                  iov_iter_count(to));
        done = copy_to_iter(store + *pos, n, to);
        *pos += done;
        ret = (n && !done) ? -EFAULT : done;
    }
    mutex_unlock(&store_lock);
    return ret;
}

static void store_write(const char *data, size_t len)
{
    mutex_lock(&store_lock);
    memcpy(store, data, len);
    store_len = len;
    mutex_unlock(&store_lock);
}

/* ---------- The workqueue: finish a request ---------- */

static void read_work(struct work_struct *work)
{
    struct demo_request *r = container_of(
        to_delayed_work(work), struct demo_request, work);
    ssize_t ret = -EFAULT;

    /* We are in a kernel thread. Borrow the memory of the
     * caller, unless that process has already ended. */
    if (mmget_not_zero(r->mm)) {
        kthread_use_mm(r->mm);
        ret = store_read(&r->iocb->ki_pos, &r->to);
        kthread_unuse_mm(r->mm);
        mmput(r->mm);
    }
    mmdrop(r->mm);

    pr_info("read finished: %zd\n", ret);
    r->iocb->ki_complete(r->iocb, ret);
    /* The iocb may be gone now. Only r is still ours. */
    kfree(r->to_free);
    kfree(r);
}

static void write_work(struct work_struct *work)
{
    struct demo_request *r = container_of(
        to_delayed_work(work), struct demo_request, work);

    store_write(r->data, r->len);

    pr_info("write finished: %zu\n", r->len);
    r->iocb->ki_complete(r->iocb, r->len);
    kfree(r->data);
    kfree(r);
}

/* ---------- Called by the kernel for each request ------ */

static ssize_t demo_read_iter(struct kiocb *iocb,
                              struct iov_iter *to)
{
    struct demo_request *r;

    /* Plain read(): the caller waits, so answer now */
    if (is_sync_kiocb(iocb))
        return store_read(&iocb->ki_pos, to);

    r = kzalloc(sizeof(*r), GFP_KERNEL);
    if (!r)
        return -ENOMEM;

    /* "to" is on the caller's stack: keep a copy */
    r->to_free = dup_iter(&r->to, to, GFP_KERNEL);
    if (!r->to_free && !iter_is_ubuf(&r->to)) {
        kfree(r);
        return -ENOMEM;
    }
    r->iocb = iocb;
    r->mm = current->mm;
    mmgrab(r->mm);

    INIT_DELAYED_WORK(&r->work, read_work);
    queue_delayed_work(demo_wq, &r->work, DELAY);
    /* Do not touch r or iocb from here on */
    return -EIOCBQUEUED;
}

static ssize_t demo_write_iter(struct kiocb *iocb,
                               struct iov_iter *from)
{
    size_t len = iov_iter_count(from);
    struct demo_request *r;
    char *data;

    if (len == 0)
        return 0;
    if (len > STORE_SIZE)
        return -EINVAL;

    /* Copy now, while we run in the caller's process */
    data = kmalloc(len, GFP_KERNEL);
    if (!data)
        return -ENOMEM;
    if (copy_from_iter(data, len, from) != len) {
        kfree(data);
        return -EFAULT;
    }

    /* Plain write(): finish now */
    if (is_sync_kiocb(iocb)) {
        store_write(data, len);
        kfree(data);
        return len;
    }

    r = kzalloc(sizeof(*r), GFP_KERNEL);
    if (!r) {
        kfree(data);
        return -ENOMEM;
    }
    r->iocb = iocb;
    r->data = data;
    r->len = len;

    INIT_DELAYED_WORK(&r->work, write_work);
    queue_delayed_work(demo_wq, &r->work, DELAY);
    return -EIOCBQUEUED;
}

static const struct file_operations demo_fops = {
    .owner      = THIS_MODULE,
    .read_iter  = demo_read_iter,
    .write_iter = demo_write_iter,
};

static struct miscdevice demo_misc = {
    .minor = MISC_DYNAMIC_MINOR,
    .name  = "kiocbdemo",
    .fops  = &demo_fops,
};

/* ---------- Load and unload ---------- */

static int __init demo_init(void)
{
    int err;

    demo_wq = alloc_workqueue("kiocbdemo", WQ_UNBOUND, 0);
    if (!demo_wq)
        return -ENOMEM;

    err = misc_register(&demo_misc);
    if (err) {
        destroy_workqueue(demo_wq);
        return err;
    }
    pr_info("loaded\n");
    return 0;
}

static void __exit demo_exit(void)
{
    misc_deregister(&demo_misc);
    /* Waits for a work function that is just returning */
    destroy_workqueue(demo_wq);
    pr_info("unloaded\n");
}

module_init(demo_init);
module_exit(demo_exit);
MODULE_LICENSE("GPL");
MODULE_DESCRIPTION("Asynchronous read_iter and write_iter");"""

private const val KIOCB_TEST_SOURCE = """/* kiocb_test.c - send one asynchronous write and one
 * asynchronous read to /dev/kiocbdemo */
#define _GNU_SOURCE
#include <errno.h>
#include <fcntl.h>
#include <linux/aio_abi.h>
#include <stdint.h>
#include <stdio.h>
#include <string.h>
#include <sys/syscall.h>
#include <time.h>
#include <unistd.h>

static double now(void)
{
    struct timespec ts;

    clock_gettime(CLOCK_MONOTONIC, &ts);
    return ts.tv_sec + ts.tv_nsec / 1e9;
}

/* Send one request, then wait for its result.
 * Returns the number of bytes, or -1. */
static long run(aio_context_t ctx, int fd, int op,
                void *buf, size_t len)
{
    const char *name =
        op == IOCB_CMD_PWRITE ? "write" : "read";
    struct iocb cb, *list[1] = { &cb };
    struct io_event ev;
    double start = now();
    long n;

    memset(&cb, 0, sizeof(cb));
    cb.aio_fildes = fd;
    cb.aio_lio_opcode = op;
    cb.aio_buf = (uintptr_t)buf;
    cb.aio_nbytes = len;

    if (syscall(SYS_io_submit, ctx, 1, list) != 1) {
        perror("io_submit");
        return -1;
    }
    printf("%s: submitted after %.3f s\n",
           name, now() - start);

    /* The program could do other work here */

    do {
        n = syscall(SYS_io_getevents, ctx, 1, 1, &ev, NULL);
    } while (n < 0 && errno == EINTR);
    if (n != 1) {
        perror("io_getevents");
        return -1;
    }
    if (ev.res < 0) {
        fprintf(stderr, "%s: %s\n",
                name, strerror((int)-ev.res));
        return -1;
    }
    printf("%s: %lld bytes after %.3f s\n",
           name, (long long)ev.res, now() - start);
    return (long)ev.res;
}

int main(void)
{
    char text[] = "Hello async";
    char answer[64];
    aio_context_t ctx = 0;
    long n;
    int fd;

    fd = open("/dev/kiocbdemo", O_RDWR | O_CLOEXEC);
    if (fd < 0) {
        perror("open /dev/kiocbdemo");
        return 1;
    }
    if (syscall(SYS_io_setup, 8, &ctx) < 0) {
        perror("io_setup");
        return 1;
    }

    if (run(ctx, fd, IOCB_CMD_PWRITE,
            text, strlen(text)) < 0)
        return 1;
    n = run(ctx, fd, IOCB_CMD_PREAD,
            answer, sizeof(answer));
    if (n < 0)
        return 1;
    printf("The device returned: %.*s\n", (int)n, answer);

    syscall(SYS_io_destroy, ctx);
    close(fd);
    return 0;
}"""

private const val KIOCB_MAKEFILE = """# Makefile (indent the recipe lines with a TAB)
obj-m := kiocbdemo.o

KDIR ?= /lib/modules/$(shell uname -r)/build

all:
	$(MAKE) -C $(KDIR) M=$(CURDIR) modules
	gcc -Wall -Wextra -o kiocb_test kiocb_test.c

clean:
	$(MAKE) -C $(KDIR) M=$(CURDIR) clean
	rm -f kiocb_test"""

@Composable
fun ExampleKiocbScreen(onBack: () -> Unit) {
    ModuleExampleScaffold(title = "KIOCB: Async Read and Write", onBack = onBack) {
        item {
            SectionCard(title = "What This Module Does") {
                BodyText("It creates the char device /dev/kiocbdemo, which remembers the last thing written to it, up to 4096 bytes.\n\nAn asynchronous read or write returns to the program immediately. One second later a workqueue does the job and reports the result. The second stands for slow hardware, and makes the delay easy to see.\n\nA plain read() or write() works too, and is answered at once.\n\nThe kernel functions were checked against the Linux 7.4 source, but the code has not been compiled or run.")
            }
        }
        item {
            SectionCard(title = "What Is a kiocb?") {
                BodyText("Short for kernel I/O control block. It represents one read or write request. We keep the pointer, and later call its ki_complete function to say that the request is done.")
                CodeBlock(
                    """program         demo_read_iter        workqueue
io_submit ----> save the request
                queue the work
          <---- return -EIOCBQUEUED
does other
things                                one second later:
                                      copy the data
gets the
result   <--------------------------- ki_complete()"""
                )
            }
        }
        item {
            SectionCard(title = "kiocbdemo.c") {
                CodeBlock(KIOCB_SOURCE)
            }
        }
        item {
            SectionCard(title = "How It Works") {
                BodyText("is_sync_kiocb — tells us whether the caller waits. For read() and write() we must finish before returning. Returning -EIOCBQUEUED there would crash the kernel on purpose, with a BUG.")
                BodyText("\n-EIOCBQUEUED — means \"I accepted the request and will report later\". The program never sees this value.")
                BodyText("\nki_complete — reports the number of bytes, or a negative error. It must be called exactly once for each request that returned -EIOCBQUEUED.")
                BodyText("\nqueue_delayed_work — runs our function in a kernel thread after the delay. A real driver would call queue_work() from its interrupt handler when the hardware is done.")
                BodyText("\ncontainer_of — the workqueue gives us a pointer to the work item. This finds the request that contains it.")
            }
        }
        item {
            SectionCard(title = "Why Read Is Harder Than Write") {
                BodyText("For a write, we copy the program's data at the start, while we still run in its process. The workqueue then needs only our own copy.\n\nFor a read, the data goes the other way and only at the end. By then we run in a kernel thread, where the program's addresses mean nothing. So we keep two things:\n\n• a copy of the iov_iter, which describes the program's buffer (dup_iter)\n• the program's address space (mm)\n\nkthread_use_mm() lets the kernel thread use that address space for a moment, and then copy_to_iter() works normally.\n\nmmgrab() keeps only the mm structure alive. mmget_not_zero() checks that the memory behind it still exists. If the process has ended, there is nowhere to copy to.")
            }
        }
        item {
            SectionCard(title = "The Rules in Short") {
                CodeBlock(
                    """We return        Meaning           Call ki_complete?
0 or more        done, n bytes     no
-EIOCBQUEUED     will finish later yes, exactly once
other negative   failed            no"""
                )
                BodyText("• After queue_delayed_work(), don't touch the request in demo_read_iter. The work may already have finished and freed it.\n\n• After ki_complete(), don't touch the iocb.")
            }
        }
        item {
            SectionCard(title = "kiocb_test.c (The Test Program)") {
                CodeBlock(KIOCB_TEST_SOURCE)
                BodyText("This uses the Linux AIO system calls directly, so no library is needed. io_submit() starts a request and io_getevents() waits for a result. The buffer must stay valid until the result arrives.")
            }
        }
        item {
            SectionCard(title = "Compile And Build") {
                BodyText("Put the two .c files and this Makefile in one folder, then run make. The module needs Linux 6.0 or newer. See Example Char Device In C for installing the kernel headers.")
                CodeBlock(KIOCB_MAKEFILE)
            }
        }
        item {
            SectionCard(title = "Run It") {
                CodeBlock(
                    """sudo insmod kiocbdemo.ko
sudo ./kiocb_test

# Expected (the times will differ a little):
# write: submitted after 0.000 s
# write: 11 bytes after 1.0 s
# read: submitted after 0.000 s
# read: 11 bytes after 1.0 s
# The device returned: Hello async

# A plain read is answered at once
sudo cat /dev/kiocbdemo

sudo dmesg | grep kiocbdemo
# kiocbdemo: loaded
# kiocbdemo: write finished: 11
# kiocbdemo: read finished: 11

sudo rmmod kiocbdemo"""
                )
                BodyText("The important line is \"submitted after 0.000 s\". The program was free during the whole second.")
            }
        }
        item {
            SectionCard(title = "Is It Safe to Unload?") {
                BodyText("Yes. Each waiting request holds the open file, and the open file holds the module, so rmmod fails while something is pending.\n\nWhat remains is the short moment after ki_complete(), when our function still has a few lines to run. destroy_workqueue() waits for that.")
            }
        }
        item {
            SectionCard(title = "Good To Know") {
                BodyText("• io_uring uses the same read_iter and write_iter, so this device works with it too.\n\n• Every request here ends after one second. If a request may wait forever, for example for a key press, you also need a way to cancel it.\n\n• Two requests may run at the same time and finish in any order. The mutex protects the data, but not the order.\n\nHow To Pend Operations explains the rules in detail and has a larger example, in which a read waits for data and can be cancelled.")
            }
        }
    }
}
