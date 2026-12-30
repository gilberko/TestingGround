package com.example.linuxapp.screens.kernel

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

private val PEND_TABS = listOf(
    SectionTab("Sleeping") { pendSleepingTab() },
    SectionTab("Async With kiocb") { kiocbTab() },
    SectionTab("Async Example") { kiocbExampleTab() }
)

@Composable
fun KernelPendOperationsScreen(onBack: () -> Unit) {
    TabbedSectionScreen(title = "How To Pend Operations", onBack = onBack, tabs = PEND_TABS)
}

private fun LazyListScope.pendSleepingTab() {
    item {
        SectionCard(title = "Why Pend / Sleep in a Driver?") {
            BodyText(
                "A driver often needs to wait for an event — e.g. a char device read() that blocks until data " +
                "arrives, or a command that sleeps until hardware signals completion. The kernel provides three " +
                "escalating levels of abstraction for this: manual state manipulation, wait queues, and completions."
            )
        }
        Spacer(Modifier.height(12.dp))
    }
    item {
        SectionCard(title = "Option 1 — set_current_state + schedule()") {
            BodyText("The low-level building block. You control the task state directly.")
            Spacer(Modifier.height(8.dp))

            BodyText("set_current_state(state) vs __set_current_state(state)")
            Spacer(Modifier.height(4.dp))
            BodyText(
                "set_current_state() calls smp_store_mb() internally — a store + full memory barrier. " +
                "This ensures the state change is visible to all CPUs before the subsequent condition check. " +
                "Without the barrier there is a race: another CPU could set data_ready and call wake_up_process " +
                "(which sees TASK_RUNNING and does nothing) while this CPU then reads data_ready as false and " +
                "sleeps — hanging forever.\n\n" +
                "__set_current_state() is a plain assignment with no barrier. It is safe only when ordering " +
                "is already guaranteed — typically when restoring TASK_RUNNING after breaking out of the loop, " +
                "where you have already confirmed the condition and no waker race is possible."
            )
            Spacer(Modifier.height(8.dp))

            BodyText("Why use a loop?")
            Spacer(Modifier.height(4.dp))
            BodyText(
                "A TASK_INTERRUPTIBLE task can be woken spuriously by a signal before the condition is true. " +
                "The loop re-checks the condition after each wake-up, returns if a signal is pending, and otherwise sets the state again " +
                "and calls schedule() again. Without the loop, a signal wake-up would cause the driver to " +
                "proceed with no data — a bug."
            )
            Spacer(Modifier.height(8.dp))

            CodeBlock(
                """/* ---- sleeping side (e.g. char device read()) ---- */
static struct task_struct *waiting_task;
static int data_ready;

ssize_t my_read(struct file *f, char __user *buf,
                size_t len, loff_t *off)
{
    waiting_task = current;

    for (;;) {
        /* barrier ensures state visible before condition check */
        set_current_state(TASK_INTERRUPTIBLE);
        if (data_ready)
            break;
        if (signal_pending(current)) {   /* or we would spin */
            __set_current_state(TASK_RUNNING);
            return -ERESTARTSYS;
        }
        schedule();   /* yield CPU; woken by wake_up_process */
        /* loop: re-check — the wake-up may have been spurious */
    }
    /* no barrier needed — condition already confirmed */
    __set_current_state(TASK_RUNNING);

    /* copy data to user ... */
    data_ready = 0;
    return copy_to_user(buf, ...) ? -EFAULT : len;
}

/* ---- waking side (e.g. IRQ handler or write()) ---- */
void produce_data(void)
{
    data_ready = 1;
    if (waiting_task)
        wake_up_process(waiting_task); /* sets TASK_RUNNING, enqueues */
}"""
            )
            Spacer(Modifier.height(8.dp))
            BodyText(
                "Limitations: you manage the task pointer yourself, must handle the NULL case, " +
                "and only one waiter is supported without extra bookkeeping. " +
                "For anything beyond a toy example, use wait queues instead."
            )
        }
        Spacer(Modifier.height(12.dp))
    }
    item {
        SectionCard(title = "Option 2 — Wait Queues (recommended for drivers)") {
            BodyText(
                "Wait queues automate the set_current_state / schedule loop, handle multiple waiters, " +
                "and correctly close the race between condition check and sleep. " +
                "The wait_event* macros re-evaluate the condition expression each time the task is woken."
            )
            Spacer(Modifier.height(8.dp))

            BodyText("Declaration")
            CodeBlock(
                """/* Static (global or in a struct): */
DECLARE_WAIT_QUEUE_HEAD(my_wq);

/* Dynamic (runtime init): */
wait_queue_head_t my_wq;
init_waitqueue_head(&my_wq);"""
            )
            Spacer(Modifier.height(8.dp))

            BodyText("Sleeping — wait_event variants")
            CodeBlock(
                """/* Uninterruptible — use sparingly, cannot be killed by signals: */
wait_event(my_wq, condition);

/* Interruptible — recommended for most drivers: */
int ret = wait_event_interruptible(my_wq, condition);
if (ret == -ERESTARTSYS)   /* signal interrupted */
    return -EINTR;

/* With timeout (in jiffies): */
long ret = wait_event_interruptible_timeout(
                my_wq, condition, msecs_to_jiffies(500));
/* ret > 0: condition met; ret == 0: timed out; ret < 0: signal */

/* Uninterruptible with timeout: */
long ret = wait_event_timeout(my_wq, condition,
                              msecs_to_jiffies(500));"""
            )
            Spacer(Modifier.height(8.dp))

            BodyText("Waking — wake_up variants")
            CodeBlock(
                """/* Wake sleeping tasks, interruptible or not. All normal waiters,
   but at most ONE exclusive waiter: */
wake_up(&my_wq);

/* Wake only TASK_INTERRUPTIBLE tasks: */
wake_up_interruptible(&my_wq);

/* The same, but wakes ALL exclusive waiters too: */
wake_up_all(&my_wq);"""
            )
            Spacer(Modifier.height(8.dp))

            BodyText("Full char device example")
            CodeBlock(
                """static DECLARE_WAIT_QUEUE_HEAD(read_wq);
static int data_ready;

/* Called from IRQ handler or write() path: */
void signal_data_ready(void)
{
    data_ready = 1;
    wake_up_interruptible(&read_wq);
}

ssize_t my_read(struct file *f, char __user *buf,
                size_t len, loff_t *off)
{
    int ret;

    ret = wait_event_interruptible(read_wq, data_ready != 0);
    if (ret)            /* -ERESTARTSYS */
        return -EINTR;

    data_ready = 0;
    /* copy to user ... */
    return len;
}"""
            )
        }
        Spacer(Modifier.height(12.dp))
    }
    item {
        SectionCard(title = "Option 3 — Completions (one-shot events)") {
            BodyText(
                "Completions are optimised for \"wait until X has happened exactly once\" — e.g. wait for a " +
                "DMA transfer to finish, wait for a kernel thread to initialise, or wait for hardware ready. " +
                "Unlike wait queues there is no condition expression to evaluate; you simply signal done once."
            )
            Spacer(Modifier.height(8.dp))

            BodyText("Declaration")
            CodeBlock(
                """/* Static: */
DECLARE_COMPLETION(my_comp);

/* Dynamic: */
struct completion my_comp;
init_completion(&my_comp);

/* On stack (short-lived, e.g. inside a function): */
DECLARE_COMPLETION_ONSTACK(my_comp);"""
            )
            Spacer(Modifier.height(8.dp))

            BodyText("Waiting")
            CodeBlock(
                """/* Uninterruptible: */
wait_for_completion(&my_comp);

/* Interruptible (returns -ERESTARTSYS on signal): */
int ret = wait_for_completion_interruptible(&my_comp);

/* With timeout (returns remaining jiffies, or 0 on timeout): */
unsigned long ret = wait_for_completion_timeout(
                        &my_comp, msecs_to_jiffies(1000));

/* Interruptible + timeout: */
long ret = wait_for_completion_interruptible_timeout(
                &my_comp, msecs_to_jiffies(1000));"""
            )
            Spacer(Modifier.height(8.dp))

            BodyText("Signaling")
            CodeBlock(
                """/* Wake one waiter (common): */
complete(&my_comp);

/* Wake all waiters and mark permanently done: */
complete_all(&my_comp);"""
            )
            Spacer(Modifier.height(8.dp))

            BodyText("reinit_completion — when and why")
            Spacer(Modifier.height(4.dp))
            BodyText(
                "The counter inside a completion is 0 while it is not done. complete() adds 1 and each finished " +
                "wait subtracts 1; complete_all() sets it to the maximum, so it stays done. " +
                "To reuse it for the next operation call reinit_completion(&c) to reset it to \"not done\".\n\n" +
                "Critical ordering rule: call reinit_completion() BEFORE starting the new operation " +
                "(before you issue the command that will call complete()). " +
                "If you call it after, there is a race: complete() fires between the new operation starting " +
                "and your reinit_completion() call — reinit resets the counter after it was already " +
                "signaled, and the next wait_for_completion() hangs forever.\n\n" +
                "Never call reinit_completion() while a waiter is already sleeping on it."
            )
            Spacer(Modifier.height(8.dp))

            CodeBlock(
                """static struct completion dma_done;

/* One-time init: */
init_completion(&dma_done);

void start_dma_transfer(void)
{
    /* Correct reuse pattern — reset BEFORE triggering */
    reinit_completion(&dma_done);
    issue_dma_command();          /* hardware will call complete() on IRQ */
    wait_for_completion(&dma_done);
    /* transfer is finished here */
}

/* Called from DMA IRQ handler: */
void dma_irq_handler(void)
{
    complete(&dma_done);
}"""
            )
        }
        Spacer(Modifier.height(12.dp))
    }
    item {
        SectionCard(title = "Comparison") {
            CodeBlock(
                """Method                        Best for                  Interruptible   Loop
---------------------------------------------------------------------
set_current_state+schedule    Manual/learning           manual          manual
wait_event*()                 General driver sleep/wake yes (variant)   automatic
completions                   One-shot "done" events    yes (variant)   N/A"""
            )
            Spacer(Modifier.height(8.dp))
            BodyText(
                "Rule of thumb: use completions for \"wait for hardware/thread done once\", " +
                "wait queues for \"wait until a condition becomes true\", and raw " +
                "set_current_state only when you need precise manual control."
            )
        }
        Spacer(Modifier.height(12.dp))
    }
}

private fun LazyListScope.kiocbTab() {
    item {
        SectionCard(title = "Return Now, Complete Later") {
            BodyText("The options in the Sleeping tab block the calling thread. There is another way: tell the caller \"I queued your request\", return immediately, and report the result later. This is asynchronous I/O.")
            CodeBlock(
                """caller                 our driver             later
io_submit() ------> read_iter(iocb, iter)
                      remember iocb and iter
           <------    return -EIOCBQUEUED
does other work
                                              data arrives
                                              copy to the buffer
event is ready <----------------------------- iocb->ki_complete(
                                                 iocb, bytes)"""
            )
            BodyText("If you know Windows: this is IoMarkIrpPending() with STATUS_PENDING, and later IoCompleteRequest(). The kiocb plays the role of the IRP.")
        }
    }
    item {
        SectionCard(title = "read_iter and write_iter") {
            BodyText("Plain read and write in file_operations have no object that represents the request, so they can't be asynchronous. The _iter versions receive one:")
            CodeBlock(
                """ssize_t (*read_iter) (struct kiocb *iocb, struct iov_iter *to);
ssize_t (*write_iter)(struct kiocb *iocb, struct iov_iter *from);

struct kiocb {                 /* the request (main fields) */
    struct file *ki_filp;      /* the open file             */
    loff_t       ki_pos;       /* position in the file      */
    void       (*ki_complete)(struct kiocb *iocb, long ret);
                               /* 3 arguments before 5.16   */
    void        *private;      /* free for the driver       */
    int          ki_flags;     /* IOCB_NOWAIT, ...          */
};"""
            )
            BodyText("iov_iter describes the caller's buffer or buffers. Use it instead of copy_to_user and copy_from_user:")
            CodeBlock(
                """copy_to_iter(kbuf, n, to);      /* returns bytes COPIED   */
copy_from_iter(kbuf, n, from);  /* (copy_to_user returns
                                   the bytes NOT copied!) */
iov_iter_count(to);             /* bytes left              */"""
            )
        }
    }
    item {
        SectionCard(title = "Who Calls Us, and Can They Wait?") {
            CodeBlock(
                """read(), readv()       synchronous   ki_complete == NULL
libaio io_submit()    asynchronous  ki_complete is set
io_uring              asynchronous  ki_complete is set"""
            )
            BodyText("is_sync_kiocb(iocb) tells you which it is. For a synchronous caller you must NOT return -EIOCBQUEUED. The kernel checks this with BUG_ON() and crashes. Block with a wait queue instead.")
        }
    }
    item {
        SectionCard(title = "The Rules") {
            CodeBlock(
                """Return value      Meaning                   ki_complete?
>= 0              done now, this many bytes don't call it
-EIOCBQUEUED      we own the request        call it EXACTLY once
other < 0         failed now                don't call it"""
            )
            BodyText("1. After you return -EIOCBQUEUED, or once another context may complete the request, the iocb no longer belongs to read_iter. Don't touch it.")
            BodyText("2. After calling ki_complete(), never touch the iocb again. It may already be freed.")
            BodyText("3. The iov_iter you receive is on the caller's stack. Copy it with dup_iter() if you need it later, and kfree() what it returned.")
            BodyText("4. When the completion runs in a worker, you're not in the caller's address space. Use kthread_use_mm(), or pin the pages in read_iter with iov_iter_extract_pages().")
            BodyText("5. Call ki_complete() without holding your own locks.")
            BodyText("6. IOCB_NOWAIT means \"don't block\". If you can't finish or queue without blocking, return -EAGAIN.")
            BodyText("7. Set FMODE_NOWAIT in open() only if you honour rule 6. io_uring then calls you directly, instead of polling the file first or using a helper thread.")
        }
    }
    item {
        SectionCard(title = "Cancellation") {
            BodyText("A request may never complete, for example when no data arrives. When the process exits, the kernel waits for its AIO requests, so a driver without cancellation can leave the process hanging.")
            CodeBlock(
                """#include <linux/aio.h>
typedef int (kiocb_cancel_fn)(struct kiocb *);
void kiocb_set_cancel_fn(struct kiocb *req, kiocb_cancel_fn *cancel);"""
            )
            BodyText("• It works only for libaio requests. For io_uring requests the call is ignored, so use your own timeout as well.")
            BodyText("• The cancel function is called with a spinlock held and interrupts off. Don't sleep, and don't call ki_complete() from it, because that takes the same lock. Mark the request, and let a worker complete it with -ECANCELED.")
        }
    }
}

private fun LazyListScope.kiocbExampleTab() {
    item {
        SectionCard(title = "A Message Device with Async Read") {
            BodyText("write() adds a message. read() returns the next one. If there is no message, a synchronous reader sleeps, and an asynchronous reader gets -EIOCBQUEUED and is completed later by a worker.")
            Spacer(modifier = Modifier.height(4.dp))
            BodyText("The kernel functions were checked against the Linux 7.4 source. The module was not compiled or run.")
            CodeBlock(
                """// SPDX-License-Identifier: GPL-2.0
#include <linux/module.h>
#include <linux/miscdevice.h>
#include <linux/fs.h>
#include <linux/aio.h>
#include <linux/uio.h>
#include <linux/slab.h>
#include <linux/list.h>
#include <linux/wait.h>
#include <linux/workqueue.h>
#include <linux/kthread.h>
#include <linux/sched/mm.h>

#define MAX_MSG 4096

struct msg {
    struct list_head node;
    size_t           len;
    char             data[];
};

struct pending_read {             /* one queued request */
    struct list_head  node;
    struct kiocb     *iocb;
    struct iov_iter   iter;       /* our copy of the iterator */
    const void       *to_free;    /* memory behind that copy  */
    struct mm_struct *mm;         /* the caller's memory      */
    bool              cancelled;
};

static LIST_HEAD(messages);
static LIST_HEAD(pending);
static DEFINE_SPINLOCK(lock);     /* protects both lists */
static DECLARE_WAIT_QUEUE_HEAD(read_wq);
static struct workqueue_struct *wq;
static void deliver(struct work_struct *w);
static DECLARE_WORK(deliver_work, deliver);

static struct msg *pop_msg(void)
{
    struct msg *m;

    spin_lock(&lock);
    m = list_first_entry_or_null(&messages, struct msg, node);
    if (m)
        list_del(&m->node);
    spin_unlock(&lock);
    return m;
}

static ssize_t copy_msg(struct msg *m, struct iov_iter *to)
{
    size_t n = min(m->len, iov_iter_count(to));
    size_t done = copy_to_iter(m->data, n, to);

    return done == n ? n : -EFAULT;
}

/* ---- called with the AIO lock held: only mark and kick ---- */
static int msg_cancel(struct kiocb *iocb)
{
    struct pending_read *r = iocb->private;

    WRITE_ONCE(r->cancelled, true);
    queue_work(wq, &deliver_work);
    return 0;
}

static ssize_t msg_read_iter(struct kiocb *iocb,
                             struct iov_iter *to)
{
    struct file *f = iocb->ki_filp;
    struct pending_read *r;
    struct msg *m = pop_msg();
    ssize_t ret;

    if (m)                        /* data is ready: finish now */
        goto have_msg;

    if (is_sync_kiocb(iocb)) {    /* read(): we must block */
        if ((f->f_flags & O_NONBLOCK) ||
            (iocb->ki_flags & IOCB_NOWAIT))
            return -EAGAIN;
        if (wait_event_interruptible(read_wq, (m = pop_msg())))
            return -ERESTARTSYS;
        goto have_msg;
    }

    /* ---- asynchronous: queue the request ---- */
    r = kzalloc(sizeof(*r), GFP_KERNEL);
    if (!r)
        return -ENOMEM;
    r->to_free = dup_iter(&r->iter, to, GFP_KERNEL);
    if (!r->to_free && !iter_is_ubuf(&r->iter)) {
        kfree(r);
        return -ENOMEM;
    }
    r->iocb = iocb;
    r->mm = current->mm;
    mmgrab(r->mm);

    iocb->private = r;
    kiocb_set_cancel_fn(iocb, msg_cancel);

    spin_lock(&lock);
    list_add_tail(&r->node, &pending);
    spin_unlock(&lock);
    /* From here the worker may complete it at any moment:
       don't touch iocb or r again. */

    /* a message or a cancel may have come in the meantime */
    queue_work(wq, &deliver_work);
    return -EIOCBQUEUED;

have_msg:
    ret = copy_msg(m, to);
    kfree(m);
    return ret;
}

/* ---- complete one request ---- */
static void finish(struct pending_read *r, struct msg *m)
{
    ssize_t ret = -ECANCELED;

    if (m) {
        ret = -EFAULT;
        if (mmget_not_zero(r->mm)) {
            kthread_use_mm(r->mm);
            ret = copy_msg(m, &r->iter);
            kthread_unuse_mm(r->mm);
            mmput(r->mm);
        }
        kfree(m);
    }
    mmdrop(r->mm);

    r->iocb->ki_complete(r->iocb, ret);   /* <-- done */
    /* r->iocb is gone now. r is still ours: a running
       msg_cancel() could use it until this point. */
    kfree(r->to_free);
    kfree(r);
}

static void deliver(struct work_struct *w)
{
    struct pending_read *r, *found;
    struct msg *m;

    for (;;) {
        found = NULL;
        m = NULL;

        spin_lock(&lock);
        list_for_each_entry(r, &pending, node) {
            if (READ_ONCE(r->cancelled)) {
                found = r;
                break;
            }
        }
        if (!found && !list_empty(&pending) &&
            !list_empty(&messages)) {
            found = list_first_entry(&pending,
                                struct pending_read, node);
            m = list_first_entry(&messages, struct msg, node);
            list_del(&m->node);
        }
        if (found)
            list_del(&found->node);
        spin_unlock(&lock);

        if (!found)
            break;
        finish(found, m);         /* no lock held */
    }
}

static ssize_t msg_write_iter(struct kiocb *iocb,
                              struct iov_iter *from)
{
    size_t len = iov_iter_count(from);
    struct msg *m;

    if (len == 0 || len > MAX_MSG)
        return -EINVAL;
    m = kmalloc(struct_size(m, data, len), GFP_KERNEL);
    if (!m)
        return -ENOMEM;
    m->len = len;
    if (copy_from_iter(m->data, len, from) != len) {
        kfree(m);
        return -EFAULT;
    }

    spin_lock(&lock);
    list_add_tail(&m->node, &messages);
    spin_unlock(&lock);

    queue_work(wq, &deliver_work);      /* async readers */
    wake_up_interruptible(&read_wq);    /* sync readers  */
    return len;                         /* completed now */
}

static const struct file_operations msg_fops = {
    .owner      = THIS_MODULE,
    .read_iter  = msg_read_iter,
    .write_iter = msg_write_iter,
};
static struct miscdevice msg_dev = {
    .minor = MISC_DYNAMIC_MINOR,
    .name  = "asyncmsg",
    .fops  = &msg_fops,
};

static int __init msg_init(void)
{
    int ret;

    wq = alloc_workqueue("asyncmsg", WQ_UNBOUND, 0);
    if (!wq)
        return -ENOMEM;
    ret = misc_register(&msg_dev);
    if (ret)
        destroy_workqueue(wq);
    return ret;
}

static void __exit msg_exit(void)
{
    struct msg *m, *tmp;

    misc_deregister(&msg_dev);
    destroy_workqueue(wq);        /* waits for deliver() */
    list_for_each_entry_safe(m, tmp, &messages, node)
        kfree(m);
}

module_init(msg_init);
module_exit(msg_exit);
MODULE_LICENSE("GPL");
MODULE_DESCRIPTION("Asynchronous read_iter example");"""
            )
        }
    }
    item {
        SectionCard(title = "Points to Notice") {
            BodyText("• Every queued request holds a reference to the open file, so the module can't be unloaded while a request is pending. destroy_workqueue() covers the short time after the last ki_complete().")
            BodyText("• write_iter completes immediately. It may also be asynchronous, in the same way: extract or copy the data, return -EIOCBQUEUED, and call ki_complete(iocb, bytes) at the end.")
            BodyText("• An interrupt handler may call ki_complete() too, if the data is already in the caller's pages, for example after DMA into pinned pages. Copying to user memory requires a worker.")
            BodyText("• To let programs wait for many files with poll or epoll, implement .poll as well.")
        }
    }
    item {
        SectionCard(title = "Using It from User Space") {
            BodyText("With libaio (link with -laio):")
            CodeBlock(
                """#include <libaio.h>

io_context_t ctx = 0;
struct iocb cb, *list[1] = { &cb };
struct io_event ev;
char buf[4096];
int fd = open("/dev/asyncmsg", O_RDWR);

io_setup(8, &ctx);
io_prep_pread(&cb, fd, buf, sizeof(buf), 0);
io_submit(ctx, 1, list);          /* returns immediately */

write(fd, "hello", 5);            /* the message arrives */

io_getevents(ctx, 1, 1, &ev, NULL);   /* wait for completion */
printf("got %ld bytes\n", (long)ev.res);
io_destroy(ctx);"""
            )
            BodyText("With io_uring (link with -luring):")
            CodeBlock(
                """#include <liburing.h>

struct io_uring ring;
struct io_uring_cqe *cqe;

io_uring_queue_init(8, &ring, 0);
struct io_uring_sqe *sqe = io_uring_get_sqe(&ring);
io_uring_prep_read(sqe, fd, buf, sizeof(buf), 0);
io_uring_submit(&ring);

io_uring_wait_cqe(&ring, &cqe);
printf("got %d bytes\n", cqe->res);
io_uring_cqe_seen(&ring, cqe);"""
            )
        }
    }
}
