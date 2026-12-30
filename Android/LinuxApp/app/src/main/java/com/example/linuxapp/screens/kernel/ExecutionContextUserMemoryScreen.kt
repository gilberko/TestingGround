package com.example.linuxapp.screens.kernel

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

private val USER_MEMORY_TABS = listOf(
    SectionTab("The Problem") { userMemoryProblemTab() },
    SectionTab("Solutions") { userMemorySolutionsTab() },
    SectionTab("Pinning User Pages") { pinningUserPagesCards() },
    SectionTab("MDL Comparison") { mdlComparisonCards() },
    SectionTab("Full Example") { userMemoryExampleTab() }
)

@Composable
fun ExecutionContextUserMemoryScreen(onBack: () -> Unit) {
    TabbedSectionScreen(
        title = "Execution Context - User Memory",
        onBack = onBack,
        tabs = USER_MEMORY_TABS
    )
}

private fun LazyListScope.userMemoryProblemTab() {
    item {
        SectionCard(title = "When Are We in User Context?") {
            BodyText("Our module runs in the context of a user process when that process called us through a system call: open, read, write, ioctl, mmap, poll, and release in most cases.")
            Spacer(modifier = Modifier.height(8.dp))
            BodyText("There, current->mm is the caller's address space and the CPU uses its page tables. A user pointer means what the caller intended, so copy_to_user() and copy_from_user() work.")
        }
    }
    item {
        SectionCard(title = "When Are We Not?") {
            CodeBlock(
                """Context                current             user pointer
system call            the caller          valid
kthread                our kthread         mm is NULL
workqueue              a kworker thread    mm is NULL
threaded IRQ           irq/NN thread       mm is NULL
hard IRQ, softirq,     whoever happened    WRONG process
timer, tasklet         to be running"""
            )
            BodyText("The same number, say 0x7f123000, points to different memory in every process.")
        }
    }
    item {
        SectionCard(title = "The Bug") {
            CodeBlock(
                """static long my_ioctl(struct file *f, unsigned int cmd,
                     unsigned long arg)
{
    job->user_buf = (void __user *)arg;   /* just a number */
    schedule_work(&job->work);
    return 0;
}

static void my_worker(struct work_struct *w)
{
    /* WRONG: a kworker has no user address space */
    copy_to_user(job->user_buf, data, len);
}"""
            )
            BodyText("In a kernel thread the copy fails, or, because a kernel thread borrows the previous task's page tables, it could reach an unrelated process. In a softirq or IRQ handler it is worse: it may silently write into whichever process was running, and it may not fault there at all.")
        }
    }
}

private fun LazyListScope.userMemorySolutionsTab() {
    item {
        SectionCard(title = "Overview") {
            CodeBlock(
                """Solution               Good for                Cost
1. Copy in the         small and medium data   one extra copy
   system call         (start here!)
2. Pin the pages       large buffers, DMA      complexity,
                                               locked memory
3. kthread_use_mm      worker must use normal  kthreads only,
                       user copy functions     may page fault
4. Shared mmap buffer  continuous streaming    you design the
                                               protocol"""
            )
        }
    }
    item {
        SectionCard(title = "1. Copy in the System Call") {
            BodyText("Do the user copy where it is legal, and let the worker see only kernel memory. This is the simplest and safest solution, and usually fast enough.")
            CodeBlock(
                """static ssize_t my_write(struct file *f, const char __user *buf,
                        size_t len, loff_t *off)
{
    struct job *job;

    if (len == 0 || len > MAX_LEN)
        return -EINVAL;
    job = kmalloc(sizeof(*job), GFP_KERNEL);
    if (!job)
        return -ENOMEM;

    job->data = memdup_user(buf, len);   /* allocate + copy */
    if (IS_ERR(job->data)) {
        long err = PTR_ERR(job->data);

        kfree(job);
        return err;
    }
    job->len = len;
    INIT_WORK(&job->work, my_worker);
    schedule_work(&job->work);           /* kernel memory only */
    return len;
}"""
            )
            BodyText("For the other direction the worker fills a kernel buffer and wakes the reader, and the reader's own read() calls copy_to_user().")
        }
    }
    item {
        SectionCard(title = "2. Pin the Pages") {
            BodyText("In the system call, translate the user buffer into struct page pointers and pin them. The worker accesses the pages directly. See the next tab, and the full example.")
        }
    }
    item {
        SectionCard(title = "3. Borrow the Process Address Space") {
            BodyText("A kernel thread or a workqueue worker can temporarily adopt a user process's address space. Then copy_to_user() works there.")
            CodeBlock(
                """#include <linux/kthread.h>
#include <linux/sched/mm.h>

/* in the system call */
job->mm = current->mm;
mmgrab(job->mm);                 /* the struct stays valid */

/* in the worker (a kernel thread) */
int ret = -EFAULT;

if (mmget_not_zero(job->mm)) {   /* does the address space
                                    still exist? */
    kthread_use_mm(job->mm);
    if (!copy_to_user(job->user_buf, job->data, job->len))
        ret = 0;
    kthread_unuse_mm(job->mm);
    mmput(job->mm);
}
mmdrop(job->mm);                 /* pairs with mmgrab */"""
            )
            BodyText("• mmgrab() keeps only the structure. mmget_not_zero() keeps the memory itself, and fails if the process has already exited.")
            BodyText("• Don't hold mmget() for the whole life of the job. It would keep the memory of a dead process alive.")
            BodyText("• Works only in kernel threads, never in interrupt or softirq context.")
            BodyText("• The kernel's USB FunctionFS driver uses exactly this pattern.")
        }
    }
    item {
        SectionCard(title = "4. Share a Buffer with mmap") {
            BodyText("Turn it around: the KERNEL allocates the buffer, and the process maps it with mmap(). The worker and the process then access the same memory with no copying at all.")
            CodeBlock(
                """/* module init */
shared = vmalloc_user(SHARED_SIZE);    /* zeroed, mappable */

static int my_mmap(struct file *f, struct vm_area_struct *vma)
{
    return remap_vmalloc_range(vma, shared, vma->vm_pgoff);
}"""
            )
            BodyText("Newer kernels are moving drivers from .mmap to a new callback, .mmap_prepare. Since 6.17 the kernel documentation calls .mmap deprecated, but it still exists and works in 7.4.")
            Spacer(modifier = Modifier.height(8.dp))
            BodyText("You need indexes, memory barriers (smp_store_release / smp_load_acquire) and a wakeup method such as poll. Never trust an index that user space can change. perf, packet sockets and io_uring work this way.")
        }
    }
}

private fun LazyListScope.userMemoryExampleTab() {
    item {
        SectionCard(title = "A Worker That Fills a User Buffer") {
            BodyText("FILL_START pins the buffer and returns immediately. A workqueue worker fills it, although it runs in a different context. FILL_WAIT waits until the work is done.")
            Spacer(modifier = Modifier.height(4.dp))
            BodyText("The kernel functions were checked against the Linux 7.4 source. The module itself was not compiled or run.")
            CodeBlock(
                """// SPDX-License-Identifier: GPL-2.0
#include <linux/module.h>
#include <linux/miscdevice.h>
#include <linux/fs.h>
#include <linux/mm.h>
#include <linux/highmem.h>
#include <linux/overflow.h>
#include <linux/slab.h>
#include <linux/uaccess.h>
#include <linux/workqueue.h>

struct fill_req {
    __u64 addr;
    __u32 len;
    __u32 pattern;
};
#define FILL_START _IOW('F', 1, struct fill_req)
#define FILL_WAIT  _IO('F', 2)
#define MAX_LEN    (4u << 20)

struct fill_ctx {                 /* one per open file */
    struct mutex       lock;
    struct work_struct work;
    struct page      **pages;     /* NULL = nothing pinned */
    int                nr;
    unsigned int       offset;
    size_t             len;
    u8                 pattern;
};

/* ---- runs in a kworker: no user address space ---- */
static void fill_worker(struct work_struct *w)
{
    struct fill_ctx *c = container_of(w, struct fill_ctx, work);
    size_t left = c->len;
    unsigned int off = c->offset;
    int i;

    for (i = 0; i < c->nr && left; i++) {
        size_t n = min_t(size_t, left, PAGE_SIZE - off);
        void *va = kmap_local_page(c->pages[i]);

        memset(va + off, c->pattern, n);
        flush_dcache_page(c->pages[i]);
        kunmap_local(va);

        left -= n;
        off = 0;                  /* only page 0 has an offset */
    }

    unpin_user_pages_dirty_lock(c->pages, c->nr, true);
    kvfree(c->pages);
    c->pages = NULL;
}

/* ---- runs in the caller's context: pinning is legal ---- */
static int fill_start(struct fill_ctx *c, void __user *arg)
{
    struct fill_req r;
    unsigned long addr, end;
    int nr, pinned;

    if (copy_from_user(&r, arg, sizeof(r)))
        return -EFAULT;
    addr = (unsigned long)r.addr;
    if (addr != r.addr || !r.len || r.len > MAX_LEN ||
        check_add_overflow(addr, (unsigned long)r.len - 1, &end))
        return -EINVAL;

    flush_work(&c->work);         /* one job at a time */

    nr = (end >> PAGE_SHIFT) - (addr >> PAGE_SHIFT) + 1;
    c->pages = kvmalloc_array(nr, sizeof(*c->pages), GFP_KERNEL);
    if (!c->pages)
        return -ENOMEM;

    pinned = pin_user_pages_fast(addr & PAGE_MASK, nr,
                                 FOLL_WRITE, c->pages);
    if (pinned != nr) {
        if (pinned > 0)
            unpin_user_pages(c->pages, pinned);
        kvfree(c->pages);
        c->pages = NULL;
        return pinned < 0 ? pinned : -EFAULT;
    }

    c->nr      = nr;
    c->offset  = offset_in_page(addr);
    c->len     = r.len;
    c->pattern = (u8)r.pattern;
    schedule_work(&c->work);
    return 0;                     /* the worker continues */
}

static long fill_ioctl(struct file *f, unsigned int cmd,
                       unsigned long arg)
{
    struct fill_ctx *c = f->private_data;
    long ret = 0;

    if (mutex_lock_interruptible(&c->lock))
        return -ERESTARTSYS;
    switch (cmd) {
    case FILL_START:
        ret = fill_start(c, (void __user *)arg);
        break;
    case FILL_WAIT:
        flush_work(&c->work);     /* sleeps until it's done */
        break;
    default:
        ret = -ENOTTY;
    }
    mutex_unlock(&c->lock);
    return ret;
}

static int fill_open(struct inode *ino, struct file *f)
{
    struct fill_ctx *c = kzalloc(sizeof(*c), GFP_KERNEL);

    if (!c)
        return -ENOMEM;
    mutex_init(&c->lock);
    INIT_WORK(&c->work, fill_worker);
    f->private_data = c;
    return 0;
}

static int fill_release(struct inode *ino, struct file *f)
{
    struct fill_ctx *c = f->private_data;

    flush_work(&c->work);         /* the worker unpins */
    kfree(c);
    return 0;
}

static const struct file_operations fill_fops = {
    .owner          = THIS_MODULE,
    .open           = fill_open,
    .release        = fill_release,
    .unlocked_ioctl = fill_ioctl,
};

static struct miscdevice fill_dev = {
    .minor = MISC_DYNAMIC_MINOR,
    .name  = "fillbuf",
    .fops  = &fill_fops,
};
module_misc_device(fill_dev);
MODULE_LICENSE("GPL");
MODULE_DESCRIPTION("Fill a pinned user buffer from a worker");"""
            )
        }
    }
    item {
        SectionCard(title = "The User Program") {
            CodeBlock(
                """char *buf = malloc(100000);
struct fill_req r = {
    .addr = (uintptr_t)buf, .len = 100000, .pattern = 'A',
};
int fd = open("/dev/fillbuf", O_RDWR);

ioctl(fd, FILL_START, &r);   /* returns immediately */
do_something_else();         /* don't touch or free buf yet */
ioctl(fd, FILL_WAIT);        /* now buf is full of 'A' */"""
            )
        }
    }
    item {
        SectionCard(title = "Why It Works") {
            BodyText("• Everything that needs the caller (copy_from_user, pinning) happens in the ioctl.")
            BodyText("• The worker uses only struct page pointers, which are valid in every context.")
            BodyText("• If the process is killed, release() waits for the worker, so nothing stays pinned.")
            BodyText("• If the process frees the buffer too early, the pages stay allocated until the unpin. The program loses its data, but the kernel is safe.")
        }
    }
}
