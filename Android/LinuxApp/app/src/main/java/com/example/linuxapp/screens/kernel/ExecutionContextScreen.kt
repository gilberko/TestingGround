package com.example.linuxapp.screens.kernel

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

private val EXECUTION_CONTEXT_TABS = listOf(
    SectionTab("Process Context") { processContextTab() },
    SectionTab("Preemption Disabled") { preemptionDisabledTab() },
    SectionTab("Interrupts") { interruptsTab() },
    SectionTab("Other Contexts") { otherContextsTab() },
    SectionTab("What Is Allowed") { whatIsAllowedTab() },
    SectionTab("Spinlocks and Deadlock") { spinlockDeadlockTab() }
)

@Composable
fun ExecutionContextScreen(onBack: () -> Unit) {
    TabbedSectionScreen(title = "Execution Context Types", onBack = onBack, tabs = EXECUTION_CONTEXT_TABS)
}

private fun LazyListScope.processContextTab() {
    item {
        SectionCard(title = "From a User Thread to Our Driver") {
            BodyText("When a user thread calls read(), write() or ioctl() on our device, no other thread takes over. The SAME thread switches to kernel mode and runs our driver's code.")
            CodeBlock(
                """user mode     thread 1234:  read(fd, buf, 100)
------------------- system call --------------------
kernel mode   thread 1234:  vfs_read()
                              -> our my_read(file, buf, ...)

in my_read():
  current        = the calling thread (pid 1234)
  current->mm    = its address space
  buf            = valid here, through copy_to_user()"""
            )
            BodyText("This is process context with a user address space, often called user context. We are still in kernel mode, but on behalf of that user thread.")
        }
    }
    item {
        SectionCard(title = "We Can Be Preempted, and That's OK") {
            BodyText("The scheduler may take the CPU from us at almost any point, run another thread, and return to us later, maybe on another CPU. We can't assume that we keep running.")
            Spacer(modifier = Modifier.height(8.dp))
            BodyText("Because we are an ordinary thread that the scheduler can stop and resume, we may also stop voluntarily, which means SLEEP:")
            CodeBlock(
                """static ssize_t my_read(struct file *f, char __user *buf,
                       size_t len, loff_t *off)
{
    char *k;
    ssize_t ret;

    len = min_t(size_t, len, 4096);
    k = kmalloc(len, GFP_KERNEL);          /* may sleep: OK */
    if (!k)
        return -ENOMEM;

    if (mutex_lock_interruptible(&my_mutex)) {  /* OK */
        kfree(k);
        return -ERESTARTSYS;
    }
    ret = fill_buffer(k, len);
    mutex_unlock(&my_mutex);

    if (ret > 0 && copy_to_user(buf, k, ret))   /* may page
                                                   fault: OK */
        ret = -EFAULT;
    kfree(k);
    return ret;
}"""
            )
            BodyText("The consequence: shared data needs a lock, because another thread can enter my_read() while we are switched out.")
        }
    }
    item {
        SectionCard(title = "Kernel Threads and Workqueues") {
            BodyText("These are process context too. They can sleep, take a mutex and allocate with GFP_KERNEL. The difference: they don't belong to a user process, so current->mm is NULL and user pointers mean nothing there.")
            Spacer(modifier = Modifier.height(8.dp))
            BodyText("The solutions are on their own screen: Execution Context - Working With User Memory.")
        }
    }
}

private fun LazyListScope.preemptionDisabledTab() {
    item {
        SectionCard(title = "How to Disable Preemption") {
            CodeBlock(
                """preempt_disable();
/* - the scheduler will not switch to another thread here
   - we stay on this CPU                                  */
this_cpu_ptr(&my_stats)->a++;
this_cpu_ptr(&my_stats)->b++;
preempt_enable();     /* switches now, if someone is waiting */

/* does it for you: */
cpu = get_cpu();              ...  put_cpu();
p = get_cpu_ptr(&my_stats);   ...  put_cpu_ptr(&my_stats);
spin_lock(&lock);             ...  spin_unlock(&lock);  /* not RT */"""
            )
            BodyText("It is a per-CPU counter (preempt_count), so calls can be nested. It affects only THIS CPU. Threads on other CPUs keep running and can touch the same data, so it does not replace a lock.")
        }
    }
    item {
        SectionCard(title = "Can We Sleep Then?") {
            BodyText("No. Sleeping means asking the scheduler to run another thread, and we have just forbidden that. The kernel reports:")
            CodeBlock(
                """BUG: scheduling while atomic: myapp/1234/0x00000002
BUG: sleeping function called from invalid context at ..."""
            )
            BodyText("The second message appears with CONFIG_DEBUG_ATOMIC_SLEEP, even when the function would not really have slept that time. Turn it on during development.")
            Spacer(modifier = Modifier.height(8.dp))
            BodyText("Forbidden: mutex_lock(), msleep(), wait_event(), kmalloc(GFP_KERNEL), copy_to_user(), synchronize_rcu(). This state is called ATOMIC CONTEXT.")
        }
    }
    item {
        SectionCard(title = "Can Something Still Stop Us?") {
            BodyText("Yes: interrupts. preempt_disable() stops the SCHEDULER, not the hardware. If an unmasked interrupt arrives on our CPU, its handler runs immediately on top of our code, and then we continue.")
            CodeBlock(
                """our thread   ---- preempt_disable ----|        |---- ...
                                      |        |
IRQ handler                           |==run==|

no other THREAD runs, but the handler did"""
            )
            BodyText("Softirqs too: they normally run right after the interrupt handler, still on top of our code.")
        }
    }
}

private fun LazyListScope.interruptsTab() {
    item {
        SectionCard(title = "What the CPU Does by Itself") {
            BodyText("When the CPU accepts an interrupt, it masks ALL maskable interrupts on that CPU (on x86 the gate clears the IF flag), not only the one it is handling. Linux keeps them masked while the handler runs, so a hard IRQ handler is not interrupted by another device interrupt on the same CPU.")
            Spacer(modifier = Modifier.height(8.dp))
            BodyText("In addition, Linux never runs the handler of the same interrupt line on two CPUs at once. Handlers of OTHER lines do run on other CPUs at the same time.")
        }
    }
    item {
        SectionCard(title = "How We Can Prevent Interrupts") {
            CodeBlock(
                """/* all maskable interrupts, THIS CPU only */
unsigned long flags;
local_irq_save(flags);        /* remember the state, disable */
...
local_irq_restore(flags);     /* back to the previous state */

local_irq_disable();          /* only if you KNOW they were on */
local_irq_enable();

/* one interrupt line, on ALL CPUs */
disable_irq(irq);             /* also waits for a running
                                 handler: process context */
disable_irq_nosync(irq);      /* doesn't wait: usable from
                                 the handler itself */
enable_irq(irq);

/* only softirqs and tasklets, THIS CPU */
local_bh_disable();
local_bh_enable();"""
            )
            BodyText("Never call disable_irq() from the handler of that same interrupt. It would wait for itself forever.")
        }
    }
    item {
        SectionCard(title = "What It Means and What It Doesn't") {
            BodyText("• With interrupts off on this CPU, we aren't preempted either: there is no timer tick and no wakeup interrupt.")
            BodyText("• We still must not sleep.")
            BodyText("• Other CPUs still receive interrupts and still run. To protect shared data you need a spinlock as well, which is exactly what spin_lock_irqsave() combines.")
            BodyText("• NMIs (non-maskable interrupts) still arrive. They are used by the watchdog and by perf.")
            BodyText("• Keep it to microseconds. Longer means lost time ticks, dropped packets and bad latency.")
            BodyText("• A long interrupts-off section can also block other CPUs that wait for an answer from ours, for example during a TLB flush.")
        }
    }
    item {
        SectionCard(title = "Inside a Hard IRQ Handler") {
            BodyText("The handler borrows whatever thread was running. current points to an unrelated thread, so current->mm and user pointers must not be used, and sleeping would put that innocent thread to sleep.")
            CodeBlock(
                """static irqreturn_t my_irq(int irq, void *dev_id)
{
    struct my_dev *d = dev_id;
    u32 status = readl(d->regs + STATUS);

    if (!(status & MY_IRQ_BIT))
        return IRQ_NONE;               /* not our device */
    writel(status, d->regs + STATUS);  /* acknowledge */

    spin_lock(&d->lock);               /* interrupts are
                                          already off here */
    d->events++;
    spin_unlock(&d->lock);

    queue_work(d->wq, &d->work);       /* the slow part may
                                          sleep there */
    return IRQ_HANDLED;
}"""
            )
        }
    }
}

private fun LazyListScope.otherContextsTab() {
    item {
        SectionCard(title = "Softirq, Tasklet and Timer") {
            BodyText("Softirqs run right after a hard interrupt, or in the ksoftirqd thread under load. Tasklets and timer_list callbacks run in softirq context, and call_rcu() callbacks usually do.")
            BodyText("• Hard interrupts are ENABLED, so an IRQ handler can interrupt a softirq.")
            BodyText("• A softirq doesn't interrupt another softirq on the same CPU. The same softirq can run on several CPUs at once; a given tasklet can't.")
            BodyText("• Sleeping is forbidden.")
            BodyText("• Tasklets still exist in 7.4, but the kernel marks the API as deprecated. For new code use a threaded IRQ or a workqueue (since 6.9 also WQ_BH workqueues, which run in softirq context).")
        }
    }
    item {
        SectionCard(title = "Threaded IRQ Handler") {
            CodeBlock(
                """request_threaded_irq(irq,
        my_quick_check,      /* hard IRQ: return IRQ_WAKE_THREAD */
        my_thread_fn,        /* kernel thread: may sleep */
        IRQF_ONESHOT, "mydev", dev);"""
            )
            BodyText("my_thread_fn runs in process context, so it may take a mutex or talk over I2C, which sleeps. IRQF_ONESHOT keeps the line masked until the thread finishes.")
        }
    }
    item {
        SectionCard(title = "RCU Reader") {
            BodyText("Between rcu_read_lock() and rcu_read_unlock() you must not block. On a preemptible kernel you can be preempted there, but you may not sleep voluntarily: no mutex, no GFP_KERNEL. If the reader must sleep, use SRCU, or take a reference and leave the read section.")
        }
    }
    item {
        SectionCard(title = "NMI") {
            BodyText("The strictest context. It can interrupt anything, including code that holds a raw spinlock with interrupts off. Ordinary locks are therefore forbidden, because the interrupted code may hold them. Only lock-free techniques, trylock on raw spinlocks and irq_work_queue() are safe.")
        }
    }
    item {
        SectionCard(title = "Which Context Am I In?") {
            CodeBlock(
                """in_task()             process context
in_hardirq()          hard interrupt handler
in_serving_softirq()  softirq, tasklet, timer
in_nmi()              NMI
irqs_disabled()       interrupts masked on this CPU
might_sleep()         warns if sleeping is not allowed here
lockdep_assert_held(&lock)   warns if the lock is not held"""
            )
            BodyText("Use these for assertions and debugging, not to choose GFP flags or behaviour. in_atomic() can't detect a held spinlock on kernels without preempt counting. Better: document the context, or let the caller pass gfp_t flags.")
        }
    }
}

private fun LazyListScope.whatIsAllowedTab() {
    item {
        SectionCard(title = "The Big Table") {
            CodeBlock(
                """                 Process  Preempt  Soft-   Hard    NMI
                 context  off      irq     IRQ
Sleep            yes      no       no      no      no
mutex_lock       yes      no       no      no      no
copy_to_user     yes *    no       no      no      no
kmalloc flag     GFP_     GFP_     GFP_    GFP_    none
                 KERNEL   ATOMIC   ATOMIC  ATOMIC  **
vmalloc          yes      no       no      no      no
spin_lock        yes      yes      yes     yes     no
rcu_read_lock    yes      yes      yes     yes     yes
synchronize_rcu  yes      no       no      no      no
call_rcu         yes      yes      yes     yes     no
queue_work       yes      yes      yes     yes     no
wake_up          yes      yes      yes     yes     no
complete()       yes      yes      yes     yes     no

"Preempt off" also covers: a spinlock is held, or
interrupts are disabled by us.
*  only with a user address space, not in a kthread
** prepare the memory in advance"""
            )
            BodyText("This is the table for a normal kernel. On PREEMPT_RT, spin_lock() and kmalloc(GFP_ATOMIC) are not allowed when preemption or interrupts are REALLY off (preempt_disable, local_irq_disable, raw_spin_lock).")
        }
    }
    item {
        SectionCard(title = "Allocating Memory") {
            BodyText("• GFP_KERNEL may sleep, for example to write dirty pages to disk and free memory. Process context only.")
            BodyText("• GFP_ATOMIC never sleeps and may use emergency reserves. It fails more easily, so always check for NULL.")
            BodyText("• GFP_NOWAIT never sleeps and doesn't use the reserves. Good when failure is harmless.")
            Spacer(modifier = Modifier.height(8.dp))
            BodyText("Best pattern: allocate BEFORE taking the lock.")
            CodeBlock(
                """n = kmalloc(sizeof(*n), GFP_KERNEL);   /* may sleep: fine */
if (!n)
    return -ENOMEM;

spin_lock(&lock);
list_add(&n->node, &my_list);          /* short, no sleeping */
spin_unlock(&lock);"""
            )
        }
    }
    item {
        SectionCard(title = "Mutex, Spinlock or RCU?") {
            BodyText("• Mutex: only where sleeping is allowed. Best for long sections, and it may be held while sleeping.")
            BodyText("• Spinlock: any context except NMI. Short sections, and never sleep while holding it. The right VARIANT depends on who else takes the lock (next tab).")
            BodyText("• RCU reader: any context, very cheap, no deadlock with writers. The writer side needs its own lock. In atomic context free old data with call_rcu() or kfree_rcu(), not with synchronize_rcu(), which sleeps.")
        }
    }
}

private fun LazyListScope.spinlockDeadlockTab() {
    item {
        SectionCard(title = "A Thread Holds the Lock and an Interrupt Wants It") {
            BodyText("You are right: it hangs. If a thread holds a spinlock taken with plain spin_lock(), and an interrupt handler on the SAME CPU tries to take the same lock, that CPU is stuck forever.")
            CodeBlock(
                """CPU 0
thread:       spin_lock(&lock);      /* got it */
              data++;
   --- interrupt arrives on CPU 0 ---
handler:      spin_lock(&lock);      /* taken: spin... */
                                     /* spin... forever */

The handler waits for the thread to release the lock.
The thread can't run until the handler returns."""
            )
            BodyText("If the interrupt arrives on ANOTHER CPU there is no deadlock: the handler spins briefly there, while the thread finishes on CPU 0. That makes the bug rare and hard to reproduce.")
        }
    }
    item {
        SectionCard(title = "Does spin_lock_bh() Solve It?") {
            BodyText("Not for a hard interrupt handler. BH means \"bottom half\". spin_lock_bh() disables softirqs on this CPU, but hard interrupts still arrive.")
            BodyText("• Lock shared with a SOFTIRQ, tasklet or timer: spin_lock_bh() is the right choice.")
            BodyText("• Lock shared with a HARD IRQ handler: use spin_lock_irqsave() in the thread.")
            CodeBlock(
                """/* thread: correct when the handler takes the same lock */
unsigned long flags;

spin_lock_irqsave(&lock, flags);   /* interrupts off on this CPU */
data++;
spin_unlock_irqrestore(&lock, flags);

/* hard IRQ handler */
spin_lock(&lock);                  /* already off: plain is OK */
data++;
spin_unlock(&lock);"""
            )
        }
    }
    item {
        SectionCard(title = "Which Variant?") {
            CodeBlock(
                """Variant               Also disables    Use when the lock is
                                       shared with
spin_lock             preemption       threads only
spin_lock_bh          + softirqs       softirq, tasklet, timer
spin_lock_irq         + hard IRQs      hard IRQ, and IRQs are
                                       surely enabled now
spin_lock_irqsave     + hard IRQs,     hard IRQ, any caller
                      saves state
raw_spin_lock*        same             core code only (RT)"""
            )
            BodyText("The rule: choose by the STRICTEST context that takes this lock, and use that protection in all the weaker contexts.")
            CodeBlock(
                """Lock used in          thread        softirq       hard IRQ
thread only           spin_lock     -             -
thread + softirq      _bh           spin_lock     -
thread + hard IRQ     _irqsave      -             spin_lock
all three             _irqsave      _irqsave      spin_lock"""
            )
            BodyText("Danger: spin_unlock_irq() always ENABLES interrupts. If the caller had disabled them, you just broke its protection. When in doubt use _irqsave.")
        }
    }
    item {
        SectionCard(title = "Other Ways to Get Stuck") {
            BodyText("• Taking the same spinlock twice in one thread. Linux spinlocks are not recursive.")
            BodyText("• Two locks in a different order in two places (A then B, and B then A).")
            BodyText("• Sleeping while holding a spinlock.")
            Spacer(modifier = Modifier.height(8.dp))
            BodyText("CONFIG_PROVE_LOCKING (lockdep) detects these, and the interrupt case above, even if the deadlock never really happens in the test. It learns in which contexts each lock is taken and reports \"inconsistent lock state\".")
        }
    }
    item {
        SectionCard(title = "What About PREEMPT_RT?") {
            BodyText("On RT the handler is normally a thread, and spinlock_t is a sleeping lock. The handler thread sleeps, our thread continues and releases the lock, so this deadlock disappears. Your code stays the same: spin_lock_irqsave() is still the correct call, although on RT it doesn't really disable interrupts.")
        }
    }
}
