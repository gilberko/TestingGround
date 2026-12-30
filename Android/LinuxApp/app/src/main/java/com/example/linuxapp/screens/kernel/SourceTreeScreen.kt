package com.example.linuxapp.screens.kernel

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

private val SOURCE_TREE_TABS = listOf(
    SectionTab("Overview") { treeOverviewTab() },
    SectionTab("Core Folders") { coreFoldersTab() },
    SectionTab("drivers and sound") { driversTab() },
    SectionTab("arch") { archFolderTab() },
    SectionTab("Headers") { headersTab() },
    SectionTab("Rust, Tools, Docs") { toolsDocsTab() },
    SectionTab("Finding Things") { findingThingsTab() }
)

@Composable
fun SourceTreeScreen(onBack: () -> Unit) {
    TabbedSectionScreen(title = "Linux Source Tree Structure", onBack = onBack, tabs = SOURCE_TREE_TABS)
}

private fun LazyListScope.treeOverviewTab() {
    item {
        SectionCard(title = "Getting the Source") {
            CodeBlock(
                """# only version 7.4, without the history
git clone --depth 1 --branch v7.4 \
  https://git.kernel.org/pub/scm/linux/kernel/git/torvalds/linux.git"""
            )
            BodyText("You can also download a .tar.xz file from kernel.org, or browse online at elixir.bootlin.com, where every function name is a link.")
        }
    }
    item {
        SectionCard(title = "The Top Folders") {
            CodeBlock(
                """arch/           code for each CPU architecture
block/          block layer: requests to disks
certs/          keys for checking module signatures
crypto/         encryption and hash framework
Documentation/  the manuals
drivers/        device drivers (the biggest folder)
fs/             file systems and the VFS
include/        shared header files
init/           the start of the kernel
io_uring/       the io_uring interface
ipc/            shared memory, semaphores, messages
kernel/         the core: scheduler, IRQs, locks, time
lib/            helpers: strings, lists, trees
LICENSES/       the license texts
mm/             memory management
net/            the network stack
rust/           support for Rust code
samples/        small example modules and programs
scripts/        scripts for the build and developers
security/       SELinux, AppArmor, Landlock ...
sound/          audio core and drivers
tools/          user mode tools: perf, bpftool, tests
usr/            builds the first RAM file system
virt/           shared part of KVM"""
            )
            BodyText("This is the list in Linux 7.4. It changes slowly. For example, io_uring/ and rust/ were both added in 2022.")
        }
    }
    item {
        SectionCard(title = "Important Files at the Top") {
            CodeBlock(
                """Makefile      the start of the build, and the version
Kconfig       the start of the menuconfig menus
MAINTAINERS   who is responsible for which files
COPYING       the license: GPL version 2
CREDITS       people who contributed
README        where to find the documentation"""
            )
            BodyText("Almost every folder has its own Makefile, which says what to compile. Many also have a Kconfig, which defines the options.")
        }
    }
    item {
        SectionCard(title = "Files That the Build Creates") {
            CodeBlock(
                """.config           your configuration
vmlinux           the whole kernel, for the debugger
System.map        the address of each symbol
Module.symvers    the exported symbols
*.o  *.ko         compiled files and modules
arch/x86/boot/bzImage      the file that boots (x86)
arch/arm64/boot/Image      the same on arm64"""
            )
            BodyText("They aren't part of the source. make clean removes most of them, and make mrproper also removes .config.")
        }
    }
}

private fun LazyListScope.coreFoldersTab() {
    item {
        SectionCard(title = "kernel/ — The Core") {
            BodyText("Not the whole kernel, in spite of its name. It holds the central parts that don't depend on hardware.")
            CodeBlock(
                """kernel/fork.c              creating processes
kernel/softirq.c           softirqs and tasklets
kernel/workqueue.c         workqueues
kernel/sched/core.c        the scheduler
kernel/sched/fair.c        the normal scheduling class
kernel/irq/manage.c        request_irq() and friends
kernel/locking/mutex.c     mutexes
kernel/rcu/tree.c          RCU
kernel/time/timer.c        timers
kernel/time/hrtimer.c      high-resolution timers
kernel/module/main.c       loading modules
kernel/bpf/verifier.c      the eBPF verifier
kernel/trace/ftrace.c      function tracing"""
            )
        }
    }
    item {
        SectionCard(title = "mm/ — Memory") {
            CodeBlock(
                """mm/page_alloc.c    gives out physical pages
mm/slub.c          kmalloc and object caches
mm/vmalloc.c       vmalloc
mm/memory.c        page faults (the shared part)"""
            )
        }
    }
    item {
        SectionCard(title = "fs/ — File Systems") {
            BodyText("The files directly in fs/ are the VFS, the layer that all file systems share. Each file system has its own folder.")
            CodeBlock(
                """fs/open.c          open()
fs/read_write.c    read() and write()
fs/namei.c         from a path to a file
fs/exec.c          execve()
fs/ext4/           ext4
fs/btrfs/          Btrfs
fs/proc/           /proc"""
            )
        }
    }
    item {
        SectionCard(title = "net/ — Network") {
            CodeBlock(
                """net/socket.c       the socket system calls
net/core/dev.c     sending and receiving packets
net/ipv4/tcp.c     TCP
net/netfilter/     the firewall framework"""
            )
            BodyText("Protocols live here. The drivers for network cards are in drivers/net/.")
        }
    }
    item {
        SectionCard(title = "block/, io_uring/ and ipc/") {
            CodeBlock(
                """block/blk-mq.c     request queues for disks
io_uring/rw.c      read and write through io_uring
ipc/shm.c          System V shared memory
ipc/msg.c          System V message queues"""
            )
            BodyText("block/ is the layer between file systems and disks. The disk drivers are in drivers/block, drivers/nvme and others.")
        }
    }
    item {
        SectionCard(title = "init/ and usr/ — Starting Up") {
            BodyText("init/main.c contains start_kernel(), the first shared C function. The code before it belongs to the architecture. The same file later starts the first user program, usually /sbin/init.")
            Spacer(modifier = Modifier.height(8.dp))
            BodyText("usr/ builds the initramfs, the small file system in RAM that is used during boot.")
        }
    }
    item {
        SectionCard(title = "lib/ — Helpers") {
            CodeBlock(
                """lib/string.c       strlen, strcmp ...
lib/rbtree.c       red-black trees
lib/list_sort.c    sorting a linked list
lib/iov_iter.c     copy_to_iter and copy_from_iter
lib/crypto/        simple crypto functions"""
            )
            BodyText("The kernel can't use glibc, so it brings its own versions.")
        }
    }
    item {
        SectionCard(title = "security/, crypto/, certs/ and virt/") {
            BodyText("• security/: the LSM framework, with a folder for each module: selinux, apparmor, landlock and others.")
            BodyText("• crypto/: a framework in which drivers register algorithms, such as AES.")
            BodyText("• certs/: the keys that the kernel trusts when it checks signed modules.")
            BodyText("• virt/: the shared part of KVM, in virt/kvm/kvm_main.c. The rest is in arch/x86/kvm and arch/arm64/kvm.")
        }
    }
}

private fun LazyListScope.driversTab() {
    item {
        SectionCard(title = "drivers/ — More Than Half of Linux") {
            BodyText("It has over 130 folders, sorted by the type of device or by the bus. A normal kernel compiles only a small part of it.")
            CodeBlock(
                """drivers/base/         the device model: bus, device, driver
drivers/char/         character devices (misc.c is here)
drivers/block/        block devices: loop.c, brd.c
drivers/nvme/         NVMe disks
drivers/scsi/, ata/   SCSI and SATA disks
drivers/net/          network cards, and tun.c
drivers/gpu/drm/      graphics cards
drivers/pci/          the PCI bus
drivers/usb/          USB
drivers/input/        keyboards, mice, touch screens
drivers/tty/          terminals and serial ports
drivers/gpio/, i2c/, spi/    simple buses on boards
drivers/android/      binder"""
            )
        }
    }
    item {
        SectionCard(title = "Closer to the CPU") {
            CodeBlock(
                """drivers/irqchip/      interrupt controllers, such as
                      the ARM GIC (irq-gic-v3.c)
drivers/clocksource/  timers, such as
                      arm_arch_timer.c
drivers/cpufreq/      changing the speed of the CPU
drivers/acpi/         ACPI
drivers/of/           Device Tree ("open firmware")
drivers/iommu/        memory protection for devices"""
            )
            BodyText("Some of these serve only one architecture, although they aren't under arch/. The x86 interrupt controller code is an exception: it is in arch/x86/kernel/apic/.")
        }
    }
    item {
        SectionCard(title = "drivers/staging/") {
            BodyText("Drivers that aren't good enough yet. They work, more or less, but need cleaning up. Either they improve and move to their real place, or they are removed.")
        }
    }
    item {
        SectionCard(title = "sound/ — Not Under drivers") {
            CodeBlock(
                """sound/core/     ALSA, the sound framework
sound/pci/      sound cards on PCI
sound/usb/      USB headsets and microphones
sound/soc/      sound on phones and boards"""
            )
            BodyText("Sound has a folder at the top for historical reasons.")
        }
    }
}

private fun LazyListScope.archFolderTab() {
    item {
        SectionCard(title = "Special Folders for Architectures?") {
            BodyText("Yes. arch/ has one folder for each. There are 21 in Linux 7.4:")
            CodeBlock(
                """x86         Intel and AMD, 32-bit AND 64-bit
arm         32-bit ARM
arm64       64-bit ARM: phones, Apple, servers
riscv       RISC-V
powerpc     IBM Power
s390        IBM mainframes
loongarch   Loongson, from China
mips        routers and older devices
um          Linux as a normal program (see below)

alpha  arc  csky  hexagon  m68k  microblaze  nios2
openrisc  parisc  sh  sparc  xtensa"""
            )
            BodyText("There is no folder for x86-64. It shares arch/x86 with 32-bit x86. ARM is the opposite: two separate folders.")
            Spacer(modifier = Modifier.height(8.dp))
            BodyText("um stands for User Mode Linux. It isn't a CPU: the kernel is compiled as a program that runs on top of another Linux. It is used for testing.")
        }
    }
    item {
        SectionCard(title = "Inside arch/x86") {
            CodeBlock(
                """boot/        the first code after the boot loader
entry/       entry from user mode: system calls,
             interrupts (entry_64.S)
kernel/      interrupts, CPUs, threads (idt.c,
             process_64.c, apic/)
mm/          page tables, page faults (fault.c)
include/     the <asm/...> headers
lib/         fast memcpy, delay and similar
kvm/         virtualization
crypto/      encryption with special instructions
net/         the eBPF compiler (JIT) for x86
events/      hardware counters for perf
configs/     default configurations
hyperv/, xen/   running as a guest"""
            )
            BodyText("The other architectures use the same names. If you know where something is in arch/x86, look for the same folder in arch/arm64.")
        }
    }
    item {
        SectionCard(title = "How x86 and x86-64 Share a Folder") {
            CodeBlock(
                """process.c         both
process_32.c      only x86
process_64.c      only x86-64

entry_32.S        only x86
entry_64.S        only x86-64

syscalls/syscall_32.tbl    system calls of x86
syscalls/syscall_64.tbl    system calls of x86-64"""
            )
            BodyText("The Makefile picks the right file. Small differences inside a shared file use #ifdef CONFIG_X86_64. The screen x86, x86-64, ARM, ... shows how to do this in your own code.")
        }
    }
    item {
        SectionCard(title = "How arm and arm64 Differ") {
            CodeBlock(
                """arch/arm/mach-omap2/     a folder for each chip family
arch/arm/mach-imx/       (dozens of them)
arch/arm/mach-tegra/
arch/arm/boot/dts/       Device Trees

arch/arm64/boot/dts/     Device Trees, and NO mach-
                         folders"""
            )
            BodyText("Early ARM kernels contained C code for every board. arm64 started later and avoided that: boards are described by Device Trees, and the chip code is in drivers/.")
        }
    }
    item {
        SectionCard(title = "Architecture Code in Other Places") {
            CodeBlock(
                """drivers/irqchip/       interrupt controllers
drivers/clocksource/   timers
lib/crypto/x86/        fast versions of algorithms,
lib/crypto/arm64/      a folder for each architecture
tools/arch/x86/        copies of headers for the tools
Documentation/arch/    a manual for each architecture"""
            )
        }
    }
}

private fun LazyListScope.headersTab() {
    item {
        SectionCard(title = "Four Kinds of Headers") {
            CodeBlock(
                """You write            It is in
<linux/fs.h>         include/linux/fs.h
<asm/io.h>           arch/x86/include/asm/io.h
                     (or arm64, or another one)
<asm-generic/io.h>   include/asm-generic/io.h
<uapi/linux/bpf.h>   include/uapi/linux/bpf.h"""
            )
        }
    }
    item {
        SectionCard(title = "include/linux/") {
            BodyText("The headers you use most when writing a module. They are for the kernel only.")
            CodeBlock(
                """linux/module.h     module_init, MODULE_LICENSE
linux/sched.h      task_struct
linux/fs.h         file_operations, inode, file
linux/list.h       linked lists
linux/slab.h       kmalloc, kfree
linux/uaccess.h    copy_to_user, copy_from_user"""
            )
        }
    }
    item {
        SectionCard(title = "include/uapi/ — Shared With Programs") {
            BodyText("uapi means User API: the constants and structures that programs also need, such as the numbers of ioctls and the flags of open().")
            BodyText("These are the headers that appear in /usr/include/linux on your computer. They must not change in a way that breaks existing programs.")
            Spacer(modifier = Modifier.height(8.dp))
            BodyText("Each architecture has its own part too, for example in arch/x86/include/uapi/asm/.")
        }
    }
    item {
        SectionCard(title = "Other Folders in include/") {
            CodeBlock(
                """include/asm-generic/    fallback for architectures
include/trace/events/   definitions of tracepoints
include/net/            the network stack
include/drm/, sound/    graphics and sound
include/dt-bindings/    constants for Device Trees
include/generated/      created by the build"""
            )
        }
    }
    item {
        SectionCard(title = "Private Headers") {
            BodyText("Many headers aren't in include/ at all but next to the .c files, for example kernel/sched/sched.h. This is on purpose: only that folder is meant to use them. Your module can't include them in a normal way.")
        }
    }
}

private fun LazyListScope.toolsDocsTab() {
    item {
        SectionCard(title = "rust/") {
            CodeBlock(
                """rust/kernel/     the kernel crate: safe wrappers
rust/bindings/   declarations made from C headers
rust/helpers/    small C functions, for macros that
                 Rust can't call directly"""
            )
            BodyText("Drivers written in Rust aren't here. They sit next to the C drivers, in drivers/.")
        }
    }
    item {
        SectionCard(title = "samples/ — Learn From These") {
            BodyText("Small, working examples. A good place to start:")
            CodeBlock(
                """samples/kprobes/         kprobe modules
samples/trace_events/    defining tracepoints
samples/rust/            Rust modules
samples/bpf/             eBPF
samples/kobject/         files in sysfs
samples/workqueue/       workqueues"""
            )
        }
    }
    item {
        SectionCard(title = "tools/ — User Mode Programs") {
            CodeBlock(
                """tools/perf/                 the perf profiler
tools/bpf/bpftool/          bpftool
tools/testing/selftests/    tests that run as programs
tools/testing/kunit/        runs tests in the kernel"""
            )
            BodyText("They are kept with the kernel because they change together with it.")
        }
    }
    item {
        SectionCard(title = "scripts/ — For Building and Developers") {
            CodeBlock(
                """scripts/checkpatch.pl       checks the style of a patch
scripts/get_maintainer.pl   who should receive it
scripts/config              changes .config from a script
scripts/faddr2line          from an address in an oops
                            to a line of code"""
            )
        }
    }
    item {
        SectionCard(title = "Documentation/") {
            CodeBlock(
                """process/         coding style, sending patches
core-api/        workqueues, memory, lists
driver-api/      writing drivers
admin-guide/     boot parameters, sysctl
arch/x86/, arch/arm64/   one for each architecture"""
            )
            BodyText("The same text is easier to read at docs.kernel.org.")
        }
    }
}

private fun LazyListScope.findingThingsTab() {
    item {
        SectionCard(title = "I Want to See ...") {
            CodeBlock(
                """How fork works           kernel/fork.c
How execve works         fs/exec.c
The scheduler            kernel/sched/
How kmalloc works        mm/slub.c
request_irq              kernel/irq/manage.c
Page faults, shared      mm/memory.c
Page faults on x86       arch/x86/mm/fault.c
Page faults on arm64     arch/arm64/mm/fault.c
System calls on x86-64   arch/x86/entry/syscalls/
                         syscall_64.tbl
A small char driver      drivers/char/misc.c
A small block driver     drivers/block/brd.c
The sched tracepoints    include/trace/events/sched.h"""
            )
        }
    }
    item {
        SectionCard(title = "Searching") {
            CodeBlock(
                """# where is a system call defined?
git grep "SYSCALL_DEFINE.*(openat"

# where is a function used in drivers?
git grep -w request_threaded_irq drivers/ | head

# is it exported to modules?
git grep "EXPORT_SYMBOL.*(kthread_use_mm)"

# an index for your editor
make tags                          # ctags
make cscope
scripts/clang-tools/gen_compile_commands.py  # clangd"""
            )
            BodyText("git grep is much faster than grep -r. Without a copy of the source, use elixir.bootlin.com. It shows every version, which helps to see when something changed.")
        }
    }
    item {
        SectionCard(title = "Who Wrote This, and Why?") {
            CodeBlock(
                """git log --oneline -- drivers/char/misc.c
git blame drivers/char/misc.c
scripts/get_maintainer.pl -f drivers/char/misc.c"""
            )
            BodyText("The commit messages often explain more than the comments in the code. For git log and git blame you need the full history, so clone without --depth 1.")
        }
    }
    item {
        SectionCard(title = "Where Does My Own Code Go?") {
            BodyText("• A module for yourself: outside the tree, in any folder. That is what most of the examples in this app do.")
            BodyText("• A driver for everybody: in the folder of its type in drivers/.")
            Spacer(modifier = Modifier.height(8.dp))
            BodyText("How to connect a new file to the build: see Adding Files to the Kernel.")
        }
    }
}
