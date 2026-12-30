package com.example.linuxapp.screens.kernel

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

private val TRACEPOINT_TABS = listOf(
    SectionTab("What They Are") { tracepointBasicsTab() },
    SectionTab("Registering") { tracepointRegisterTab() },
    SectionTab("Examples") { tracepointExamplesTab() },
    SectionTab("Callback Context") { tracepointContextTab() },
    SectionTab("Unregistering") { tracepointUnregisterTab() },
    SectionTab("Process Lifecycle") { tracepointLifecycleTab() },
    SectionTab("Defining Your Own") { tracepointDefineTab() },
    SectionTab("Caveats") { tracepointCaveatsTab() }
)

@Composable
fun TracepointsScreen(onBack: () -> Unit) {
    TabbedSectionScreen(title = "Tracepoints", onBack = onBack, tabs = TRACEPOINT_TABS)
}

private fun LazyListScope.tracepointBasicsTab() {
    item {
        SectionCard(title = "What Are Tracepoints?") {
            BodyText("A tracepoint is a STATIC hook that kernel developers place at an interesting spot in the source code, such as \"a process was forked\", \"a block request was issued\" or \"a packet was received\". It is compiled into the kernel and looks like an ordinary function call:")
            CodeBlock(
                """/* kernel/fork.c (simplified) */
trace_sched_process_fork(current, p);"""
            )
            BodyText("When nobody is attached, the call costs almost nothing. It sits behind a static key (jump label): the hook is a NOP instruction that the kernel patches into a jump only when a probe is registered.")
            Spacer(modifier = Modifier.height(8.dp))
            BodyText("When a probe IS attached, every registered probe function is called with the tracepoint's typed arguments (real C pointers such as struct task_struct *).")
            Spacer(modifier = Modifier.height(8.dp))
            CodeBlock(
                """                 tracepoints              kprobes
Placement        static, in source        dynamic, any instruction
Stability        fairly stable names      breaks when functions are
                 + typed arguments        renamed or inlined
Overhead (off)   ~0 (NOP)                 0 (nothing inserted)
Overhead (on)    direct function call     breakpoint / ftrace trampoline
Arguments        typed, documented        raw registers
Coverage         only where devs put them almost anywhere"""
            )
            BodyText("Users of tracepoints: ftrace (tracefs), perf, eBPF / bpftrace, LTTng, and kernel modules that register their own probe functions.")
        }
    }
    item {
        SectionCard(title = "Where Do Tracepoints Live?") {
            BodyText("Definitions: include/trace/events/*.h (sched.h, signal.h, task.h, block.h, net.h, syscalls.h ...), grouped by subsystem (TRACE_SYSTEM).")
            Spacer(modifier = Modifier.height(8.dp))
            BodyText("Run-time list (tracefs):")
            CodeBlock(
                """# ls /sys/kernel/tracing/events/
block  irq  kmem  net  oom  sched  signal  syscalls  task ...

# ls /sys/kernel/tracing/events/sched/ | grep process
sched_process_exec  sched_process_exit  sched_process_fork
sched_process_free  sched_process_wait  ...

# cat /sys/kernel/tracing/events/sched/sched_process_fork/format
    field:char parent_comm[16]; ...
    field:pid_t parent_pid; ...
    field:char child_comm[16]; ...
    field:pid_t child_pid; ..."""
            )
            BodyText("Using them from user space, without writing a module:")
            CodeBlock(
                """# ftrace
cd /sys/kernel/tracing
echo 1 > events/sched/sched_process_fork/enable
echo 1 > events/sched/sched_process_exit/enable
cat trace_pipe
echo 0 > events/sched/enable

# perf
perf list 'sched:*'
perf record -e sched:sched_process_exec -a -- sleep 10

# bpftrace
bpftrace -l 'tracepoint:sched:*'
bpftrace -e 'tracepoint:sched:sched_process_exec
             { printf("%d exec %s\n", pid, str(args->filename)); }'"""
            )
        }
    }
}

private fun LazyListScope.tracepointRegisterTab() {
    item {
        SectionCard(title = "Registering a Probe from a Module") {
            BodyText("A probe is a function whose first parameter is void *data (your private pointer), followed by the tracepoint's TP_PROTO arguments:")
            CodeBlock(
                """/* include/trace/events/sched.h */
TRACE_EVENT(sched_process_fork,
    TP_PROTO(struct task_struct *parent, struct task_struct *child),
    ...

/* your probe: */
static void my_fork_probe(void *data,
                          struct task_struct *parent,
                          struct task_struct *child);"""
            )
            BodyText("Method 1: exported tracepoints. If the tracepoint is exported to modules with EXPORT_TRACEPOINT_SYMBOL_GPL(name), include its header and use the generated helpers:")
            CodeBlock(
                """#include <trace/events/foo.h>

ret = register_trace_foo(my_probe, my_data);    /* 0 on success */
...
unregister_trace_foo(my_probe, my_data);"""
            )
            BodyText("Method 2: non-exported tracepoints. Most core tracepoints (sched_*, signal_*, task_*) are NOT exported, so register_trace_sched_process_fork() would fail to link in a module. Instead, look the tracepoint up by name and use the generic API, which is exported (GPL):")
            CodeBlock(
                """#include <linux/tracepoint.h>

void for_each_kernel_tracepoint(
        void (*fct)(struct tracepoint *tp, void *priv), void *priv);

int tracepoint_probe_register(struct tracepoint *tp,
                              void *probe, void *data);
int tracepoint_probe_unregister(struct tracepoint *tp,
                                void *probe, void *data);"""
            )
            BodyText("for_each_kernel_tracepoint() iterates over the built-in kernel tracepoints (not the ones defined in modules). Compare tp->name to find the one you want.")
        }
    }
}

private fun LazyListScope.tracepointUnregisterTab() {
    item {
        SectionCard(title = "Deregistering Safely") {
            BodyText("Unregistering removes your probe from the tracepoint's probe array, but another CPU may be running your probe at that exact moment. Tracepoint probe arrays are protected by RCU-style mechanisms (readers call the probes without taking any lock), so you must wait before your code disappears:")
            CodeBlock(
                """static void __exit my_exit(void)
{
    tracepoint_probe_unregister(tp, my_probe, NULL);
    /* ... unregister all other probes ... */

    tracepoint_synchronize_unregister();   /* REQUIRED */
    /* now no CPU can still be inside my_probe, so it is
       safe to free 'data' and let the module unload */
}"""
            )
            BodyText("tracepoint_synchronize_unregister() is a static inline in <linux/tracepoint.h>. It waits until every callback that was already running has returned. The mechanism behind it changed over time (RCU before, SRCU since 7.0), so always use this function and not synchronize_rcu(). Call it once, after ALL unregister calls. It sleeps, so call it from process context, such as module exit.")
            Spacer(modifier = Modifier.height(8.dp))
            BodyText("Also: register and unregister with the SAME (probe, data) pair, because that pair identifies the registration. Registering the same pair twice returns -EEXIST.")
        }
    }
}

private fun LazyListScope.tracepointLifecycleTab() {
    item {
        SectionCard(title = "Tracepoints for Process / Thread Start and End") {
            BodyText("Yes, the kernel has tracepoints for every stage of a task's life:")
            CodeBlock(
                """Event                 Tracepoint             Probe args (after void *data)
──────────────────────────────────────────────────────────────────────
task created          task:task_newtask      task, u64 clone_flags
fork / clone done     sched:sched_process_fork  parent, child
exec() new program    sched:sched_process_exec  p, pid_t old_pid,
                                                struct linux_binprm *bprm
task exits            sched:sched_process_exit  p, bool group_dead *
task struct freed     sched:sched_process_free  p
signal sent           signal:signal_generate  sig, info, task,
                                              group, result
signal delivered      signal:signal_deliver   sig, info, ka
OOM killer victim     oom:mark_victim         (OOM kills)"""
            )
            BodyText("* group_dead was added to sched_process_exit in Linux 6.16. On older kernels the probe is just (void *data, struct task_struct *p). Always check include/trace/events/sched.h for the kernel you build against.")
            Spacer(modifier = Modifier.height(8.dp))
            BodyText("Process vs. thread: in Linux both are tasks created by clone(), and sched_process_fork fires for both. Tell them apart with:")
            CodeBlock(
                """child->pid == child->tgid   → new PROCESS (thread-group leader)
child->pid != child->tgid   → new THREAD inside process child->tgid
(task_newtask: clone_flags & CLONE_THREAD tells the same thing)"""
            )
            BodyText("Process vs. thread on exit: sched_process_exit fires for every exiting thread. group_dead == true means this was the last live thread, so the whole process is ending.")
            Spacer(modifier = Modifier.height(8.dp))
            BodyText("\"Killed\": no single tracepoint means \"killed\". Combine these:")
            BodyText("• signal_generate with sig == SIGKILL (or SIGTERM ...) shows WHO sent it (current) and to WHOM (task).")
            BodyText("• In sched_process_exit, p->exit_code holds the wait-status: (exit_code & 0x7f) is the terminating signal number (0 for a normal exit), and (exit_code >> 8) & 0xff is the exit status.")
            BodyText("• oom:mark_victim fires when the OOM killer selects a process.")
        }
    }
    item {
        SectionCard(title = "Example — Process/Thread Lifecycle Monitor Module") {
            CodeBlock(
                """// SPDX-License-Identifier: GPL-2.0
#include <linux/module.h>
#include <linux/tracepoint.h>
#include <linux/sched.h>
#include <linux/binfmts.h>     /* struct linux_binprm */
#include <linux/signal.h>

/* ---------- probes ---------- */

static void probe_fork(void *data, struct task_struct *parent,
                       struct task_struct *child)
{
    if (child->pid == child->tgid)
        pr_info("lifemon: NEW PROCESS pid=%d parent=%d (%s)\n",
                child->pid, parent->pid, parent->comm);
    else
        pr_info("lifemon: NEW THREAD tid=%d in process %d\n",
                child->pid, child->tgid);
    /* child->comm is still the parent's name until exec() */
}

static void probe_exec(void *data, struct task_struct *p,
                       pid_t old_pid, struct linux_binprm *bprm)
{
    pr_info("lifemon: EXEC pid=%d file=%s\n", p->pid, bprm->filename);
}

/* Linux >= 6.16 signature; older kernels: drop 'group_dead' */
static void probe_exit(void *data, struct task_struct *p,
                       bool group_dead)
{
    int sig = p->exit_code & 0x7f;

    if (!group_dead) {
        pr_info("lifemon: THREAD EXIT tid=%d\n", p->pid);
        return;
    }
    if (sig)
        pr_info("lifemon: PROCESS %d (%s) KILLED by signal %d\n",
                p->tgid, p->comm, sig);
    else
        pr_info("lifemon: PROCESS %d (%s) exited, status %d\n",
                p->tgid, p->comm, (p->exit_code >> 8) & 0xff);
}

static void probe_signal(void *data, int sig, struct kernel_siginfo *info,
                         struct task_struct *task, int group, int result)
{
    if (sig == SIGKILL)
        pr_info("lifemon: SIGKILL %d (%s) -> %d (%s)\n",
                current->pid, current->comm, task->pid, task->comm);
}

/* ---------- lookup + register ---------- */

struct tp_hook {
    const char        *name;
    void              *probe;
    struct tracepoint *tp;
    bool               registered;
};

static struct tp_hook hooks[] = {
    { .name = "sched_process_fork", .probe = probe_fork   },
    { .name = "sched_process_exec", .probe = probe_exec   },
    { .name = "sched_process_exit", .probe = probe_exit   },
    { .name = "signal_generate",    .probe = probe_signal },
};

static void find_tp(struct tracepoint *tp, void *priv)
{
    int i;

    for (i = 0; i < ARRAY_SIZE(hooks); i++)
        if (!strcmp(tp->name, hooks[i].name))
            hooks[i].tp = tp;
}

static void unregister_all(void)
{
    int i;

    for (i = 0; i < ARRAY_SIZE(hooks); i++)
        if (hooks[i].registered)
            tracepoint_probe_unregister(hooks[i].tp,
                                        hooks[i].probe, NULL);
    tracepoint_synchronize_unregister();
}

static int __init lifemon_init(void)
{
    int i, ret;

    for_each_kernel_tracepoint(find_tp, NULL);

    for (i = 0; i < ARRAY_SIZE(hooks); i++) {
        if (!hooks[i].tp) {
            pr_err("lifemon: tracepoint %s not found\n", hooks[i].name);
            ret = -ENOENT;
            goto fail;
        }
        ret = tracepoint_probe_register(hooks[i].tp,
                                        hooks[i].probe, NULL);
        if (ret)
            goto fail;
        hooks[i].registered = true;
    }
    pr_info("lifemon: loaded\n");
    return 0;
fail:
    unregister_all();
    return ret;
}

static void __exit lifemon_exit(void)
{
    unregister_all();
    pr_info("lifemon: unloaded\n");
}

module_init(lifemon_init);
module_exit(lifemon_exit);
MODULE_LICENSE("GPL");   /* the tracepoint API is EXPORT_SYMBOL_GPL */"""
            )
            BodyText("Try it:")
            CodeBlock(
                """sudo insmod lifemon.ko
sleep 100 &  kill -9 %1
sudo dmesg | grep lifemon
lifemon: NEW PROCESS pid=5123 parent=4870 (bash)
lifemon: EXEC pid=5123 file=/usr/bin/sleep
lifemon: SIGKILL 4870 (bash) -> 5123 (sleep)
lifemon: PROCESS 5123 (sleep) KILLED by signal 9
sudo rmmod lifemon"""
            )
            BodyText("The probe signature must match TP_PROTO exactly. The register API takes a void *, so the compiler can't check it, and a mismatch reads garbage arguments or crashes.")
        }
    }
}

private fun LazyListScope.tracepointDefineTab() {
    item {
        SectionCard(title = "Defining Your Own Tracepoint in a Module") {
            BodyText("Modules can add their own tracepoints, which then appear in tracefs, perf and bpftrace like built-in ones. Step 1 is a trace header (my_trace.h):")
            CodeBlock(
                """#undef TRACE_SYSTEM
#define TRACE_SYSTEM mymod

#if !defined(_MY_TRACE_H) || defined(TRACE_HEADER_MULTI_READ)
#define _MY_TRACE_H

#include <linux/tracepoint.h>

TRACE_EVENT(mymod_packet,
    TP_PROTO(int id, unsigned int len),       /* C prototype      */
    TP_ARGS(id, len),                         /* argument names   */
    TP_STRUCT__entry(                         /* ring-buffer record */
        __field(int,          id)
        __field(unsigned int, len)
    ),
    TP_fast_assign(                           /* fill the record  */
        __entry->id  = id;
        __entry->len = len;
    ),
    TP_printk("id=%d len=%u", __entry->id, __entry->len)
);

#endif /* _MY_TRACE_H */

/* must be outside the include guard: */
#undef TRACE_INCLUDE_PATH
#define TRACE_INCLUDE_PATH .
#undef TRACE_INCLUDE_FILE
#define TRACE_INCLUDE_FILE my_trace
#include <trace/define_trace.h>"""
            )
            BodyText("Step 2: in exactly ONE .c file, define CREATE_TRACE_POINTS before the include. That generates the tracepoint's code and data. Other files include the header without it.")
            CodeBlock(
                """/* mymod.c */
#define CREATE_TRACE_POINTS
#include "my_trace.h"

static void handle_packet(int id, unsigned int len)
{
    trace_mymod_packet(id, len);   /* ~free when disabled */
    ...
}

/* optional: let OTHER modules register_trace_mymod_packet() */
EXPORT_TRACEPOINT_SYMBOL_GPL(mymod_packet);"""
            )
            CodeBlock(
                """# Makefile — so define_trace.h finds "./my_trace.h"
obj-m += mymod.o
CFLAGS_mymod.o := -I${'$'}(src)"""
            )
            BodyText("Step 3: use it.")
            CodeBlock(
                """echo 1 > /sys/kernel/tracing/events/mymod/mymod_packet/enable
cat /sys/kernel/tracing/trace_pipe
  <idle>-0  [002] ..s1.  1234.5678: mymod_packet: id=7 len=1500

bpftrace -e 'tracepoint:mymod:mymod_packet { @bytes = sum(args->len); }'"""
            )
            BodyText("Guarding expensive argument preparation: if computing an argument is costly, wrap it in if (trace_mymod_packet_enabled()) { ... } so the work is done only when someone is listening.")
        }
    }
}

private fun LazyListScope.tracepointCaveatsTab() {
    item {
        SectionCard(title = "Caveats") {
            BodyText("• Probes run in the context of the code that hit the tracepoint, which is often atomic. Never sleep, never take a mutex, and keep probes short. Preallocate memory instead of allocating. The details, including the exception for system call tracepoints, are in the Callback Context tab.")
            BodyText("• Tracepoints are fairly stable but NOT a guaranteed ABI. Arguments do change between kernel versions (for example the 2025 group_dead addition to sched_process_exit), so check the header for every kernel you support.")
            BodyText("• The registration API is GPL-only, so your module must be MODULE_LICENSE(\"GPL\").")
            BodyText("• Probes on hot tracepoints (sched_switch, irq, net) run millions of times per second, so they add measurable overhead.")
            BodyText("• For process events from user space without a module, alternatives are eBPF (tracepoint programs), the netlink proc connector (PROC_EVENT_FORK / EXEC / EXIT), and the audit subsystem.")
        }
    }
}

private fun LazyListScope.tracepointExamplesTab() {
    item {
        SectionCard(title = "Direct Registration vs Lookup by Name") {
            BodyText("Both ways end in the same function, tracepoint_probe_register(). The difference is how you get the struct tracepoint.")
            Spacer(modifier = Modifier.height(8.dp))
            BodyText("A. Direct: only for tracepoints exported to modules. block_rq_insert is one of them:")
            CodeBlock(
                """#include <linux/blk-mq.h>
#include <trace/events/block.h>

/* TP_PROTO(struct request *rq), preceded by void *data */
static void on_rq_insert(void *data, struct request *rq)
{
    atomic64_inc((atomic64_t *)data);      /* our counter */
}

static atomic64_t inserts;

/* init */
ret = register_trace_block_rq_insert(on_rq_insert, &inserts);
if (ret)
    return ret;

/* exit */
unregister_trace_block_rq_insert(on_rq_insert, &inserts);
tracepoint_synchronize_unregister();"""
            )
            BodyText("The compiler checks the callback's type here. That is the big advantage of this way.")
            Spacer(modifier = Modifier.height(8.dp))
            BodyText("B. By name: for tracepoints that are not exported, such as fork and exec:")
            CodeBlock(
                """static struct tracepoint *tp_exec;

static void find_exec(struct tracepoint *tp, void *priv)
{
    if (!strcmp(tp->name, "sched_process_exec"))
        tp_exec = tp;
}

/* init */
for_each_kernel_tracepoint(find_exec, NULL);
if (!tp_exec)
    return -ENOENT;
ret = tracepoint_probe_register(tp_exec, on_exec, NULL);

/* exit */
tracepoint_probe_unregister(tp_exec, on_exec, NULL);
tracepoint_synchronize_unregister();"""
            )
            BodyText("The callback is passed as void *, so nobody checks its type. Compare it with TP_PROTO yourself.")
        }
    }
    item {
        SectionCard(title = "How Should the Callback Look?") {
            CodeBlock(
                """static void name(void *data, <all TP_PROTO arguments>);

fork   void f(void *data, struct task_struct *parent,
              struct task_struct *child);

exec   void f(void *data, struct task_struct *p, pid_t old_pid,
              struct linux_binprm *bprm);

any    void f(void *data, struct pt_regs *regs, long id);
syscall enter                          /* sys_enter */"""
            )
            BodyText("• It returns void. A tracepoint only observes; it can't block or change the operation.")
            BodyText("• data is the pointer you gave when registering.")
            BodyText("• The arguments are valid only during the call. To keep a task, take a reference with get_task_struct().")
        }
    }
    item {
        SectionCard(title = "Example: Watching execve") {
            BodyText("There are two moments you can watch, and they answer different questions:")
            CodeBlock(
                """execve("/bin/ls")
   |
   +-- sys_enter  (id == __NR_execve)
   |      somebody TRIES to run a program. It may still fail.
   |      The filename is a USER pointer.
   v
   ... kernel loads the new program ...
   |
   +-- sched_process_exec
          it SUCCEEDED. current is already the new program.
          bprm->filename is a KERNEL string."""
            )
            BodyText("Success only (simple, usually what you want):")
            CodeBlock(
                """#include <linux/binfmts.h>

static void on_exec(void *data, struct task_struct *p,
                    pid_t old_pid, struct linux_binprm *bprm)
{
    pr_info("exec: pid %d runs %s\n", p->pid, bprm->filename);
}"""
            )
            BodyText("Attempts too, through the raw system call tracepoint, Linux 6.13 or later:")
            CodeBlock(
                """#include <asm/syscall.h>
#include <asm/unistd.h>

static void on_sys_enter(void *data, struct pt_regs *regs, long id)
{
    unsigned long args[6];
    char name[128];
    long n;

    if (id != __NR_execve)       /* runs for EVERY system call */
        return;

    syscall_get_arguments(current, regs, args);
    n = strncpy_from_user(name, (const char __user *)args[0],
                          sizeof(name));
    if (n < 0)
        return;
    name[sizeof(name) - 1] = '\0';
    pr_info("execve attempt: pid %d %s\n", current->pid, name);
}
/* register it by name: "sys_enter" */"""
            )
            BodyText("• Also check __NR_execveat, and remember that 32-bit programs use different system call numbers.")
            BodyText("• perf and bpftrace show names such as sys_enter_execve. Those are events built on top of sys_enter. A module has to register to sys_enter and filter.")
            BodyText("• Before 6.13 preemption is disabled here, so wrap the copy: pagefault_disable(), strncpy_from_user(), pagefault_enable(). It then fails instead of sleeping when the page isn't in memory.")
        }
    }
}

private fun LazyListScope.tracepointContextTab() {
    item {
        SectionCard(title = "Short Answers") {
            BodyText("Which context? The callback is a direct function call from the place that hit the tracepoint: the same thread, the same CPU, with the same locks held. There is no separate thread for it. current is whoever triggered the event.")
            Spacer(modifier = Modifier.height(8.dp))
            BodyText("Is preemption disabled? Up to Linux 6.19, yes: the tracepoint code disables it around ordinary callbacks. Since 7.0, no: it uses an SRCU read section instead, and only the state of the calling code applies.")
            Spacer(modifier = Modifier.height(8.dp))
            BodyText("Is it atomic context? Treat it as atomic in EVERY version. Many tracepoints sit inside spinlocks or interrupt handlers. Since 7.0 the SRCU section by itself no longer forbids sleeping, but the code that hit the tracepoint usually does, and the kernel still treats ordinary tracepoints as usable from atomic context.")
            Spacer(modifier = Modifier.height(8.dp))
            BodyText("Can we sleep? No, with one exception: sys_enter and sys_exit since 6.13.")
            Spacer(modifier = Modifier.height(8.dp))
            BodyText("Can we allocate memory? Never with GFP_KERNEL. GFP_ATOMIC or GFP_NOWAIT works at many tracepoints, but not at all of them. Preallocating is the safe choice.")
        }
    }
    item {
        SectionCard(title = "What the Tracepoint Code Does Around Us") {
            CodeBlock(
                """Kernel         ordinary tracepoints    sys_enter / sys_exit
up to 6.12     preemption disabled     preemption disabled
6.13 - 6.19    preemption disabled     preemption ENABLED,
                                       may page fault
7.0 and later  SRCU read section,      the same as 6.13
               preemption not
               touched"""
            )
            BodyText("This is only what the tracepoint adds. The code around it may already have disabled interrupts or taken a lock.")
        }
    }
    item {
        SectionCard(title = "Context of Common Tracepoints") {
            CodeBlock(
                """Tracepoint           current      state at the call
sched_process_fork   the parent   process context, no spinlock
sched_process_exec   the process  process context, no spinlock
sched_process_exit   the exiting  process context, no spinlock
                     thread
signal_generate      the sender,  siglock held, IRQs off
                     or anyone *
sched_switch         the previous runqueue lock held, IRQs off
                     thread
sys_enter/sys_exit   the caller   process context, may fault

*  a signal can also be generated from an interrupt"""
            )
            BodyText("\"No spinlock\" describes the kernel's call site. Up to 6.19 preemption is still disabled inside the callback.")
        }
    }
    item {
        SectionCard(title = "What Can We Do There?") {
            BodyText("Allowed:")
            BodyText("• atomic_t, per-CPU counters, reading the arguments.")
            BodyText("• rcu_read_lock() and lookups in RCU-protected lists.")
            BodyText("• Our own lock with spin_lock_irqsave(). Under the runqueue lock use raw_spin_lock_irqsave().")
            BodyText("• irq_work_queue() to continue the work elsewhere. queue_work() too, but not under the runqueue lock.")
            Spacer(modifier = Modifier.height(8.dp))
            BodyText("Forbidden:")
            BodyText("• mutex_lock(), msleep(), wait_event(), GFP_KERNEL, vmalloc(), synchronize_rcu(), file I/O.")
            BodyText("• copy_from_user() that may fault, except in the system call tracepoints since 6.13.")
            BodyText("• Under the runqueue lock (sched_switch): anything that wakes a thread, including wake_up() and queue_work(). It needs the same lock and deadlocks.")
            BodyText("• Taking a lock that the surrounding code already holds.")
            BodyText("• Triggering the same tracepoint, for example kmalloc() in a kmem callback. It recurses.")
            BodyText("• Unregistering and then calling tracepoint_synchronize_unregister() from the callback. It would wait for itself.")
        }
    }
    item {
        SectionCard(title = "More on Allocating Memory") {
            BodyText("• fork, exec, exit: kmalloc(size, GFP_ATOMIC) with a NULL check is fine on a normal kernel.")
            BodyText("• sched_switch and others under a raw lock: don't use kmalloc at all. Its internal locks, or a wakeup of the reclaim thread, can deadlock.")
            BodyText("• PREEMPT_RT: even GFP_ATOMIC is not allowed while preemption or interrupts are really disabled, which includes every ordinary callback up to 6.19.")
            Spacer(modifier = Modifier.height(8.dp))
            BodyText("So the pattern that works everywhere is: preallocate a buffer, only copy a small record in the callback, and do the rest in a workqueue.")
        }
    }
    item {
        SectionCard(title = "Sleeping in the System Call Tracepoints") {
            BodyText("Since 6.13 a sys_enter or sys_exit callback may take a page fault, so strncpy_from_user() works normally. Even so, keep it short: every system call of every process waits for your callback, and unregistering waits for it too. Don't block on a lock or an event there.")
        }
    }
    item {
        SectionCard(title = "Example: Safe Even in sched_switch") {
            BodyText("The callback stores a small record in a preallocated queue. irq_work leaves the runqueue lock, and a workqueue does the slow part. The kernel functions were checked against the 7.4 source; the module was not compiled or run.")
            CodeBlock(
                """// SPDX-License-Identifier: GPL-2.0
#include <linux/module.h>
#include <linux/tracepoint.h>
#include <linux/sched.h>
#include <linux/kfifo.h>
#include <linux/irq_work.h>
#include <linux/workqueue.h>

static int target;                 /* which process to watch */
module_param(target, int, 0444);

struct rec {
    pid_t pid;
    int   cpu;
    char  comm[TASK_COMM_LEN];
};

static DEFINE_KFIFO(fifo, struct rec, 256);  /* preallocated */
static DEFINE_RAW_SPINLOCK(fifo_lock);       /* raw: we're under
                                                the rq lock */
static atomic_t lost = ATOMIC_INIT(0);
static struct tracepoint *tp;

/* 3. process context: may sleep, allocate, log */
static void slow_part(struct work_struct *w)
{
    struct rec r;
    unsigned long flags;
    int got;

    for (;;) {
        raw_spin_lock_irqsave(&fifo_lock, flags);
        got = kfifo_get(&fifo, &r);
        raw_spin_unlock_irqrestore(&fifo_lock, flags);
        if (!got)
            break;
        pr_info("%s (%d) runs on CPU %d\n", r.comm, r.pid, r.cpu);
    }
}
static DECLARE_WORK(work, slow_part);

/* 2. outside the runqueue lock: queue_work is safe here */
static void kick(struct irq_work *iw)
{
    schedule_work(&work);
}
static DEFINE_IRQ_WORK(iwork, kick);

/* 1. runqueue lock held, IRQs off: copy and leave */
static void on_switch(void *data, bool preempt,
                      struct task_struct *prev,
                      struct task_struct *next,
                      unsigned int prev_state)
{
    struct rec r;
    unsigned long flags;

    if (next->tgid != target)
        return;

    r.pid = next->pid;
    r.cpu = raw_smp_processor_id();
    memcpy(r.comm, next->comm, sizeof(r.comm));
    r.comm[sizeof(r.comm) - 1] = '\0';

    raw_spin_lock_irqsave(&fifo_lock, flags);
    if (!kfifo_put(&fifo, r))
        atomic_inc(&lost);         /* full: drop, never wait */
    raw_spin_unlock_irqrestore(&fifo_lock, flags);

    irq_work_queue(&iwork);
}

static void find(struct tracepoint *t, void *priv)
{
    if (!strcmp(t->name, "sched_switch"))
        tp = t;
}

static int __init sw_init(void)
{
    for_each_kernel_tracepoint(find, NULL);
    if (!tp)
        return -ENOENT;
    return tracepoint_probe_register(tp, on_switch, NULL);
}

static void __exit sw_exit(void)
{
    /* the order follows the path of the data */
    tracepoint_probe_unregister(tp, on_switch, NULL);
    tracepoint_synchronize_unregister();  /* no callback runs */
    irq_work_sync(&iwork);                /* no kick runs     */
    cancel_work_sync(&work);              /* no slow_part     */
    pr_info("lost records: %d\n", atomic_read(&lost));
}

module_init(sw_init);
module_exit(sw_exit);
MODULE_LICENSE("GPL");
MODULE_DESCRIPTION("Defer work from a sched_switch callback");"""
            )
            Spacer(modifier = Modifier.height(8.dp))
            BodyText("Related: Linux Kernel Mode Programming → Execution Context Types.")
        }
    }
}
