package com.example.linuxapp.screens.permissions

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.linuxapp.screens.kernel.BodyText
import com.example.linuxapp.screens.kernel.CodeBlock
import com.example.linuxapp.screens.kernel.SectionCard
import com.example.linuxapp.screens.kernel.SectionTab
import com.example.linuxapp.screens.kernel.TabbedSectionScreen

private val PREEMPT_RT_TABS = listOf(
    SectionTab("Real Time") { realTimeTab() },
    SectionTab("Preemption Models") { preemptionModelsTab() },
    SectionTab("What RT Changes") { whatRtChangesTab() },
    SectionTab("Using It") { usingRtTab() }
)

@Composable
fun PreemptRtScreen(onBack: () -> Unit) {
    TabbedSectionScreen(title = "PREEMPT_RT", onBack = onBack, tabs = PREEMPT_RT_TABS)
}

private fun LazyListScope.realTimeTab() {
    item {
        SectionCard(title = "What Does \"Real Time\" Mean?") {
            BodyText("Real time does not mean fast. It means PREDICTABLE: when an event happens (a sensor fires, a timer expires), the code that handles it starts before a known deadline, every time. What matters is the WORST case, not the average.")
            CodeBlock(
                """event (interrupt)                    handler thread runs
     |<---------- latency ---------->|
                                     |        | deadline

System A:  average   5 us, worst 20,000 us   fast, NOT real time
System B:  average  30 us, worst      80 us   slower, real time"""
            )
            BodyText("• Hard real time: missing one deadline is a failure (motor control, robot arm, industrial safety).")
            BodyText("• Soft real time: a missed deadline lowers quality but nothing breaks (audio playback, video, games).")
        }
    }
    item {
        SectionCard(title = "What Happens in a Normal Linux Kernel?") {
            BodyText("Suppose a high-priority thread waits for an interrupt. The interrupt arrives, but the thread may not run right away. It can be delayed by:")
            CodeBlock(
                """1. Interrupts disabled      local_irq_disable(), spin_lock_irqsave()
   -> the interrupt itself waits
2. Other IRQ handlers       run to completion, not preemptible
3. Softirqs                 network RX, timers, block completion...
   -> run right after the IRQ, before any thread
4. Preemption disabled      preempt_disable(), every held spinlock
   -> the scheduler may not switch to our thread
5. Kernel code in general   on PREEMPT_NONE a long system call runs
                            until it blocks, yields or returns
6. Priority inversion       a low-priority thread holds a lock
                            that our thread needs"""
            )
            BodyText("Each one is usually short, but none of them has a guaranteed upper bound. A burst of network packets or a slow driver can hold the CPU for milliseconds.")
        }
    }
    item {
        SectionCard(title = "Is Linux Without PREEMPT_RT Suitable for Real Time?") {
            BodyText("Soft real time: usually yes. With CONFIG_PREEMPT and a SCHED_FIFO thread, typical latencies are tens to hundreds of microseconds. Audio production works this way.")
            Spacer(modifier = Modifier.height(8.dp))
            BodyText("Hard real time: no. Typical latency is good, but there is no bound on the worst case. A SCHED_FIFO thread has priority over other THREADS. It has no priority over interrupt handlers, softirqs or a thread that holds a spinlock.")
            Spacer(modifier = Modifier.height(8.dp))
            BodyText("PREEMPT_RT closes most of this gap by turning those non-preemptible regions into code that the scheduler controls.")
        }
    }
}

private fun LazyListScope.preemptionModelsTab() {
    item {
        SectionCard(title = "Is There a Kernel That Is Never Preempted?") {
            BodyText("Yes, and it is one of the options you listed: PREEMPT_NONE. Kernel code there is never preempted involuntarily. A thread inside a system call keeps the CPU until it blocks, calls cond_resched(), or returns to user mode.")
            Spacer(modifier = Modifier.height(8.dp))
            BodyText("Two things still happen even with PREEMPT_NONE:")
            BodyText("• Interrupts. They still stop the kernel code, run their handler, and return to the same kernel code.")
            BodyText("• User-mode preemption. A thread running user code can always be preempted, in every configuration.")
        }
    }
    item {
        SectionCard(title = "Important: Linux 7.0 Reduced the Choices") {
            CodeBlock(
                """Up to 6.19        NONE, VOLUNTARY, PREEMPT (full), LAZY (6.13+)
7.0 and later     on x86, arm64, riscv, powerpc, s390,
                  loongarch: only PREEMPT (full) and LAZY

                  NONE       only on architectures that cannot
                             preempt the kernel at all
                  VOLUNTARY  only on architectures that have no
                             LAZY support

PREEMPT_RT        a separate switch, combined with full or lazy"""
            )
            BodyText("Why: NONE and VOLUNTARY depended on cond_resched() calls scattered by hand through the kernel. LAZY gives similar throughput and lets the scheduler decide. NONE and VOLUNTARY still matter, because long-term kernels up to 6.18 are in wide use.")
            Spacer(modifier = Modifier.height(8.dp))
            BodyText("The boot options preempt=none and preempt=voluntary are gone on those architectures too. cond_resched() still exists in the source, but there it no longer switches tasks. The cards below keep all the models and mark which are no longer available.")
        }
    }
    item {
        SectionCard(title = "PREEMPT_NONE (\"Server\")") {
            BodyText("No longer available since Linux 7.0 on x86, arm64, riscv, powerpc, s390 and loongarch. Available up to 6.19.")
            Spacer(modifier = Modifier.height(8.dp))
            BodyText("Kernel code runs until it blocks, yields or returns to user mode.")
            Spacer(modifier = Modifier.height(8.dp))
            BodyText("Pros:")
            BodyText("• Best throughput: fewer context switches and warmer CPU caches.")
            BodyText("• preempt_disable() costs almost nothing.")
            BodyText("• A thread holding a kernel mutex is less likely to be switched out while others wait for it.")
            Spacer(modifier = Modifier.height(8.dp))
            BodyText("Cons:")
            BodyText("• Worst latency: one long system call can delay every other thread on that CPU.")
            BodyText("• Long loops need cond_resched(). Forgetting one causes stalls and \"soft lockup\" warnings.")
            BodyText("• Not usable for real time.")
            Spacer(modifier = Modifier.height(8.dp))
            BodyText("Used for: servers, batch jobs, scientific computing.")
        }
    }
    item {
        SectionCard(title = "PREEMPT_VOLUNTARY (\"Desktop\")") {
            BodyText("No longer available since Linux 7.0 on x86, arm64, riscv, powerpc, s390 and loongarch. It remains on architectures without LAZY support, such as 32-bit ARM.")
            Spacer(modifier = Modifier.height(8.dp))
            BodyText("Like NONE, with extra points where the kernel offers to give up the CPU. Those points are inside might_sleep(), so many common kernel paths include one. Between these points kernel code is still not preempted.")
            Spacer(modifier = Modifier.height(8.dp))
            BodyText("Pros:")
            BodyText("• Better responsiveness than NONE for a very small throughput cost.")
            BodyText("• Simple. It was the default in many distributions for years.")
            Spacer(modifier = Modifier.height(8.dp))
            BodyText("Cons:")
            BodyText("• Still no bound: latency depends on where the developers placed the points.")
            BodyText("• Not usable for real time.")
        }
    }
    item {
        SectionCard(title = "PREEMPT (Full, \"Low-Latency Desktop\")") {
            BodyText("Kernel code can be preempted anywhere, except in critical sections: while preemption or interrupts are disabled, a spinlock is held, or an interrupt or softirq is running.")
            Spacer(modifier = Modifier.height(8.dp))
            BodyText("Pros:")
            BodyText("• Low latency, usually well under a millisecond.")
            BodyText("• A long system call no longer blocks an urgent thread.")
            Spacer(modifier = Modifier.height(8.dp))
            BodyText("Cons:")
            BodyText("• Slightly lower throughput: more context switches, and preempt_count must be maintained.")
            BodyText("• Lock holders are preempted more often, so others wait longer for mutexes.")
            BodyText("• Spinlock sections, IRQ handlers and softirqs still can't be preempted, so the worst case is not bounded.")
            Spacer(modifier = Modifier.height(8.dp))
            BodyText("Used for: desktops, phones, audio, embedded devices with millisecond requirements.")
        }
    }
    item {
        SectionCard(title = "PREEMPT_LAZY (Since 6.13)") {
            BodyText("The kernel is preemptible as in full, but the scheduler is less eager. A real-time or deadline thread preempts immediately. A normal thread usually waits until the running one returns to user mode, or until the next timer tick forces the switch.")
            Spacer(modifier = Modifier.height(8.dp))
            BodyText("Pros:")
            BodyText("• Throughput close to VOLUNTARY, with real-time threads treated as in full.")
            BodyText("• No need for hand-placed cond_resched() calls.")
            Spacer(modifier = Modifier.height(8.dp))
            BodyText("Cons:")
            BodyText("• Normal threads may wait up to about one tick longer than with full.")
            BodyText("• The same non-preemptible regions as full, so no hard real time by itself.")
        }
    }
    item {
        SectionCard(title = "PREEMPT_RT (\"Fully Preemptible\")") {
            BodyText("Almost everything becomes preemptible, including code holding a normal spinlock, softirqs, and most interrupt handlers.")
            Spacer(modifier = Modifier.height(8.dp))
            BodyText("Pros:")
            BodyText("• Small and predictable worst-case latency, often tens of microseconds on suitable hardware.")
            BodyText("• Priority inheritance in kernel locks prevents unbounded priority inversion.")
            BodyText("• Interrupt handlers have priorities that you can set.")
            Spacer(modifier = Modifier.height(8.dp))
            BodyText("Cons:")
            BodyText("• Lower throughput: heavier locks and more context switches. Network and disk-heavy loads feel it most.")
            BodyText("• Higher AVERAGE cost in exchange for a better WORST case.")
            BodyText("• Drivers must follow the RT rules (see the Using It tab).")
            BodyText("• A badly written SCHED_FIFO thread can starve the system, including interrupt threads.")
        }
    }
    item {
        SectionCard(title = "Comparison") {
            CodeBlock(
                """                     NONE†  VOLUNT.† LAZY    FULL    RT
Preempt user code    yes    yes      yes     yes     yes
Preempt kernel code  no     at set   yes *   yes     yes
                            points
Preempt a spinlock
  holder             no     no       no      no      yes **
Preempt softirqs     no     no       no      no      yes
IRQ handlers are
  threads            opt.   opt.     opt.    opt.    yes ***
Throughput           best   high     high    good    lowest
Worst-case latency   worst  poor     medium  good    best
Hard real time       no     no       no      no      yes

*    for normal threads, delayed to the tick or user return
**   spinlock_t only; raw_spinlock_t is never preempted
***  except IRQF_NO_THREAD handlers, such as the timer
opt. = individual drivers, or the threadirqs boot option
†    gone since 7.0 on x86, arm64 and other major CPUs"""
            )
        }
    }
}

private fun LazyListScope.whatRtChangesTab() {
    item {
        SectionCard(title = "What Is PREEMPT_RT?") {
            BodyText("PREEMPT_RT began in the mid-2000s as a set of patches outside the kernel. Its pieces were merged gradually, and the final switch became part of mainline Linux in 6.12 (2024). Its principle: keep the time in which the scheduler cannot act as short as possible.")
        }
    }
    item {
        SectionCard(title = "1. Spinlocks Become Sleeping Locks") {
            CodeBlock(
                """                     normal kernel          PREEMPT_RT
spin_lock()          spins                  sleeps (rt_mutex)
                     preemption OFF         preemption ON
spin_lock_irqsave()  interrupts OFF         interrupts stay ON
spin_lock_bh()       softirqs OFF           softirqs OFF,
                                            still preemptible
raw_spin_lock()      spins, preempt. OFF    the same
mutex_lock()         sleeps                 sleeps + priority
                                            inheritance"""
            )
            BodyText("A thread holding a spinlock_t can now be preempted by a more urgent thread. If the urgent thread needs that lock, it sleeps instead of spinning, so the holder can run and release it.")
            Spacer(modifier = Modifier.height(8.dp))
            BodyText("The holder still stays on the same CPU: migration is disabled while the lock is held, so per-CPU pointers stay valid.")
            Spacer(modifier = Modifier.height(8.dp))
            BodyText("raw_spinlock_t keeps the old behaviour. Only the scheduler, low-level interrupt code and similar core code should use it.")
        }
    }
    item {
        SectionCard(title = "2. Priority Inheritance") {
            BodyText("The classic problem is priority inversion:")
            CodeBlock(
                """LOW   holds lock L
HIGH  wants L, waits for LOW
MED   needs no lock, but preempts LOW

Without inheritance: MED runs -> LOW can't finish
                     -> HIGH waits for MED. Unbounded!

With inheritance:    LOW temporarily gets HIGH's priority
                     -> MED can't preempt it
                     -> LOW releases L -> HIGH runs"""
            )
            BodyText("On PREEMPT_RT, mutexes and spinlocks both do this. Counting semaphores don't, because they have no owner to boost. Reader locks are limited too: a writer can't boost several readers.")
        }
    }
    item {
        SectionCard(title = "3. Interrupt Handlers Become Threads") {
            CodeBlock(
                """normal:   IRQ -> your handler runs in hard IRQ context

RT:       IRQ -> tiny stub wakes a kernel thread -> returns
                 irq/42-eth0  (SCHED_FIFO, priority 50)
                 runs your handler, preemptible"""
            )
            BodyText("Your real-time thread can now have a HIGHER priority than a network card's interrupt handler. You decide which matters more.")
        }
    }
    item {
        SectionCard(title = "4. Softirqs, Timers and printk") {
            BodyText("• Softirqs run in thread context and can be preempted.")
            BodyText("• Most high-resolution timer callbacks run in softirq context. Only those marked HRTIMER_MODE_*_HARD run in hard interrupt context.")
            BodyText("• printk() hands its output to console threads, so a slow serial port no longer blocks the caller. That was one of the last obstacles to merging RT.")
        }
    }
    item {
        SectionCard(title = "Why Does It Matter?") {
            BodyText("Before, hard real time usually meant a separate RTOS, a co-kernel such as Xenomai or RTAI, or a second microcontroller. With PREEMPT_RT one ordinary Linux system can run a control loop next to networking, storage and a user interface, with normal drivers and normal POSIX programs.")
            Spacer(modifier = Modifier.height(8.dp))
            BodyText("Typical users: industrial control (EtherCAT, PLCs), robotics, CNC machines (LinuxCNC), telecom, professional audio, automotive test systems.")
        }
    }
    item {
        SectionCard(title = "What It Still Does Not Give You") {
            BodyText("• No mathematical proof. Latency is measured, not formally guaranteed. Safety-critical systems often need a certified RTOS.")
            BodyText("• It can't control the hardware. System management interrupts (SMI) from the firmware, deep CPU sleep states and frequency changes still add latency.")
            BodyText("• Some regions remain non-preemptible: raw spinlocks, the scheduler, interrupt entry, and any code that really disables interrupts.")
            BodyText("• Your program can still ruin it: page faults, memory allocation, and disk or network I/O in the time-critical loop are not bounded.")
        }
    }
}

private fun LazyListScope.usingRtTab() {
    item {
        SectionCard(title = "Check and Enable") {
            CodeBlock(
                """uname -v                  # "... PREEMPT_RT ...", or in newer
                          # kernels "... PREEMPT_{RT,(full)} ..."
cat /sys/kernel/realtime  # 1, but only on kernels with the
                          # RT patch set, not in mainline

# kernel .config
CONFIG_EXPERT=y           # required to see the option
CONFIG_PREEMPT_RT=y       # needs ARCH_SUPPORTS_RT

# ready-made packages, for example
Debian   linux-image-rt-amd64
Ubuntu   ubuntu-realtime (free from 26.04; 22.04 and
         24.04 need Ubuntu Pro)
RHEL     kernel-rt"""
            )
            BodyText("Unlike full and lazy, RT can't be selected with preempt= at boot. It is a different kernel build. Inside an RT kernel, preempt=full and preempt=lazy can still be chosen.")
        }
    }
    item {
        SectionCard(title = "A Real-Time Program") {
            CodeBlock(
                """#include <pthread.h>
#include <sched.h>
#include <sys/mman.h>
#include <time.h>
#include <stdio.h>

#define PERIOD_NS 1000000L          /* 1 ms */

int main(void)
{
    struct sched_param sp = { .sched_priority = 80 };
    struct timespec next;

    /* no page faults later: lock all memory in RAM */
    if (mlockall(MCL_CURRENT | MCL_FUTURE)) {
        perror("mlockall");
        return 1;
    }
    /* above the default IRQ threads (50) */
    if (sched_setscheduler(0, SCHED_FIFO, &sp)) {
        perror("sched_setscheduler");   /* root or CAP_SYS_NICE */
        return 1;
    }

    clock_gettime(CLOCK_MONOTONIC, &next);
    for (;;) {
        next.tv_nsec += PERIOD_NS;
        while (next.tv_nsec >= 1000000000L) {
            next.tv_nsec -= 1000000000L;
            next.tv_sec++;
        }
        /* absolute time: errors do not accumulate */
        clock_nanosleep(CLOCK_MONOTONIC, TIMER_ABSTIME, &next, NULL);

        /* do_control_step();  no malloc, no file I/O, no printf */
    }
}"""
            )
            BodyText("SCHED_DEADLINE is the alternative: instead of a priority you declare a runtime, a deadline and a period, and the kernel checks that the CPU can fulfil all requests.")
        }
    }
    item {
        SectionCard(title = "Tune and Measure") {
            CodeBlock(
                """# keep a CPU for the real-time thread
isolcpus=3 nohz_full=3 rcu_nocbs=3     # boot parameters
echo 7 > /proc/irq/42/smp_affinity     # IRQ 42 on CPUs 0-2
taskset -c 3 ./control_loop

# change an interrupt thread's priority
ps -eLo pid,rtprio,comm | grep irq/
chrt -f -p 70 <pid>

# measure the worst case UNDER LOAD, for hours
cyclictest -m -p 90 -i 1000 -h 400 -D 4h
hackbench -l 100000 &                  # some load

# find who causes a delay
echo wakeup_rt > /sys/kernel/tracing/current_tracer"""
            )
            BodyText("The number to look at in cyclictest is Max, not Avg.")
        }
    }
    item {
        SectionCard(title = "Rules for Drivers on RT") {
            CodeBlock(
                """raw_spin_lock(&raw);
spin_lock(&lock);            /* BUG on RT: spin_lock may sleep */

preempt_disable();
p = kmalloc(n, GFP_ATOMIC);  /* BUG on RT: the allocator uses
                                spinlock_t internally */

local_irq_disable();
spin_lock(&lock);            /* BUG on RT */
spin_lock_irqsave(&lock, f); /* the correct form everywhere */"""
            )
            BodyText("• Use spinlock_t, not raw_spinlock_t, unless the code must run in real hard interrupt context.")
            BodyText("• Don't assume spin_lock_irqsave() disabled interrupts. On RT it didn't.")
            BodyText("• To protect per-CPU data use local_lock_t instead of a bare preempt_disable().")
            BodyText("• Keep raw_spinlock_t and interrupts-off regions very short.")
            BodyText("• Test with CONFIG_PROVE_LOCKING and CONFIG_DEBUG_ATOMIC_SLEEP.")
            Spacer(modifier = Modifier.height(8.dp))
            BodyText("Related: Linux Kernel Mode Programming → Execution Context Types.")
        }
    }
}
