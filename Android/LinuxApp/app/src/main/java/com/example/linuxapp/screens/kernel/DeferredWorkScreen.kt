package com.example.linuxapp.screens.kernel

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DeferredWorkScreen(onBack: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Interrupt Handling & Deferred Work",
                        color = Color(0xFF00FF41),
                        fontFamily = FontFamily.Monospace,
                        fontSize = 16.sp
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Black)
            )
        },
        containerColor = Color.Black
    ) { innerPadding ->
        LazyColumn(
            contentPadding = PaddingValues(
                start = 16.dp,
                end = 16.dp,
                top = innerPadding.calculateTopPadding() + 8.dp,
                bottom = 8.dp
            )
        ) {

            item {
                SectionCard(title = "Registering an Interrupt Handler") {
                    BodyText(
                        "A driver registers an interrupt handler with request_irq(). This tells the kernel " +
                        "which function to call when the hardware raises the specified IRQ line."
                    )
                    CodeBlock(
                        "#include <linux/interrupt.h>\n" +
                        "\n" +
                        "/* Signature of the handler callback: */\n" +
                        "irqreturn_t my_handler(int irq, void *dev_id);\n" +
                        "\n" +
                        "/* Register (e.g., in probe()): */\n" +
                        "int err = request_irq(\n" +
                        "    irq,           /* IRQ line number (from platform data,\n" +
                        "                      device tree, or pci_irq_vector()) */\n" +
                        "    my_handler,    /* callback */\n" +
                        "    IRQF_SHARED,   /* flags — see below */\n" +
                        "    \"my_device\",   /* name shown in /proc/interrupts */\n" +
                        "    &mydev         /* dev_id — identifies this device;\n" +
                        "                      for shared IRQs, must be unique */\n" +
                        ");\n" +
                        "if (err)\n" +
                        "    return err;\n" +
                        "\n" +
                        "/* Unregister (e.g., in remove()): */\n" +
                        "free_irq(irq, &mydev);  /* dev_id must match request_irq */"
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    BodyText("Common flags:")
                    CodeBlock(
                        "IRQF_SHARED          — share the IRQ line with other devices\n" +
                        "IRQF_TRIGGER_RISING  — trigger on rising edge\n" +
                        "IRQF_TRIGGER_FALLING — trigger on falling edge\n" +
                        "IRQF_TRIGGER_HIGH    — trigger while line is high (level)\n" +
                        "IRQF_TRIGGER_LOW     — trigger while line is low (level)"
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    BodyText(
                        "free_irq() must always be called before the driver unloads or the device is " +
                        "removed, to prevent stale handler pointers from being called after the driver " +
                        "memory is freed."
                    )
                }
            }

            item {
                SectionCard(title = "What To Do In The IRQ Handler") {
                    BodyText(
                        "Handling an interrupt is usually split into two parts:\n" +
                        "  • Top half: runs immediately when the interrupt arrives. Short and urgent.\n" +
                        "  • Bottom half: runs a little later and does the rest of the work."
                    )
                    BodyText(
                        "Is the IRQ handler the top half? Yes. The function you give to request_irq() is the top half. " +
                        "Whatever it schedules for later is the bottom half."
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    BodyText(
                        "The handler runs in interrupt context. This means: no sleeping, no blocking, " +
                        "no mutexes, no memory allocation with GFP_KERNEL. It must finish in microseconds. " +
                        "The handler must return IRQ_HANDLED if it serviced the interrupt, or IRQ_NONE if " +
                        "the interrupt was not from this device (important for shared IRQ lines)."
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    BodyText("Do in the handler (top half):")
                    CodeBlock(
                        "• Acknowledge the interrupt to the hardware — write to a status register\n" +
                        "  to clear the IRQ line, otherwise the interrupt fires again immediately\n" +
                        "• Read the minimum necessary data from hardware registers (a status byte,\n" +
                        "  a single value from a FIFO)\n" +
                        "• Save that data to a shared buffer or flag\n" +
                        "• Schedule deferred work to process the data\n" +
                        "• Return IRQ_HANDLED"
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    BodyText("Leave for the bottom half:")
                    CodeBlock(
                        "• Anything taking more than a few microseconds\n" +
                        "• I2C / SPI register reads (they can sleep)\n" +
                        "• Memory allocation with GFP_KERNEL\n" +
                        "• Taking a mutex\n" +
                        "• Processing a full packet or data buffer"
                    )
                    BodyText(
                        "I2C, GFP_KERNEL and mutexes can sleep, so they need a bottom half that is allowed to: a threaded IRQ or a workqueue."
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    BodyText("Pattern — top half and bottom half:")
                    CodeBlock(
                        "struct my_dev {\n" +
                        "    void __iomem      *base;\n" +
                        "    atomic_t           events;  /* not handled yet */\n" +
                        "    struct work_struct work;\n" +
                        "};\n" +
                        "\n" +
                        "/* ---- top half ---- */\n" +
                        "irqreturn_t my_handler(int irq, void *dev_id) {\n" +
                        "    struct my_dev *dev = dev_id;\n" +
                        "    u32 status = readl(dev->base + STATUS_REG);\n" +
                        "\n" +
                        "    if (!(status & MY_EVENTS))\n" +
                        "        return IRQ_NONE;      /* not our device */\n" +
                        "\n" +
                        "    /* 1. Acknowledge, and remember what happened */\n" +
                        "    writel(status, dev->base + STATUS_REG);\n" +
                        "    atomic_or(status, &dev->events);\n" +
                        "\n" +
                        "    /* 2. Schedule the bottom half */\n" +
                        "    schedule_work(&dev->work);\n" +
                        "    return IRQ_HANDLED;\n" +
                        "}\n" +
                        "\n" +
                        "/* ---- bottom half ---- */\n" +
                        "void my_work_fn(struct work_struct *w) {\n" +
                        "    struct my_dev *dev =\n" +
                        "        container_of(w, struct my_dev, work);\n" +
                        "    u32 events = atomic_xchg(&dev->events, 0);\n" +
                        "\n" +
                        "    /* process context: can sleep, allocate ... */\n" +
                        "    handle_events(dev, events);\n" +
                        "}"
                    )
                }
            }

            item {
                SectionCard(title = "Bottom Halves: The Options") {
                    CodeBlock(
                        "Option         Runs in          Sleep?  Choose it when\n" +
                        "──────────────────────────────────────────────────────\n" +
                        "Threaded IRQ   its own thread   Yes     the work belongs\n" +
                        "                                        to one interrupt\n" +
                        "Workqueue      worker thread    Yes     general work, or\n" +
                        "                                        needs a delay\n" +
                        "BH workqueue   softirq context  No      short and urgent\n" +
                        "(WQ_BH, 6.9+)\n" +
                        "Tasklet        softirq context  No      old code only\n" +
                        "Softirq        softirq context  No      not for drivers"
                    )
                    BodyText(
                        "For a new driver, start with a threaded IRQ or a workqueue. Both may sleep, which makes the code " +
                        "simpler. New softirqs can't be added by a module. Tasklets still exist in 7.4, but the kernel " +
                        "marks them as deprecated."
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    BodyText("Threaded IRQ — the kernel creates the thread for you:")
                    CodeBlock(
                        "/* top half: returns IRQ_WAKE_THREAD */\n" +
                        "irqreturn_t my_top(int irq, void *dev_id) {\n" +
                        "    struct my_dev *dev = dev_id;\n" +
                        "    u32 status = readl(dev->base + STATUS_REG);\n" +
                        "\n" +
                        "    if (!(status & MY_EVENTS))\n" +
                        "        return IRQ_NONE;\n" +
                        "    writel(status, dev->base + STATUS_REG);\n" +
                        "    atomic_or(status, &dev->events);\n" +
                        "    return IRQ_WAKE_THREAD;\n" +
                        "}\n" +
                        "\n" +
                        "/* bottom half: a kernel thread, may sleep */\n" +
                        "irqreturn_t my_thread(int irq, void *dev_id) {\n" +
                        "    struct my_dev *dev = dev_id;\n" +
                        "\n" +
                        "    handle_events(dev, atomic_xchg(&dev->events, 0));\n" +
                        "    return IRQ_HANDLED;\n" +
                        "}\n" +
                        "\n" +
                        "err = request_threaded_irq(irq, my_top, my_thread,\n" +
                        "                           0, \"my_device\", dev);"
                    )
                    BodyText(
                        "A word about names: in functions such as spin_lock_bh() and local_bh_disable(), BH means bottom " +
                        "half, but only the softirq kind (softirqs, tasklets, timers, BH workqueues). They don't stop " +
                        "ordinary workqueues or IRQ threads."
                    )
                }
            }

            item {
                SectionCard(title = "When Is the Interrupt Unmasked?") {
                    BodyText(
                        "Is it only at the end of the bottom half? Usually not. Normally new interrupts can arrive while the " +
                        "bottom half is still running. The word \"masked\" can mean three different things:"
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    BodyText("1. All interrupts on this CPU")
                    BodyText(
                        "The CPU turns them off when the top half starts, and they are on again after it returns. The " +
                        "bottom half runs with interrupts on. You don't do anything."
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    BodyText("2. This interrupt line, in the interrupt controller")
                    BodyText(
                        "The kernel handles this too. A level interrupt is typically masked before the top half and unmasked " +
                        "right after it. An edge interrupt normally isn't masked at all, only acknowledged."
                    )
                    BodyText(
                        "The exception is IRQF_ONESHOT with a threaded IRQ. Then the line stays masked until the thread, " +
                        "the bottom half, has finished. The kernel unmasks it for you."
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    BodyText("3. The interrupt switch inside the device")
                    BodyText(
                        "Many devices have a register that turns their interrupts on and off. If YOUR top half turned it off, " +
                        "YOU must turn it on again, usually at the end of the bottom half. Network drivers work this way (NAPI)."
                    )
                    CodeBlock(
                        "               top half    bottom half\n" +
                        "               |-------|   |------------------|\n" +
                        "1. CPU          off         on\n" +
                        "2. Line, level  masked      open\n" +
                        "   with ONESHOT masked      masked            ^ open\n" +
                        "3. Device       you: off    off               ^ you: on"
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    BodyText("Why IRQF_ONESHOT exists:")
                    BodyText(
                        "A level interrupt stays active until the device is told to stop. If the device is on an I2C bus, the top " +
                        "half can't do that, because I2C sleeps. Only the thread can. If the line were opened after the top half, " +
                        "the same interrupt would fire again at once, forever, and the thread would never get to run. This is " +
                        "called an interrupt storm."
                    )
                    CodeBlock(
                        "/* no top half of our own: everything in the thread */\n" +
                        "err = request_threaded_irq(client->irq, NULL, my_thread,\n" +
                        "                           IRQF_ONESHOT, \"my_i2c\", dev);"
                    )
                    BodyText("With NULL as the top half, IRQF_ONESHOT is normally required. Without it the request fails.")
                    Spacer(modifier = Modifier.height(8.dp))
                    BodyText("Turning the device's interrupt off yourself:")
                    CodeBlock(
                        "/* top half */\n" +
                        "writel(0, dev->base + IRQ_ENABLE);\n" +
                        "schedule_work(&dev->work);\n" +
                        "return IRQ_HANDLED;\n" +
                        "\n" +
                        "/* bottom half */\n" +
                        "again:\n" +
                        "process_everything(dev);\n" +
                        "writel(MY_EVENTS, dev->base + IRQ_ENABLE);\n" +
                        "/* did something arrive just before we enabled? */\n" +
                        "if (more_work(dev)) {\n" +
                        "    writel(0, dev->base + IRQ_ENABLE);\n" +
                        "    goto again;\n" +
                        "}"
                    )
                    BodyText(
                        "The last check matters. On some devices, an event that arrives while the interrupt is off doesn't raise " +
                        "an interrupt later, and it would wait until the next one."
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    BodyText(
                        "Another way is disable_irq_nosync(irq) in the top half and enable_irq(irq) at the end of the bottom half. " +
                        "The calls are counted, so each disable needs exactly one enable. On a shared line this also blocks the " +
                        "other devices, so avoid it there."
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    BodyText(
                        "The consequence: when nothing is masked during the bottom half, the top half can run again in the " +
                        "middle of it. Protect the data they share. The examples above use atomic_or() and atomic_xchg() for this."
                    )
                }
            }

            item {
                SectionCard(title = "Why Defer Work?") {
                    BodyText(
                        "Interrupt handlers run in interrupt context and must finish in microseconds. They cannot sleep, " +
                        "cannot acquire regular mutexes, and block the same IRQ line on all CPUs while executing."
                    )
                    BodyText(
                        "Often an interrupt just signals that something happened, but the actual processing takes more " +
                        "time or needs to block. Deferred mechanisms let you finish the slow part later, in a more " +
                        "permissive context, after the interrupt has been acknowledged."
                    )
                }
            }

            item {
                SectionCard(title = "Softirqs") {
                    BodyText(
                        "The lowest-level deferred mechanism. Softirqs are statically defined at compile time — you " +
                        "cannot add new ones without patching the kernel. The fixed set includes: HI, TIMER, NET_TX, " +
                        "NET_RX, BLOCK, IRQ_POLL, TASKLET, SCHED, HRTIMER, RCU."
                    )
                    BodyText(
                        "Context: softirq context (a form of interrupt context).\n" +
                        "  • Cannot sleep\n" +
                        "  • No user-space access\n" +
                        "  • May run concurrently on multiple CPUs — must use spinlocks for shared data\n" +
                        "  • Processed when an interrupt handler returns, or by the ksoftirqd kernel thread"
                    )
                    CodeBlock(
                        "/* Rarely used directly in drivers — shown for completeness */\n" +
                        "open_softirq(MY_SOFTIRQ, my_softirq_handler); /* register */\n" +
                        "raise_softirq(MY_SOFTIRQ);                    /* schedule */"
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    BodyText("__do_softirq() — budget and limits:")
                    BodyText(
                        "When an IRQ handler returns, the kernel calls __do_softirq() inline on the same CPU " +
                        "to drain pending softirqs. To prevent softirq processing from starving user-space " +
                        "processes, __do_softirq() enforces two hard limits:"
                    )
                    CodeBlock(
                        "#define MAX_SOFTIRQ_RESTART  10               /* max loop iterations   */\n" +
                        "#define MAX_SOFTIRQ_TIME     msecs_to_jiffies(2)  /* ~2 ms time budget */\n" +
                        "\n" +
                        "/* __do_softirq() loop (simplified): */\n" +
                        "restart = 0;\n" +
                        "end = jiffies + MAX_SOFTIRQ_TIME;\n" +
                        "do {\n" +
                        "    pending = local_softirq_pending();\n" +
                        "    handle_softirqs(pending);\n" +
                        "    restart++;\n" +
                        "} while (local_softirq_pending() &&\n" +
                        "         restart < MAX_SOFTIRQ_RESTART &&\n" +
                        "         !need_resched() &&\n" +
                        "         time_before(jiffies, end));\n" +
                        "\n" +
                        "if (local_softirq_pending())\n" +
                        "    wakeup_softirqd();  /* hand off remaining work to ksoftirqd */"
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    BodyText(
                        "When the restart count hits 10, the 2 ms budget expires, or the scheduler flags a " +
                        "higher-priority task (need_resched()), __do_softirq() stops inline and wakes ksoftirqd " +
                        "to handle the remaining pending softirqs. This prevents softirq storms (e.g. a network " +
                        "flood) from monopolizing the CPU indefinitely."
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    BodyText("ksoftirqd — the softirq kernel thread:")
                    BodyText(
                        "ksoftirqd/N is a per-CPU kernel thread — one dedicated thread per CPU, not a shared " +
                        "pool. Each thread is pinned to its own CPU and named ksoftirqd/0, ksoftirqd/1, etc."
                    )
                    CodeBlock(
                        "/* ksoftirqd thread function (simplified): */\n" +
                        "static int ksoftirqd_fn(void *data)\n" +
                        "{\n" +
                        "    while (!kthread_should_stop()) {\n" +
                        "        if (!local_softirq_pending()) {\n" +
                        "            schedule();   /* nothing pending — sleep */\n" +
                        "            continue;\n" +
                        "        }\n" +
                        "        /* Call the same function used in the inline path: */\n" +
                        "        __do_softirq();\n" +
                        "    }\n" +
                        "    return 0;\n" +
                        "}"
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    CodeBlock(
                        "Scheduling class:  SCHED_NORMAL (competes with normal user processes)\n" +
                        "Context:           process context — the thread itself can be preempted\n" +
                        "                   and scheduled out between runs\n" +
                        "Handlers:          still run in softirq context inside __do_softirq();\n" +
                        "                   cannot sleep during handler execution\n" +
                        "CPU binding:       pinned — ksoftirqd/0 only runs on CPU 0\n" +
                        "\n" +
                        "Wake-up triggers:\n" +
                        "  • __do_softirq() hits restart/time limit → wakeup_softirqd()\n" +
                        "  • raise_softirq() called from process context (not in interrupt)\n" +
                        "  • Softirq pending when returning from IRQ with need_resched set"
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    BodyText(
                        "The design goal: softirqs do high-throughput low-latency work inline after IRQs. " +
                        "ksoftirqd is a safety valve — it ensures that a burst of softirq activity cannot " +
                        "monopolize the CPU indefinitely, since ksoftirqd can be preempted by user-space " +
                        "processes running at the same or higher scheduling priority."
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    BodyText("Interrupt state during softirq and tasklet execution:")
                    BodyText(
                        "IRQ handlers run with local interrupts disabled — the CPU automatically masks " +
                        "interrupt delivery when it enters the handler. No other hardware IRQ can preempt it."
                    )
                    BodyText(
                        "Softirqs and tasklets run with interrupts re-enabled. They are still in atomic " +
                        "context (preemption disabled, cannot sleep), but hardware interrupts CAN fire " +
                        "and will preempt the softirq/tasklet mid-execution."
                    )
                    BodyText(
                        "Consequence: if data is shared between an IRQ handler and a softirq/tasklet, " +
                        "the softirq/tasklet must use spin_lock_irqsave(). A plain spin_lock() only " +
                        "disables preemption — it does not prevent the IRQ handler from firing on the " +
                        "same CPU and deadlocking on the already-held lock."
                    )
                    BodyText(
                        "Workqueues differ: they run in full process context with both interrupts and " +
                        "preemption enabled, and may run on any CPU."
                    )
                    CodeBlock(
                        "/* Data shared between IRQ handler and a tasklet */\n" +
                        "DEFINE_SPINLOCK(shared_lock);\n" +
                        "\n" +
                        "/* IRQ handler — interrupts already disabled by the CPU */\n" +
                        "irqreturn_t my_irq_handler(int irq, void *dev_id) {\n" +
                        "    spin_lock(&shared_lock);     /* plain lock OK — IRQs already off */\n" +
                        "    shared_data->rx_count++;\n" +
                        "    spin_unlock(&shared_lock);\n" +
                        "    tasklet_schedule(&my_tasklet);\n" +
                        "    return IRQ_HANDLED;\n" +
                        "}\n" +
                        "\n" +
                        "/* Tasklet — runs with interrupts ENABLED */\n" +
                        "void my_tasklet_fn(struct tasklet_struct *t) {\n" +
                        "    unsigned long flags;\n" +
                        "    /* IRQ handler can fire here — must use irqsave */\n" +
                        "    spin_lock_irqsave(&shared_lock, flags);\n" +
                        "    process(shared_data->rx_count);\n" +
                        "    spin_unlock_irqrestore(&shared_lock, flags);\n" +
                        "}"
                    )
                }
            }

            item {
                SectionCard(title = "Tasklets") {
                    BodyText(
                        "Tasklets are built on top of softirqs (TASKLET_SOFTIRQ / HI_SOFTIRQ) but can be defined " +
                        "dynamically by any driver. They are the traditional choice for simple deferred work in older drivers."
                    )
                    BodyText(
                        "Context: softirq context.\n" +
                        "  • Cannot sleep\n" +
                        "  • Atomic context — no mutexes, no blocking\n" +
                        "  • Serialized: only one instance of a given tasklet runs at a time\n" +
                        "  • Always runs on the CPU that scheduled it\n" +
                        "  • Note: tasklets are deprecated since Linux 5.17; prefer workqueues in new code"
                    )
                    CodeBlock(
                        "#include <linux/interrupt.h>\n" +
                        "\n" +
                        "void my_tasklet_fn(struct tasklet_struct *t) {\n" +
                        "    /* do work — no sleeping */\n" +
                        "}\n" +
                        "\n" +
                        "struct tasklet_struct my_tasklet;\n" +
                        "\n" +
                        "/* Static init: */\n" +
                        "DECLARE_TASKLET(my_tasklet, my_tasklet_fn);\n" +
                        "\n" +
                        "/* Dynamic init: */\n" +
                        "tasklet_setup(&my_tasklet, my_tasklet_fn);\n" +
                        "\n" +
                        "/* Schedule from IRQ handler: */\n" +
                        "tasklet_schedule(&my_tasklet);\n" +
                        "\n" +
                        "/* Cleanup (waits for running instance): */\n" +
                        "tasklet_kill(&my_tasklet);"
                    )
                }
            }

            item {
                SectionCard(title = "Workqueues") {
                    BodyText(
                        "The modern, recommended mechanism for deferred work. Work items run inside kernel threads " +
                        "(worker threads), which means process context — the full power of the kernel is available."
                    )
                    BodyText(
                        "Context: process context (kernel thread).\n" +
                        "  • CAN sleep — msleep(), wait_event(), mutex_lock() all valid\n" +
                        "  • Not in interrupt context — no atomic constraints\n" +
                        "  • Use the shared system_percpu_wq (schedule_work) for most cases; create a custom queue only when you need " +
                        "    ordering guarantees or a dedicated thread"
                    )
                    CodeBlock(
                        "#include <linux/workqueue.h>\n" +
                        "\n" +
                        "struct work_struct my_work;\n" +
                        "\n" +
                        "void my_work_fn(struct work_struct *w) {\n" +
                        "    /* can sleep here */\n" +
                        "}\n" +
                        "\n" +
                        "INIT_WORK(&my_work, my_work_fn);\n" +
                        "schedule_work(&my_work);       /* shared queue */\n" +
                        "flush_work(&my_work);          /* wait for completion */\n" +
                        "cancel_work_sync(&my_work);    /* cancel + wait */"
                    )
                    BodyText(
                        "Older code and books call the shared queue system_wq. The name still exists in 7.4, but it is marked " +
                        "for removal, and system_percpu_wq is the new name. schedule_work() uses the right one."
                    )
                    BodyText("Delayed workqueue — run after a timer expires:")
                    CodeBlock(
                        "struct delayed_work my_dwork;\n" +
                        "INIT_DELAYED_WORK(&my_dwork, my_work_fn);\n" +
                        "schedule_delayed_work(&my_dwork, msecs_to_jiffies(100));\n" +
                        "cancel_delayed_work_sync(&my_dwork);"
                    )
                    BodyText("Custom workqueue (for dedicated threads or strict ordering):")
                    CodeBlock(
                        "struct workqueue_struct *wq =\n" +
                        "    alloc_workqueue(\"my_wq\", WQ_UNBOUND, 0);\n" +
                        "queue_work(wq, &my_work);\n" +
                        "/* ... */\n" +
                        "destroy_workqueue(wq);"
                    )
                }
            }

            item {
                SectionCard(title = "Kernel Threads") {
                    BodyText(
                        "Full kernel threads for continuous background work — polling a device, draining a queue, " +
                        "or any task that runs indefinitely rather than being scheduled once."
                    )
                    BodyText(
                        "Context: process context.\n" +
                        "  • CAN sleep — full blocking I/O, waits, and all synchronization primitives available\n" +
                        "  • kthread_should_stop() must be checked periodically to allow clean shutdown"
                    )
                    CodeBlock(
                        "#include <linux/kthread.h>\n" +
                        "\n" +
                        "static int my_thread_fn(void *data) {\n" +
                        "    while (!kthread_should_stop()) {\n" +
                        "        /* do work */\n" +
                        "        msleep(100);\n" +
                        "    }\n" +
                        "    return 0;\n" +
                        "}\n" +
                        "\n" +
                        "/* Start (returns task_struct* or ERR_PTR): */\n" +
                        "struct task_struct *task =\n" +
                        "    kthread_run(my_thread_fn, NULL, \"my_kthread\");\n" +
                        "\n" +
                        "/* Stop (sets stop flag, waits for return): */\n" +
                        "kthread_stop(task);"
                    )
                }
            }

            item {
                SectionCard(title = "Comparison") {
                    CodeBlock(
                        "Mechanism   Context     Sleep?  Atomic?  Notes\n" +
                        "──────────────────────────────────────────────────────\n" +
                        "softirq     interrupt   No      Yes      Fixed set; concurrent on SMP\n" +
                        "tasklet     interrupt   No      Yes      Deprecated; serialized per tasklet\n" +
                        "BH workq.   interrupt   No      Yes      WQ_BH, 6.9+; replaces tasklets\n" +
                        "thread IRQ  process     Yes     No       Good default for a device IRQ\n" +
                        "workqueue   process     Yes     No       Preferred for general work\n" +
                        "kthread     process     Yes     No       For continuous background tasks"
                    )
                }
            }

            item { Spacer(modifier = Modifier.height(24.dp)) }
        }
    }
}
