package com.example.linuxapp.screens.kernel

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ModuleTimersScreen(
    onBack: () -> Unit,
    onLowLevel: () -> Unit,
    onDeferredWork: () -> Unit,
    onExecutionContext: () -> Unit
) {
    val tabs = remember(onLowLevel, onDeferredWork, onExecutionContext) {
        listOf(
            SectionTab("Overview") { overviewTab(onLowLevel, onDeferredWork) },
            SectionTab("timer_list") { timerListTab() },
            SectionTab("hrtimer") { hrtimerTab() },
            SectionTab("Execution Context") { contextTab(onExecutionContext) },
            SectionTab("Rearming") { rearmingTab() },
            SectionTab("Cancel & Destroy") { cancelTab() },
            SectionTab("Old Names") { oldNamesTab() }
        )
    }
    TabbedSectionScreen(title = "Timers", onBack = onBack, tabs = tabs)
}

@Composable
private fun Gap() = Spacer(Modifier.height(8.dp))

private fun LazyListScope.overviewTab(onLowLevel: () -> Unit, onDeferredWork: () -> Unit) {
    item {
        SectionCard(title = "What Is a Kernel Timer?") {
            BodyText("A timer calls a function of yours once, at a time in the future. Setting that time is called arming the timer. The code that arms it doesn't wait. It continues at once.")
            Gap()
            BodyText("Typical uses: a timeout (\"the device didn't answer in 2 seconds\"), checking a device regularly, or turning something off after a while.")
        }
    }
    item {
        SectionCard(title = "Short Answers") {
            BodyText(
                "• How is it armed? mod_timer() for a timer_list, hrtimer_start() for an hrtimer.\n\n" +
                "• Where does the callback run? In interrupt context, so it must not sleep.\n\n" +
                "• Can it rearm itself? Yes. A timer fires only once, so a repeating timer has to.\n\n" +
                "• How is it cancelled? timer_delete() or hrtimer_cancel().\n\n" +
                "• Is there a function that waits for the callback to finish? Yes: timer_delete_sync(), timer_shutdown_sync() and hrtimer_cancel()."
            )
        }
    }
    item {
        SectionCard(title = "Which One to Use") {
            CodeBlock(
                """              timer_list    hrtimer       delayed_work
Time unit     jiffies       nanoseconds   jiffies
Precision     milliseconds  microseconds  milliseconds
Callback in   softirq       hard IRQ or   worker thread
                            softirq
May sleep     no            no            YES
Good for      timeouts      exact or      anything that
                            fast timing   must sleep"""
            )
            BodyText("If the callback has to take a mutex, allocate with GFP_KERNEL or talk to a USB device, use delayed_work. Many drivers need exactly this.")
            Gap()
            BodyText("If you only want your own thread to wait, you don't need a timer: use msleep(), usleep_range() or wait_event_timeout().")
        }
    }
    item {
        SectionCard(title = "Jiffies and HZ") {
            BodyText("jiffies is a counter that the kernel increases HZ times per second. HZ is chosen when the kernel is built, and is usually 100, 250, 300 or 1000. With HZ=250 one jiffy is 4 ms.")
            CodeBlock(
                """jiffies + HZ                      in 1 second
jiffies + msecs_to_jiffies(200)   in 200 ms
jiffies + 200      /* WRONG: depends on HZ */

/* jiffies overflows, so compare like this: */
if (time_after(jiffies, deadline))
    pr_info("too late\n");"""
            )
            BodyText("A timer_list never fires early, but it can be late. The kernel sorts timers into groups, and the further away the time is, the coarser the group: up to about 12% late. That is fine for a timeout, and wrong for measuring time.")
        }
    }
    item {
        RelatedScreensCard(
            "Low Level Principles: Are Timers Interrupts?" to onLowLevel,
            "Interrupt Handling & Deferred Work: delayed_work" to onDeferredWork
        )
    }
}

private fun LazyListScope.timerListTab() {
    item {
        SectionCard(title = "The API") {
            CodeBlock(
                """#include <linux/timer.h>

struct timer_list t;

timer_setup(&t, callback, flags);   /* prepare, once */
mod_timer(&t, jiffies + HZ);        /* arm, or move */
timer_pending(&t);                  /* armed now? */

timer_delete(&t);                   /* disarm */
timer_delete_sync(&t);              /* disarm and wait */
timer_shutdown_sync(&t);            /* ... for good */"""
            )
            BodyText("mod_timer() is what you normally use. If the timer isn't armed, it arms it. If it is, it moves it to the new time. It returns 1 if the timer was armed before, otherwise 0. It can be called from any context.")
            Gap()
            BodyText("Others:")
            CodeBlock(
                """DEFINE_TIMER(name, callback)  a global timer, ready
add_timer(&t)                 arms at t.expires. The
                              timer must not be armed yet
add_timer_on(&t, cpu)         the same, on a chosen CPU
mod_timer_pending(&t, when)   only moves it if it is armed
timer_reduce(&t, when)        only moves it earlier"""
            )
            BodyText("Flags for timer_setup(), usually 0:")
            CodeBlock(
                """TIMER_PINNED      stay on the CPU that armed it
TIMER_DEFERRABLE  don't wake an idle CPU for this. It may
                  then fire much later
TIMER_IRQSAFE     callback runs with interrupts disabled.
                  Very rarely needed"""
            )
        }
    }
    item {
        SectionCard(title = "Getting Your Data in the Callback") {
            BodyText("The callback gets only a pointer to the timer. Put the timer inside your own struct, and timer_container_of() gives you the struct:")
            CodeBlock(
                """struct my_dev {
    struct timer_list watchdog;
    int id;
};

static void my_timeout(struct timer_list *t)
{
    struct my_dev *dev = timer_container_of(dev, t, watchdog);

    pr_warn("device %d did not answer\n", dev->id);
}

timer_setup(&dev->watchdog, my_timeout, 0);"""
            )
            BodyText("Up to kernel 6.15 it was called from_timer(), with the same arguments.")
        }
    }
    item {
        SectionCard(title = "Full Example: heartbeat.c") {
            BodyText("Prints a line every two seconds until it is unloaded.")
            CodeBlock(
                """// SPDX-License-Identifier: GPL-2.0
#include <linux/module.h>
#include <linux/jiffies.h>
#include <linux/timer.h>

#define PERIOD (2 * HZ)

static struct heartbeat {
    struct timer_list timer;
    unsigned long beats;
} hb;

static void hb_fire(struct timer_list *t)
{
    struct heartbeat *h = timer_container_of(h, t, timer);

    h->beats++;
    pr_info("heartbeat %lu on CPU %d\n",
            h->beats, smp_processor_id());

    mod_timer(&h->timer, jiffies + PERIOD);  /* again */
}

static int __init hb_init(void)
{
    timer_setup(&hb.timer, hb_fire, 0);
    mod_timer(&hb.timer, jiffies + PERIOD);
    return 0;
}

static void __exit hb_exit(void)
{
    /* Stops it, waits, and prevents rearming */
    timer_shutdown_sync(&hb.timer);
    pr_info("heartbeat stopped after %lu\n", hb.beats);
}

module_init(hb_init);
module_exit(hb_exit);
MODULE_LICENSE("GPL");
MODULE_DESCRIPTION("Repeating timer");"""
            )
            BodyText("If you forget the last call, the timer fires after the module is gone, and the kernel jumps to code that no longer exists.")
            Gap()
            BodyText("Checked against the Linux 7.4 source, but not compiled or run. timer_container_of() needs 6.16 or newer.")
        }
    }
    item {
        SectionCard(title = "Example: A Timeout") {
            BodyText("The timer is armed when a request is sent. If the answer comes in time, the timer is cancelled and never fires.")
            CodeBlock(
                """/* sending */
dev->waiting = true;
send_request(dev);
mod_timer(&dev->watchdog, jiffies + 2 * HZ);

/* the answer arrived (interrupt handler) */
spin_lock(&dev->lock);
if (dev->waiting) {
    dev->waiting = false;
    timer_delete(&dev->watchdog);     /* does not wait */
    finish_request(dev, 0);
}
spin_unlock(&dev->lock);

/* the timer fired (softirq) */
spin_lock_irqsave(&dev->lock, flags);
if (dev->waiting) {
    dev->waiting = false;
    finish_request(dev, -ETIMEDOUT);
}
spin_unlock_irqrestore(&dev->lock, flags);"""
            )
            BodyText("The answer and the timeout can happen at the same moment on two CPUs. The variable waiting, protected by the lock, decides who was first, so the request is finished exactly once.")
        }
    }
}

private fun LazyListScope.hrtimerTab() {
    item {
        SectionCard(title = "The API") {
            BodyText("hrtimer means high-resolution timer. It counts in nanoseconds and uses the timer chip directly instead of the regular tick.")
            CodeBlock(
                """#include <linux/hrtimer.h>

struct hrtimer t;

hrtimer_setup(&t, callback, CLOCK_MONOTONIC,
              HRTIMER_MODE_REL);            /* 6.13+ */
hrtimer_start(&t, ms_to_ktime(5), HRTIMER_MODE_REL);

hrtimer_active(&t);           /* armed or running? */
hrtimer_try_to_cancel(&t);    /* -1 if it is running */
hrtimer_cancel(&t);           /* cancels and waits */"""
            )
            BodyText("Give hrtimer_setup() and hrtimer_start() the same mode:")
            CodeBlock(
                """HRTIMER_MODE_REL    from now
HRTIMER_MODE_ABS    at this time of the clock

add to the name:
..._PINNED          stay on this CPU
..._SOFT            callback in softirq
..._HARD            callback in hard IRQ, on PREEMPT_RT too"""
            )
            BodyText("Clocks: CLOCK_MONOTONIC only goes forward and is the usual choice. CLOCK_BOOTTIME also counts the time that the machine was asleep. CLOCK_REALTIME is the time of day and can jump.")
        }
    }
    item {
        SectionCard(title = "Full Example: tick5ms.c") {
            BodyText("Runs every 5 milliseconds. The return value says whether it continues.")
            CodeBlock(
                """// SPDX-License-Identifier: GPL-2.0
#include <linux/module.h>
#include <linux/hrtimer.h>
#include <linux/ktime.h>

static struct hrtimer tick;
static ktime_t period;
static u64 calls, missed;

static enum hrtimer_restart tick_fire(struct hrtimer *t)
{
    u64 periods;

    calls++;

    /* Moves the time forward by whole periods, until it
       is in the future. Returns how many it needed. */
    periods = hrtimer_forward_now(t, period);
    if (periods > 1)
        missed += periods - 1;

    return HRTIMER_RESTART;
}

static int __init tick_init(void)
{
    period = ms_to_ktime(5);
    hrtimer_setup(&tick, tick_fire, CLOCK_MONOTONIC,
                  HRTIMER_MODE_REL);
    hrtimer_start(&tick, period, HRTIMER_MODE_REL);
    return 0;
}

static void __exit tick_exit(void)
{
    hrtimer_cancel(&tick);
    pr_info("calls=%llu missed=%llu\n", calls, missed);
}

module_init(tick_init);
module_exit(tick_exit);
MODULE_LICENSE("GPL");
MODULE_DESCRIPTION("Periodic hrtimer");"""
            )
            BodyText("For data inside a struct use container_of(t, struct my_dev, timer).")
            Gap()
            BodyText("Be careful with very short periods. A timer of 10 microseconds causes 100,000 interrupts per second. If the callback takes longer than the period, the CPU does nothing else.")
            Gap()
            BodyText("Checked against the Linux 7.4 source, but not compiled or run.")
        }
    }
}

private fun LazyListScope.contextTab(onExecutionContext: () -> Unit) {
    item {
        SectionCard(title = "Where the Callback Runs") {
            CodeBlock(
                """Timer               Normal kernel  PREEMPT_RT kernel
timer_list          softirq        softirq, which runs
                                   in a thread there
hrtimer (default)   hard IRQ       softirq (in a thread)
hrtimer _SOFT       softirq        softirq (in a thread)
hrtimer _HARD       hard IRQ       hard IRQ
delayed_work        worker thread  worker thread"""
            )
            BodyText("current is whatever task was interrupted, not the one that armed the timer. So the callback has no user memory of \"its\" program.")
        }
    }
    item {
        SectionCard(title = "What the Callback May Do") {
            CodeBlock(
                """Allowed                    Not allowed
spin_lock()                mutex_lock()
kmalloc(.., GFP_ATOMIC)    kmalloc(.., GFP_KERNEL)
wake_up(), complete()      wait_event(), msleep()
schedule_work()            copy_to_user()
mod_timer()                timer_delete_sync() on the
                           same timer"""
            )
            BodyText("Keep it short. While it runs, other softirqs on that CPU wait, and for a hard IRQ callback everything on it waits.")
            Gap()
            BodyText("If the timer has to start work that sleeps, let it only start a worker:")
            CodeBlock(
                """static void my_timeout(struct timer_list *t)
{
    struct my_dev *dev = timer_container_of(dev, t, timer);

    schedule_work(&dev->reset_work);  /* may sleep there */
}"""
            )
        }
    }
    item {
        SectionCard(title = "Which Locks to Use") {
            BodyText("If the callback and other code share data, the other code has to keep the callback away while it holds the lock:")
            CodeBlock(
                """Callback runs in    In process context use
softirq             spin_lock_bh()
hard IRQ            spin_lock_irqsave()"""
            )
            BodyText("With a plain spin_lock(), the timer can fire on the same CPU while the lock is held, and then waits for it forever. Inside a softirq callback plain spin_lock() is enough, unless an interrupt handler takes the same lock.")
        }
    }
    item {
        SectionCard(title = "On Which CPU?") {
            BodyText("Normally on the CPU that armed it. But since 6.9, if that CPU goes to sleep, another one may run the timer for it. An hrtimer may also be placed on another CPU when it is armed.")
            Gap()
            BodyText("If the CPU matters, for example because of per-CPU data, say so:")
            CodeBlock(
                """/* timer_list: stay here */
timer_setup(&t, callback, TIMER_PINNED);

/* timer_list: a chosen CPU */
t.expires = jiffies + HZ;
add_timer_on(&t, 3);

/* hrtimer: stay here */
hrtimer_start(&h, delay, HRTIMER_MODE_REL_PINNED);"""
            )
            BodyText("If a CPU is turned off, its timers move to another one, pinned or not.")
        }
    }
    item {
        RelatedScreensCard("Execution Context Types" to onExecutionContext)
    }
}

private fun LazyListScope.rearmingTab() {
    item {
        SectionCard(title = "Can a Timer Rearm Itself?") {
            BodyText("Yes, both kinds can, from inside their own callback. When the callback starts, the timer is already disarmed, so nothing special is needed.")
            CodeBlock(
                """/* timer_list */
static void fire(struct timer_list *t)
{
    do_something();
    mod_timer(t, jiffies + HZ);
}

/* hrtimer */
static enum hrtimer_restart hfire(struct hrtimer *t)
{
    do_something();
    hrtimer_forward_now(t, ms_to_ktime(10));
    return HRTIMER_RESTART;    /* or HRTIMER_NORESTART */
}"""
            )
            BodyText("An hrtimer callback that returns HRTIMER_RESTART must first move the time forward. Otherwise the time is still in the past, and it fires again at once, forever.")
        }
    }
    item {
        SectionCard(title = "Avoiding Drift") {
            BodyText("\"Now + 1 second\" adds the delay of each call, so the timer slowly gets later. For a steady rhythm, add the period to the planned time instead:")
            CodeBlock(
                """drifts:   mod_timer(t, jiffies + HZ);
steady:   mod_timer(t, t->expires + HZ);

/* hrtimer_forward_now() is always steady */"""
            )
            BodyText("With the steady form, a callback that was delayed for a long time gets a time in the past, and fires several times quickly until it has caught up.")
        }
    }
    item {
        SectionCard(title = "The Callback May Also Free the Timer") {
            BodyText("The kernel doesn't touch a timer_list after it has called the function, so a timer that fires once can free the struct that contains it. This is only correct if nobody else can still use that struct, for example to cancel the timer.")
        }
    }
}

private fun LazyListScope.cancelTab() {
    item {
        SectionCard(title = "The Functions") {
            CodeBlock(
                """Function                Waits for   Blocks later
                        callback?   rearming?
timer_delete()          no          no
timer_delete_sync()     YES         no
timer_shutdown()        no          YES
timer_shutdown_sync()   YES         YES
hrtimer_cancel()        YES         no
hrtimer_try_to_cancel() no          no"""
            )
            BodyText("So yes, there is a synchronize function. The callback may be running on another CPU at the moment you cancel. The functions with _sync, and hrtimer_cancel(), return only after it has finished.")
            Gap()
            BodyText("There is no separate function to destroy a timer. It is just part of your struct. After timer_shutdown_sync() you can free the struct.")
        }
    }
    item {
        SectionCard(title = "Which One, When") {
            BodyText(
                "• Normal operation, for example the answer arrived: timer_delete(). It is fast and works in any context. The callback may still be running, so protect your data.\n\n" +
                "• You want to stop it now and arm it again later: timer_delete_sync().\n\n" +
                "• The struct is going to be freed, or the module unloaded: timer_shutdown_sync()."
            )
            Gap()
            BodyText("Why isn't timer_delete_sync() enough for the last one? It handles a callback that rearms itself. But if other code, such as an interrupt handler or a worker, calls mod_timer() right after it, the timer is armed again and fires on freed memory. After timer_shutdown_sync(), mod_timer() silently does nothing. To use the timer again you have to call timer_setup().")
            Gap()
            BodyText("timer_shutdown_sync() exists since 6.2. For an hrtimer you have to stop the code that arms it yourself, for example with a variable under a lock.")
        }
    }
    item {
        SectionCard(title = "The Deadlock") {
            BodyText("Don't wait for the callback while you hold a lock that the callback needs:")
            CodeBlock(
                """CPU 0                       CPU 1
spin_lock_bh(&dev->lock);
                            callback starts
timer_delete_sync(&t);      spin_lock(&dev->lock);
  waits for the callback      waits for CPU 0
        ... both wait forever ..."""
            )
            BodyText("Release the lock first, then cancel.")
            Gap()
            BodyText(
                "More rules for the functions that wait:\n\n" +
                "• Never call them from the timer's own callback. It would wait for itself.\n\n" +
                "• timer_delete_sync() and timer_shutdown_sync() must not be called from a hard interrupt handler, unless the timer has TIMER_IRQSAFE.\n\n" +
                "• On PREEMPT_RT they may sleep, so don't call them in atomic context there."
            )
        }
    }
    item {
        SectionCard(title = "A Timer Together With a Worker") {
            BodyText("Often the timer starts a worker, and the worker arms the timer again. The order when stopping matters:")
            CodeBlock(
                """static void my_remove(struct my_dev *dev)
{
    /* 1. no more new events from the device */
    free_irq(dev->irq, dev);

    /* 2. the timer: stopped, and nobody can rearm it */
    timer_shutdown_sync(&dev->timer);

    /* 3. a worker that the timer had already started */
    cancel_work_sync(&dev->work);

    /* 4. now nobody uses the struct */
    kfree(dev);
}"""
            )
            BodyText("With timer_delete_sync() in step 2, the worker could arm the timer again before step 3. For delayed_work one call is enough: cancel_delayed_work_sync().")
        }
    }
    item {
        SectionCard(title = "Finding Mistakes") {
            BodyText("Build a test kernel with these options:")
            CodeBlock(
                """CONFIG_DEBUG_OBJECTS_TIMERS  freeing an armed timer,
                             using one without setup
CONFIG_PROVE_LOCKING         the deadlock above
CONFIG_KASAN                 use of freed memory
CONFIG_DEBUG_ATOMIC_SLEEP    sleeping in the callback"""
            )
            CodeBlock(
                """# Watch timers of the whole system
cd /sys/kernel/tracing
echo 1 > events/timer/timer_expire_entry/enable
cat trace_pipe
echo 0 > events/timer/timer_expire_entry/enable

sudo cat /proc/timer_list     # active hrtimers"""
            )
        }
    }
}

private fun LazyListScope.oldNamesTab() {
    item {
        SectionCard(title = "Names in Older Code") {
            BodyText("The timer functions were renamed in recent years. Books and older drivers use the old names, which don't compile on new kernels.")
            CodeBlock(
                """Old name            New name              Old one gone in
init_timer(),       timer_setup()         4.15
setup_timer()
del_timer()         timer_delete()        6.15
del_timer_sync()    timer_delete_sync()   6.15
from_timer()        timer_container_of()  6.16
hrtimer_init() and  hrtimer_setup()       6.15
t.function = ...    (new in 6.13)"""
            )
            BodyText("timer_delete_sync() and timer_shutdown_sync() exist since 6.2.")
        }
    }
    item {
        SectionCard(title = "One Module for Old and New Kernels") {
            CodeBlock(
                """#include <linux/version.h>

#if LINUX_VERSION_CODE < KERNEL_VERSION(6, 16, 0)
#define timer_container_of(var, t, field) \
        from_timer(var, t, field)
#endif

#if LINUX_VERSION_CODE < KERNEL_VERSION(6, 13, 0)
static inline void hrtimer_setup(struct hrtimer *t,
        enum hrtimer_restart (*fn)(struct hrtimer *),
        clockid_t clock, enum hrtimer_mode mode)
{
    hrtimer_init(t, clock, mode);
    t->function = fn;
}
#endif"""
            )
            BodyText("Distributions sometimes bring new functions to their older kernels. If the compiler says that a name is defined twice, that is the reason.")
        }
    }
}
