package com.example.linuxapp.screens.kernel

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ModulePerCpuScreen(onBack: () -> Unit, onAffinity: () -> Unit, onTimers: () -> Unit) {
    val tabs = remember(onAffinity, onTimers) {
        listOf(
            SectionTab("What & Why") { whatTab() },
            SectionTab("API") { apiTab() },
            SectionTab("Another CPU's Copy") { otherCpuTab() },
            SectionTab("Migration") { migrationTab() },
            SectionTab("Choosing CPUs") { choosingTab(onAffinity, onTimers) },
            SectionTab("Excluding & Verifying") { verifyingTab() }
        )
    }
    TabbedSectionScreen(title = "Per CPU", onBack = onBack, tabs = tabs)
}

@Composable
private fun Gap() = Spacer(Modifier.height(8.dp))

private fun LazyListScope.whatTab() {
    item {
        SectionCard(title = "What Is a Per-CPU Variable?") {
            BodyText("One name, but a separate copy for each CPU. Each CPU normally uses only its own copy.")
            CodeBlock(
                """normal variable           per-CPU variable

CPU0  CPU1  CPU2          CPU0   CPU1   CPU2
   \   |   /                |      |      |
   [counter]              [ 17 ] [  5 ] [ 42 ]

                          total = 17 + 5 + 42"""
            )
        }
    }
    item {
        SectionCard(title = "Why?") {
            BodyText(
                "• No lock: nobody else changes your copy.\n\n" +
                "• Speed: when many CPUs write to the same variable, its cache line travels between them, and each write waits for it. With separate copies, each stays in the cache of its own CPU."
            )
            Gap()
            BodyText("Typical uses: statistics, small caches of free objects (the SLUB allocator has them), and work queues for each CPU.")
            Gap()
            BodyText("The price: more memory, and reading the total means visiting every copy. It is good for data that is written often and read as a whole rarely.")
        }
    }
    item {
        SectionCard(title = "How Does It Work?") {
            BodyText("At boot the kernel makes one memory area for each possible CPU. All areas have the same layout. The \"address\" of a per-CPU variable isn't a real address, only a position that is the same in each area.")
            CodeBlock(
                """real address = per-CPU address + offset of the CPU

area of CPU0      area of CPU1      area of CPU2
+-----------+     +-----------+     +-----------+
|  counter  |     |  counter  |     |  counter  |
|  ...      |     |  ...      |     |  ...      |
+-----------+     +-----------+     +-----------+"""
            )
            BodyText("Each CPU keeps its own offset in a register. On x86-64 this is the GS segment, so this_cpu_inc(counter) can be a single instruction. An interrupt can't come in the middle of it, and the task can't be moved in the middle of it. Many other processors, such as ARM64, need several instructions, and the kernel makes sure that the result is still safe.")
            Gap()
            BodyText("alloc_percpu() does the same at run time: it reserves one position in the areas of all possible CPUs.")
        }
    }
}

private fun LazyListScope.apiTab() {
    item {
        SectionCard(title = "Creating") {
            CodeBlock(
                """#include <linux/percpu.h>

/* Static: exists as long as the module */
static DEFINE_PER_CPU(u64, hits);
static DEFINE_PER_CPU(struct my_stats, stats);

/* Dynamic: allocated at run time */
struct my_stats __percpu *p;

p = alloc_percpu(struct my_stats);    /* filled with 0 */
if (!p)
    return -ENOMEM;
...
free_percpu(p);"""
            )
            BodyText("alloc_percpu() may sleep, so call it in process context. alloc_percpu_gfp(type, GFP_ATOMIC) works elsewhere, but fails more easily.")
            Gap()
            BodyText("One element can't be larger than PCPU_MIN_UNIT_SIZE (32 KB). For large buffers, make a per-CPU pointer and allocate each buffer with kmalloc_node().")
        }
    }
    item {
        SectionCard(title = "Using Your Own Copy: Simple Numbers") {
            CodeBlock(
                """this_cpu_inc(hits);               /* static */
this_cpu_add(p->bytes, len);      /* dynamic */
v = this_cpu_read(hits);
this_cpu_write(hits, 0);
old = this_cpu_xchg(hits, 0);"""
            )
            BodyText("Each of these is one safe step. You don't have to disable preemption or interrupts.")
            Gap()
            BodyText("But two of them together aren't one step:")
            CodeBlock(
                """/* WRONG: may move to another CPU in between */
v = this_cpu_read(hits);
this_cpu_write(hits, v + 1);

/* right */
this_cpu_inc(hits);"""
            )
            BodyText("The versions with two underscores, such as __this_cpu_inc(), are a bit faster on some processors. Use them only when preemption is already disabled, and no interrupt handler uses the same variable.")
        }
    }
    item {
        SectionCard(title = "Using Your Own Copy: a Struct") {
            BodyText("To work with several fields, you need a pointer, and you must stay on this CPU while you use it:")
            CodeBlock(
                """struct my_stats *s;

s = get_cpu_ptr(p);       /* disables preemption */
s->packets++;
s->bytes += len;
s->last = jiffies;
put_cpu_ptr(p);           /* enables it again */

/* for a static variable */
s = &get_cpu_var(stats);
...
put_cpu_var(stats);

/* preemption is already off, e.g. in a softirq */
s = this_cpu_ptr(p);"""
            )
            BodyText("Between get and put you must not sleep. If an interrupt handler or a softirq uses the same struct, disabling preemption isn't enough. See the tab Migration.")
        }
    }
    item {
        SectionCard(title = "All Copies") {
            CodeBlock(
                """u64 sum = 0;
int cpu;

for_each_possible_cpu(cpu)
    sum += READ_ONCE(per_cpu_ptr(p, cpu)->bytes);

per_cpu(hits, cpu)        /* a static variable of a CPU */
per_cpu_ptr(p, cpu)       /* a dynamic one */"""
            )
            BodyText("Use for_each_possible_cpu(), not for_each_online_cpu(). A CPU that was turned off still has its numbers, and they would be missing in the total.")
        }
    }
    item {
        SectionCard(title = "Full Example: percpu_demo.c") {
            BodyText("Counts something on each CPU and prints the numbers when it is unloaded.")
            CodeBlock(
                """// SPDX-License-Identifier: GPL-2.0
#include <linux/module.h>
#include <linux/percpu.h>
#include <linux/smp.h>

struct demo_stats {
    u64 calls;
    u64 bytes;
};

static struct demo_stats __percpu *stats;

static void demo_count(void *info)
{
    this_cpu_inc(stats->calls);
    this_cpu_add(stats->bytes, 100);
}

static int __init demo_init(void)
{
    stats = alloc_percpu(struct demo_stats);
    if (!stats)
        return -ENOMEM;

    /* Runs demo_count on every online CPU, and waits */
    on_each_cpu(demo_count, NULL, 1);
    return 0;
}

static void __exit demo_exit(void)
{
    u64 calls = 0, bytes = 0;
    int cpu;

    for_each_possible_cpu(cpu) {
        struct demo_stats *s = per_cpu_ptr(stats, cpu);

        pr_info("CPU %d: calls=%llu\n", cpu, s->calls);
        calls += s->calls;
        bytes += s->bytes;
    }
    pr_info("total: calls=%llu bytes=%llu\n",
            calls, bytes);
    free_percpu(stats);
}

module_init(demo_init);
module_exit(demo_exit);
MODULE_LICENSE("GPL");
MODULE_DESCRIPTION("Per-CPU counters");"""
            )
            BodyText("Checked against the Linux 7.4 source, but not compiled or run.")
        }
    }
    item {
        SectionCard(title = "A Ready-Made Counter") {
            BodyText("If you only need one number that many CPUs change, struct percpu_counter does the work for you:")
            CodeBlock(
                """#include <linux/percpu_counter.h>

struct percpu_counter c;

err = percpu_counter_init(&c, 0, GFP_KERNEL);
percpu_counter_add(&c, 5);
percpu_counter_inc(&c);

percpu_counter_read(&c);   /* fast, not exact */
percpu_counter_sum(&c);    /* slower, adds all CPUs */
percpu_counter_destroy(&c);"""
            )
        }
    }
}

private fun LazyListScope.otherCpuTab() {
    item {
        SectionCard(title = "What Happens if I Access the Copy of Another CPU?") {
            BodyText("It works. All copies are normal kernel memory, and every CPU can reach all of it. There is no crash, no error and no protection. That is the danger: nothing tells you if it was a mistake.")
            CodeBlock(
                """u64 v = per_cpu(hits, 3);             /* read: works */
per_cpu(hits, 3) = 0;                 /* write: works,
                                         but dangerous */"""
            )
        }
    }
    item {
        SectionCard(title = "Reading: Usually Fine") {
            BodyText("Adding up statistics is the normal case. The other CPUs keep counting while you read, so the total is a little out of date. For statistics that doesn't matter.")
            Gap()
            BodyText("Limits: several fields of a struct may not fit together, because the owner may be in the middle of changing them. And a 32-bit CPU reads a 64-bit number in two steps. For that there is u64_stats_sync.")
        }
    }
    item {
        SectionCard(title = "Writing: a Race") {
            CodeBlock(
                """CPU 3: this_cpu_inc(hits)     CPU 0: per_cpu(hits, 3) = 0

reads 41
                              writes 0
writes 42

the reset is lost"""
            )
            BodyText("this_cpu_inc() is safe only against its own CPU: interrupts and other tasks there. It isn't a real atomic operation, so it doesn't protect against a write from another CPU.")
        }
    }
    item {
        SectionCard(title = "The Right Ways to Change It") {
            BodyText("1. Ask the other CPU to do it. The function runs there in an interrupt, so it must not sleep:")
            CodeBlock(
                """static void reset_hits(void *info)
{
    this_cpu_write(hits, 0);
}

/* the last 1 = wait until it is done */
err = smp_call_function_single(3, reset_hits, NULL, 1);
/* returns an error if CPU 3 is offline */

on_each_cpu(reset_hits, NULL, 1);     /* all of them */"""
            )
            BodyText("Don't call it with interrupts disabled. Two CPUs could wait for each other forever.")
            Gap()
            BodyText("2. Run a worker there. It may sleep:")
            CodeBlock("queue_work_on(3, system_percpu_wq, &reset_work);")
            BodyText("3. Put a lock in each copy. The owner nearly always gets it without waiting, and others may take it too:")
            CodeBlock(
                """struct bucket {
    spinlock_t lock;       /* spin_lock_init() for each */
    struct list_head items;
};
struct bucket __percpu *buckets;

b = per_cpu_ptr(buckets, 3);
spin_lock(&b->lock);
/* safe, also for the copy of another CPU */
spin_unlock(&b->lock);"""
            )
            BodyText("4. For a reset of statistics, don't write at all. Remember the old total and subtract it.")
        }
    }
    item {
        SectionCard(title = "Using the Pointer Directly") {
            CodeBlock(
                """struct my_stats __percpu *p = alloc_percpu(...);

p->bytes = 0;                   /* WRONG */
this_cpu_ptr(p)->bytes = 0;     /* right */"""
            )
            BodyText("The result of alloc_percpu() isn't a usable address before the CPU's offset is added. Using it directly usually crashes, or changes memory that belongs to something else. The tool sparse finds this (make C=1), and newer compilers can report it too.")
            Gap()
            BodyText("Another mistake: taking this_cpu_ptr(p), sleeping, and using it afterwards. The task may now be on another CPU, and the pointer is still that of the old one.")
        }
    }
    item {
        SectionCard(title = "When a CPU Is Turned Off") {
            BodyText("Its copy stays in memory with the last values. If it holds real objects, not just numbers, somebody has to take care of them. Register a function for this:")
            CodeBlock(
                """#include <linux/cpuhotplug.h>

static int my_online(unsigned int cpu)  { return 0; }

static int my_offline(unsigned int cpu)
{
    /* move the items of this CPU to a living one */
    return 0;
}

static int state;

state = cpuhp_setup_state(CPUHP_AP_ONLINE_DYN,
            "mymodule:online", my_online, my_offline);
if (state < 0)
    return state;

cpuhp_remove_state(state);              /* in exit */"""
            )
        }
    }
}

private fun LazyListScope.migrationTab() {
    item {
        SectionCard(title = "How Does a Task Move to Another CPU?") {
            BodyText("The scheduler decides it. A task isn't moved while it is executing. It is moved while it is waiting to run or sleeping, and then continues on the new CPU.")
            CodeBlock(
                """When                    What happens
Wake up after sleeping  the scheduler picks a CPU for it,
                        often one that is idle
Load balancing          a CPU with little to do takes
                        waiting tasks from a busy one
Affinity changed        the task isn't allowed on this CPU
                        any more. It is moved, even if it
                        is running right now
CPU turned off          all tasks on it have to leave
exec()                  a good moment to choose a CPU"""
            )
            BodyText("For a running task that must leave, the kernel first interrupts it with a special high-priority thread. So it also stops running before it is moved.")
        }
    }
    item {
        SectionCard(title = "Is It Only After Preemption?") {
            BodyText("No. There are two ways to stop running, and both can lead to another CPU:")
            Gap()
            BodyText(
                "• Preemption: the kernel takes the CPU away, in the middle of your code. In a preemptible kernel this can be almost anywhere.\n\n" +
                "• Sleeping: your code calls something that waits, such as mutex_lock(), msleep(), kmalloc(GFP_KERNEL) or copy_from_user(). This happens in every kernel, also in one without kernel preemption."
            )
            CodeBlock(
                """cpu = smp_processor_id();     /* say, 2 */
mutex_lock(&m);               /* may sleep ...        */
/* now perhaps on CPU 5. "cpu" is still 2 */"""
            )
            BodyText("The other direction: where you can't be preempted and don't sleep, you can't be moved. This is the case in interrupt handlers, in softirqs, while holding a spinlock, and after preempt_disable(). With PREEMPT_RT, softirqs and spinlock sections can be preempted, but the task still stays on its CPU.")
        }
    }
    item {
        SectionCard(title = "Staying on One CPU") {
            CodeBlock(
                """                     Stay on  Others on   May
                     the CPU  this CPU    sleep
                              kept away
preempt_disable()    yes      tasks       no
get_cpu()            the same, and returns the number
local_bh_disable()   yes      tasks and   no
                              softirqs
local_irq_save()     yes      tasks,      no
                              softirqs,
                              interrupts
migrate_disable()    yes      nobody      yes"""
            )
            BodyText("The middle column is easy to forget. Staying on the CPU isn't enough for per-CPU data if other code on the same CPU changes it too:")
            CodeBlock(
                """Your data is also used by     Protect it with
nobody but tasks              get_cpu_ptr()
a softirq, timer, tasklet     local_bh_disable()
a hard interrupt handler      local_irq_save(flags)"""
            )
            BodyText("migrate_disable() keeps you on the CPU, but another task can run there in between and use the same data. It fits when the CPU matters and the data is protected in another way.")
        }
    }
    item {
        SectionCard(title = "local_lock: Say What You Protect") {
            BodyText("A local_lock does the same as the functions above, but it has a name, so the reader and the kernel's lock checker know which data it protects. It also works correctly on PREEMPT_RT, where it is a real lock for each CPU.")
            CodeBlock(
                """#include <linux/local_lock.h>

struct my_cache {
    local_lock_t lock;
    struct list_head free;
    int count;
};
static DEFINE_PER_CPU(struct my_cache, cache) = {
    .lock = INIT_LOCAL_LOCK(lock),
};

struct my_cache *c;
unsigned long flags;

local_lock_irqsave(&cache.lock, flags);
c = this_cpu_ptr(&cache);
c->count++;
local_unlock_irqrestore(&cache.lock, flags);"""
            )
            BodyText("It protects only against code on the same CPU. The lists in \"free\" still have to be initialized for each CPU.")
        }
    }
}

private fun LazyListScope.choosingTab(onAffinity: () -> Unit, onTimers: () -> Unit) {
    item {
        SectionCard(title = "Can I Choose the CPU?") {
            CodeBlock(
                """Code                   Can you choose? How
interrupt, top half    yes  irq_set_affinity...()
threaded IRQ handler   follows its interrupt
softirq, tasklet       indirectly: runs on the CPU
                       that started it
timer                  yes  add_timer_on(), PINNED
kthread                yes  kthread_bind(),
                            set_cpus_allowed_ptr()
workqueue              yes  queue_work_on()
read(), ioctl() ...    no, it runs where the calling
of your driver         program runs. Hand the work over"""
            )
            BodyText("Do this only with a good reason, such as per-CPU data or a CPU reserved for real-time work. Usually the scheduler decides better.")
        }
    }
    item {
        SectionCard(title = "Interrupt: the Top Half") {
            BodyText("The handler runs on the CPU to which the interrupt is sent. In the driver:")
            CodeBlock(
                """#include <linux/interrupt.h>

err = request_irq(irq, my_irq, 0, "mydev", dev);
if (err)
    return err;

/* Send it to CPU 2, and tell user space about it */
err = irq_set_affinity_and_hint(irq, cpumask_of(2));
if (err)
    dev_warn(dev->dev, "can't set affinity: %d\n", err);

/* Before free_irq() the hint must be removed: */
irq_update_affinity_hint(irq, NULL);
free_irq(irq, dev);"""
            )
            BodyText("irq_set_affinity(irq, mask) only sets it, without a hint. The mask must stay valid as long as it is the hint. cpumask_of() is always valid. The two functions with \"hint\" exist since 5.17. Before that, use irq_set_affinity_hint().")
            Gap()
            BodyText("From user space, as root:")
            CodeBlock(
                """cat /proc/interrupts              # number and counts
echo 2-3 > /proc/irq/45/smp_affinity_list
cat /proc/irq/45/effective_affinity_list"""
            )
            BodyText(
                "• The program irqbalance may change it again. The flag IRQF_NOBALANCING in request_irq() prevents this, but it also blocks user space from choosing.\n\n" +
                "• Network cards and NVMe disks often have one interrupt for each CPU, and the kernel spreads them itself (managed interrupts). Those can't be changed through /proc.\n\n" +
                "• If the mask allows several CPUs, on many systems the interrupt still goes to only one of them.\n\n" +
                "• Some interrupt controllers don't support it. irq_can_set_affinity(irq) tells you."
            )
        }
    }
    item {
        SectionCard(title = "Interrupt: the Bottom Half") {
            BodyText(
                "• Threaded handler (request_threaded_irq): it is a thread, and the kernel moves it to the CPU of its interrupt. Choose the interrupt's CPU, and the thread follows.\n\n" +
                "• Softirq and tasklet: they run on the CPU that raised them. If the interrupt comes on CPU 2, its softirq runs on CPU 2, right afterwards or in the thread ksoftirqd/2. So again, choose the interrupt's CPU.\n\n" +
                "• Workqueue: see below. The interrupt handler can choose any CPU with queue_work_on().\n\n" +
                "• Timers: add_timer_on() or the PINNED modes."
            )
        }
    }
    item {
        SectionCard(title = "Kernel Thread") {
            BodyText("One CPU, simplest way:")
            CodeBlock(
                """/* The thread will be called "mythread/2" */
t = kthread_run_on_cpu(my_fn, data, 2, "mythread/%u");
if (IS_ERR(t))
    return PTR_ERR(t);"""
            )
            BodyText("Several CPUs. Set the mask before the thread runs for the first time:")
            CodeBlock(
                """t = kthread_create(my_fn, data, "mythread");
if (IS_ERR(t))
    return PTR_ERR(t);

err = set_cpus_allowed_ptr(t, mask);
if (err)
    pr_warn("mask not set: %d\n", err);
wake_up_process(t);"""
            )
            BodyText("How strict is it?")
            CodeBlock(
                """kthread_bind(t, cpu)      fixed. User space can't
                          change it (taskset fails)
set_cpus_allowed_ptr()    strict, but root can change it
kthread_affine_preferred  a wish, for example "near this
  (t, mask)   (6.14+)     memory". Before the first wake up"""
            )
            BodyText("If the thread's last allowed CPU is turned off, the kernel moves the thread to another one instead of stopping it. If that isn't acceptable, handle it with a CPU hotplug function.")
            Gap()
            BodyText("kthread_bind_mask() exists in the kernel, but modules can't use it, because it isn't exported.")
        }
    }
    item {
        SectionCard(title = "Workqueue") {
            CodeBlock(
                """/* On CPU 2 */
queue_work_on(2, my_wq, &work);
queue_delayed_work_on(2, my_wq, &dwork, HZ);

/* On every online CPU: one work_struct for each */
cpus_read_lock();
for_each_online_cpu(cpu)
    queue_work_on(cpu, my_wq, per_cpu_ptr(works, cpu));
cpus_read_unlock();

/* Bound to a CPU: by default the one that queues it */
my_wq = alloc_workqueue("my_wq", WQ_PERCPU, 0);

/* Not bound: the scheduler chooses */
my_wq = alloc_workqueue("my_wq", WQ_UNBOUND, 0);"""
            )
            BodyText("queue_work_on() needs a WQ_PERCPU queue to really stay on that CPU. In an unbound queue it is hardly more than a hint. If the CPU is offline, the work runs somewhere else, so check smp_processor_id() if it must be right, or hold cpus_read_lock() while you queue it and wait for it.")
            Gap()
            BodyText("WQ_PERCPU exists since 6.17. Before that, a queue without WQ_UNBOUND was always bound. In 7.4 you get a warning if you give neither of them.")
            Gap()
            BodyText("A set of CPUs for an unbound queue is chosen by the administrator. Add the flag WQ_SYSFS:")
            CodeBlock(
                """alloc_workqueue("my_wq", WQ_UNBOUND | WQ_SYSFS, 0);

# as root, a hexadecimal mask: c = CPUs 2 and 3
echo c > /sys/bus/workqueue/devices/my_wq/cpumask

# all unbound queues of the system
echo c > /sys/devices/virtual/workqueue/cpumask"""
            )
            BodyText("The kernel function for this, apply_workqueue_attrs(), isn't exported to modules.")
        }
    }
    item {
        SectionCard(title = "Your Driver's read(), write() and ioctl()") {
            BodyText("They run in the calling program's own thread, on its CPU. The affinity belongs to the program, so don't change it from the driver. If a part must run on a certain CPU, hand it over and wait:")
            CodeBlock(
                """static long read_counter(void *arg)
{
    /* runs in a worker on the chosen CPU, may sleep */
    return do_read_hw_counter(arg);
}

/* in ioctl: */
cpus_read_lock();               /* CPU can't go offline */
if (cpu_online(cpu))
    ret = work_on_cpu(cpu, read_counter, dev);
else
    ret = -ENODEV;
cpus_read_unlock();"""
            )
            BodyText("If cpu comes from the program, first check that it is less than nr_cpu_ids. For something very short that doesn't sleep, smp_call_function_single() is faster.")
            Gap()
            BodyText("The program itself can choose its CPU, with taskset or sched_setaffinity().")
        }
    }
    item {
        RelatedScreensCard(
            "CPU Affinity: Benefits and User Programs" to onAffinity,
            "Timers: On Which CPU They Run" to onTimers
        )
    }
}

private fun LazyListScope.verifyingTab() {
    item {
        SectionCard(title = "Every CPU Except 0 and 1") {
            BodyText("There is no function to exclude a CPU. Build the set of allowed CPUs, and leave the others out:")
            CodeBlock(
                """#include <linux/cpumask.h>

static int avoid_cpu01(struct task_struct *t)
{
    cpumask_var_t mask;
    int err;

    if (!alloc_cpumask_var(&mask, GFP_KERNEL))
        return -ENOMEM;

    cpumask_copy(mask, cpu_possible_mask);
    cpumask_clear_cpu(0, mask);
    cpumask_clear_cpu(1, mask);

    /* fails if no online CPU is left */
    err = set_cpus_allowed_ptr(t, mask);

    free_cpumask_var(mask);     /* it was copied */
    return err;
}"""
            )
            BodyText("For an interrupt use the same mask with irq_set_affinity(irq, mask), which copies it too.")
            Gap()
            BodyText("A cpumask can be large (one bit for each possible CPU), so use cpumask_var_t instead of a struct cpumask on the stack.")
        }
    }
    item {
        SectionCard(title = "Keeping a CPU Free: Boot Options") {
            BodyText("To keep the whole system away from a CPU, for example for real-time work, the administrator uses kernel options:")
            CodeBlock(
                """isolcpus=2,3       the scheduler puts no normal tasks
                   there. A task must be pinned to them
nohz_full=2,3      no regular tick while one task runs
irqaffinity=0,1    interrupts go to 0 and 1 by default
workqueue.unbound_cpus=0,1
                   unbound workers only on 0 and 1"""
            )
            BodyText("While the system is running, cgroups (cpuset) can do much of this. A good driver respects these settings and doesn't pin its threads without need.")
            Gap()
            BodyText("Not everything can be kept away. A pinned thread, a per-CPU worker or smp_call_function() from any driver still reaches an isolated CPU.")
        }
    }
    item {
        SectionCard(title = "Verify in the Code") {
            CodeBlock(
                """/* Where am I? */
pr_info("%s on CPU %d\n", __func__,
        raw_smp_processor_id());

/* In a worker or a thread that must be on dev->cpu */
WARN_ON_ONCE(raw_smp_processor_id() != dev->cpu);

/* Am I allowed to use per-CPU data here? */
lockdep_assert_preemption_disabled();"""
            )
            BodyText("smp_processor_id() gives the same number, but with CONFIG_DEBUG_PREEMPT it warns if you could be moved right after the call:")
            CodeBlock("BUG: using smp_processor_id() in preemptible code")
            BodyText("This warning nearly always shows a real mistake. Don't hide it with the raw_ version, unless the number is only for a message.")
        }
    }
    item {
        SectionCard(title = "Verify From Outside") {
            CodeBlock(
                """# Interrupts: one column for each CPU
watch -n1 cat /proc/interrupts
watch -n1 cat /proc/softirqs

# Threads: PSR is the CPU of now or the last time
ps -eLo pid,psr,comm | grep mythread
taskset -cp PID                 # allowed CPUs
grep Cpus_allowed_list /proc/PID/status

# Every move of a task to another CPU
sudo perf trace -a -e sched:sched_migrate_task

# On which CPU does a function run? [002] = CPU 2
cd /sys/kernel/tracing
echo my_irq > set_ftrace_filter
echo function > current_tracer
cat trace_pipe
echo nop > current_tracer"""
            )
        }
    }
    item {
        SectionCard(title = "Test It") {
            BodyText("As root, turn a CPU off and on while your module is working. This finds most mistakes with per-CPU data and pinned threads:")
            CodeBlock(
                """echo 0 > /sys/devices/system/cpu/cpu2/online
echo 1 > /sys/devices/system/cpu/cpu2/online"""
            )
        }
    }
}
