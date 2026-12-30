package com.example.linuxapp.screens.kernel

import androidx.compose.runtime.Composable

private const val TPMON_SOURCE = """// SPDX-License-Identifier: GPL-2.0
/* tpmon.c - find the fork and exec tracepoints by name
 * and write a line to the kernel log for each event */

/* pr_info() puts this in front of every message */
#define pr_fmt(fmt) "tpmon: " fmt

#include <linux/binfmts.h>
#include <linux/module.h>
#include <linux/printk.h>
#include <linux/sched.h>
#include <linux/string.h>
#include <linux/tracepoint.h>

static struct tracepoint *tp_fork;
static struct tracepoint *tp_exec;

/* ---------- The callbacks ---------- */

/* Option 1: printk. We write the level and the prefix. */
static void on_fork(void *data, struct task_struct *parent,
                    struct task_struct *child)
{
    printk(KERN_INFO "tpmon: fork: %s (%d) created %d\n",
           parent->comm, parent->pid, child->pid);
}

/* Option 2: pr_info. The level and prefix are automatic. */
static void on_exec(void *data, struct task_struct *p,
                    pid_t old_pid, struct linux_binprm *bprm)
{
    pr_info("exec: %d now runs %s\n",
            p->pid, bprm->filename);
}

/* ---------- Search by name ---------- */

/* Called once for every tracepoint in the kernel */
static void find_tracepoint(struct tracepoint *tp,
                            void *priv)
{
    if (!strcmp(tp->name, "sched_process_fork"))
        tp_fork = tp;
    else if (!strcmp(tp->name, "sched_process_exec"))
        tp_exec = tp;
}

/* ---------- Load and unload ---------- */

static int __init tpmon_init(void)
{
    int err;

    for_each_kernel_tracepoint(find_tracepoint, NULL);
    if (!tp_fork || !tp_exec) {
        pr_err("not found:%s%s\n",
               tp_fork ? "" : " sched_process_fork",
               tp_exec ? "" : " sched_process_exec");
        return -ENOENT;
    }

    err = tracepoint_probe_register(tp_fork, on_fork, NULL);
    if (err)
        return err;

    err = tracepoint_probe_register(tp_exec, on_exec, NULL);
    if (err) {
        /* Undo the first one before we fail */
        tracepoint_probe_unregister(tp_fork, on_fork, NULL);
        tracepoint_synchronize_unregister();
        return err;
    }

    pr_info("loaded\n");
    return 0;
}

static void __exit tpmon_exit(void)
{
    tracepoint_probe_unregister(tp_exec, on_exec, NULL);
    tracepoint_probe_unregister(tp_fork, on_fork, NULL);

    /* Wait until no CPU is still inside a callback */
    tracepoint_synchronize_unregister();
    pr_info("unloaded\n");
}

module_init(tpmon_init);
module_exit(tpmon_exit);
MODULE_LICENSE("GPL");
MODULE_DESCRIPTION("Log fork and exec with tracepoints");"""

private const val TPMON_MAKEFILE = """# Makefile (indent the recipe lines with a TAB)
obj-m := tpmon.o

KDIR ?= /lib/modules/$(shell uname -r)/build

all:
	$(MAKE) -C $(KDIR) M=$(CURDIR) modules

clean:
	$(MAKE) -C $(KDIR) M=$(CURDIR) clean"""

@Composable
fun ExampleTracepointScreen(onBack: () -> Unit) {
    ModuleExampleScaffold(title = "Tracepoint Monitor", onBack = onBack) {
        item {
            SectionCard(title = "What This Module Does") {
                BodyText("It writes a line to the kernel log whenever a process is created (fork) and whenever a process starts a program (execve).\n\n• Loading: it searches for the two tracepoints by name. If both exist, it registers a callback on each.\n• Running: the callbacks print. One uses printk and the other uses pr_info, to show both.\n• Unloading: it unregisters both.\n\nThe kernel functions were checked against the Linux 7.4 source, but the module has not been compiled or run.")
            }
        }
        item {
            SectionCard(title = "tpmon.c") {
                CodeBlock(TPMON_SOURCE)
            }
        }
        item {
            SectionCard(title = "printk or pr_info?") {
                CodeBlock(
                    """printk(KERN_INFO "tpmon: loaded\n");

/* the same line, with pr_fmt defined as above */
pr_info("loaded\n");"""
                )
                BodyText("Both write to the same log, and dmesg shows both. pr_info() is a short form of printk(KERN_INFO ...), and it also adds the text from pr_fmt.\n\nThat is why the printk line must contain \"tpmon: \" and the pr_info line must not.\n\nIn new code pr_info() is preferred. pr_err() and pr_warn() work the same way for the other levels.\n\npr_fmt must be defined before the first #include. Otherwise the kernel's own empty definition is used.")
            }
        }
        item {
            SectionCard(title = "How It Works") {
                BodyText("for_each_kernel_tracepoint — goes over all the tracepoints built into the kernel and calls our function for each. We compare the name and keep the pointer.")
                BodyText("\ntracepoint_probe_register — adds our callback. From this moment it can be called on any CPU, even before init has finished.")
                BodyText("\nThe callbacks — the first argument is our own pointer from the registration, here NULL. The others are defined by the tracepoint. The compiler can't check them, so compare them with include/trace/events/sched.h.")
                BodyText("\nIf the second registration fails — the first callback is already active. We must remove it before returning the error, because the module's code is about to disappear.")
            }
        }
        item {
            SectionCard(title = "Why Search by Name?") {
                BodyText("The kernel has a simpler function, register_trace_sched_process_fork(). It works only inside the kernel itself, because these two tracepoints aren't exported to modules. A module that calls it doesn't build.\n\nThe search by name gets around this. It needs MODULE_LICENSE(\"GPL\").")
            }
        }
        item {
            SectionCard(title = "Why Wait When Unloading?") {
                BodyText("After unregistering, no new call starts. But another CPU may be in the middle of our callback at that moment. If the module were removed now, that CPU would run code that no longer exists, and the kernel would crash.\n\ntracepoint_synchronize_unregister() waits until all such calls have ended. One call is enough for both callbacks.")
            }
        }
        item {
            SectionCard(title = "Compile And Build") {
                BodyText("Put tpmon.c and this Makefile in one folder, then run make. See Example Char Device In C for installing the kernel headers.")
                CodeBlock(TPMON_MAKEFILE)
            }
        }
        item {
            SectionCard(title = "Load And Watch With dmesg") {
                CodeBlock(
                    """# Terminal 1: follow the log
sudo dmesg -w | grep tpmon

# Terminal 2
sudo insmod tpmon.ko
ls
sudo rmmod tpmon

# Terminal 1 (the numbers will differ):
# tpmon: loaded
# tpmon: fork: bash (4870) created 5123
# tpmon: exec: 5123 now runs /usr/bin/ls
# ...
# tpmon: unloaded"""
                )
                BodyText("You can see how a shell works: bash first creates a copy of itself, and the copy then becomes ls.\n\nOther programs appear in between, including sudo and rmmod.")
            }
        }
        item {
            SectionCard(title = "Good To Know") {
                BodyText("• The fork tracepoint also fires for new threads. It is a thread if child->pid is different from child->tgid.\n\n• The exec tracepoint fires only when execve succeeded. Failed attempts aren't shown.\n\n• The callback runs inside the process that called fork or execve, and that process waits for it. Keep it short and never sleep in it.\n\n• On a busy computer this prints a lot. Use pr_info_ratelimited(), which drops messages when there are too many.\n\n• The kernel must be built with CONFIG_TRACEPOINTS. All common distributions enable it.\n\nThe Tracepoints screen explains the details and has a larger example, which also reports exits and signals.")
            }
        }
    }
}
