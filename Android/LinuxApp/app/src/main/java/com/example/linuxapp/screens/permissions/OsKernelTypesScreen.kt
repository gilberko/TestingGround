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

private val KERNEL_TYPE_TABS = listOf(
    SectionTab("Overview") { kernelTypesOverviewTab() },
    SectionTab("Monolithic") { monolithicTab() },
    SectionTab("Microkernel") { microkernelTab() },
    SectionTab("Hybrid") { hybridTab() },
    SectionTab("Linux and Windows") { linuxAndWindowsTab() }
)

@Composable
fun OsKernelTypesScreen(onBack: () -> Unit) {
    TabbedSectionScreen(title = "OS Kernel Types", onBack = onBack, tabs = KERNEL_TYPE_TABS)
}

private fun LazyListScope.kernelTypesOverviewTab() {
    item {
        SectionCard(title = "The Question Behind the Types") {
            BodyText("Every operating system needs a scheduler, memory management, file systems, drivers and a network stack. Kernel types differ in one decision: which of these run in KERNEL MODE, with full access to the hardware and to all memory, and which run as ordinary processes in USER MODE?")
            CodeBlock(
                """              Monolithic     Hybrid          Microkernel
             ------------   ------------    --------------
user mode    apps           apps            apps
                            some services   file systems
                            some drivers    drivers
                                            network stack
------------------------------------------------------------
kernel mode  scheduler      scheduler       scheduler
             memory         memory          address spaces
             IPC            IPC             IPC
             file systems   file systems
             network        network
             drivers        most drivers"""
            )
        }
    }
    item {
        SectionCard(title = "Comparison") {
            CodeBlock(
                """                Monolithic    Hybrid         Microkernel
Kernel size     large         large          very small
Service call    function      mostly         message (IPC)
                call          function call  between processes
Speed           fastest       close to       IPC cost, small
                              monolithic     in modern designs
Driver crash    can crash     can crash      driver process
                everything    everything     can be restarted
Trusted code    millions of   millions of    about ten thousand
                lines         lines          lines (seL4)
Examples        Linux, BSDs   Windows NT,    QNX, seL4,
                              macOS (XNU)    MINIX 3"""
            )
            Spacer(modifier = Modifier.height(8.dp))
            BodyText("Two rarer types: an exokernel only shares out the hardware safely and leaves the abstractions to libraries inside each application. A unikernel links one application with the OS parts it needs into a single image, usually run in a virtual machine.")
        }
    }
}

private fun LazyListScope.monolithicTab() {
    item {
        SectionCard(title = "Monolithic Kernel") {
            BodyText("All operating system services run in kernel mode, in ONE shared address space. When the file system needs the disk driver, it simply calls a function.")
            CodeBlock(
                """read(fd, buf, n)                      user mode
------------------------------------------------- syscall
vfs_read()                            kernel mode
  -> ext4_file_read_iter()
       -> block layer
            -> nvme driver            all direct function calls"""
            )
            BodyText("Pros:")
            BodyText("• Fast: one switch into the kernel, then ordinary function calls.")
            BodyText("• Subsystems can share data structures directly, for example the page cache.")
            Spacer(modifier = Modifier.height(8.dp))
            BodyText("Cons:")
            BodyText("• No isolation: a bug in any driver can corrupt or crash the whole system.")
            BodyText("• A security hole in any driver gives full control of the machine.")
            BodyText("• Large and complex, so it's harder to verify.")
        }
    }
    item {
        SectionCard(title = "Examples") {
            BodyText("Linux, FreeBSD, OpenBSD, NetBSD, traditional UNIX (System V), Solaris, and MS-DOS as a very simple early case.")
            Spacer(modifier = Modifier.height(8.dp))
            BodyText("Monolithic does not mean \"one file that can't change\". A MODULAR monolithic kernel loads code at run time, but a loaded module still runs in kernel mode with full privileges. It is modular on disk and monolithic in memory.")
        }
    }
}

private fun LazyListScope.microkernelTab() {
    item {
        SectionCard(title = "Microkernel") {
            BodyText("The kernel contains only what can't work outside it: address spaces, threads and scheduling, and inter-process communication (IPC). File systems, drivers and networking are ordinary user-mode processes, called servers.")
            CodeBlock(
                """app            file server        disk driver     user mode
 |  message       |   message          |
 +--------------->+------------------->+
------------------------------------------------------------
     microkernel: IPC, scheduling, address spaces  kernel mode"""
            )
            BodyText("One read() can require several messages and address-space switches, where a monolithic kernel needs one system call.")
            Spacer(modifier = Modifier.height(8.dp))
            BodyText("Pros:")
            BodyText("• Fault isolation: a crashed driver can be restarted while the system keeps running.")
            BodyText("• Security: each server gets only the rights it needs.")
            BodyText("• Small enough to verify. seL4 has a formal mathematical proof that its C implementation matches its specification, assuming correct hardware and boot code.")
            Spacer(modifier = Modifier.height(8.dp))
            BodyText("Cons:")
            BodyText("• IPC overhead. Early designs such as Mach were slow; the L4 family made IPC much faster.")
            BodyText("• Harder to design: services that would share memory must exchange messages instead.")
            BodyText("• Fewer ready-made drivers and applications.")
        }
    }
    item {
        SectionCard(title = "Examples") {
            BodyText("• QNX: cars, medical and industrial devices.")
            BodyText("• seL4 and the L4 family: high-security systems and embedded processors.")
            BodyText("• MINIX 3: teaching and reliability research; a version of MINIX also runs inside Intel's Management Engine.")
            BodyText("• Zircon, the kernel of Google's Fuchsia. It is based on message passing between user-mode services, but Fuchsia's own design principles call it pragmatic and \"not a microkernel\", because it has far more system calls.")
            BodyText("• GNU Hurd, on top of the Mach microkernel.")
            Spacer(modifier = Modifier.height(8.dp))
            BodyText("In 1992 Andrew Tanenbaum (MINIX) and Linus Torvalds argued publicly about this. Tanenbaum called the monolithic design of Linux obsolete; Torvalds answered with performance and practicality.")
        }
    }
}

private fun LazyListScope.hybridTab() {
    item {
        SectionCard(title = "Hybrid Kernel") {
            BodyText("A hybrid kernel borrows the STRUCTURE of a microkernel (separate components, message passing, some services in user mode) but keeps most services in kernel mode for speed.")
            CodeBlock(
                """user mode      apps
               subsystem processes, services, some drivers
------------------------------------------------------------
kernel mode    executive: I/O, memory, objects, security
               file systems, network, most drivers
               small kernel core: scheduling, interrupts
               hardware abstraction layer"""
            )
            BodyText("Pros:")
            BodyText("• Close to monolithic speed, because the main path uses function calls.")
            BodyText("• Selected parts, such as some drivers, can be isolated in user mode.")
            Spacer(modifier = Modifier.height(8.dp))
            BodyText("Cons:")
            BodyText("• Kernel-mode drivers can still crash everything (the Windows blue screen).")
            BodyText("• The privileged code is as large as in a monolithic kernel.")
            Spacer(modifier = Modifier.height(8.dp))
            BodyText("The term is disputed. Critics, Linus Torvalds among them, call \"hybrid\" marketing: if the services run in kernel mode, the kernel is in practice monolithic.")
        }
    }
    item {
        SectionCard(title = "Examples") {
            BodyText("• Windows NT and everything built on it: Windows 2000 up to Windows 11 and Windows Server.")
            BodyText("• XNU, the kernel of macOS and iOS: the Mach microkernel combined with BSD code in one address space. Apple is moving third-party drivers to user mode (DriverKit).")
            BodyText("• BeOS and its successor Haiku, and ReactOS.")
        }
    }
}

private fun LazyListScope.linuxAndWindowsTab() {
    item {
        SectionCard(title = "What Type Is Linux?") {
            BodyText("Linux is a MONOLITHIC kernel, with loadable modules. The scheduler, memory management, VFS, file systems, network stack and nearly all drivers share one address space in kernel mode. An insmod'ed module becomes part of it.")
            Spacer(modifier = Modifier.height(8.dp))
            BodyText("It does have ways to move work to user mode, but they are optional additions:")
            CodeBlock(
                """FUSE          file systems as user processes (sshfs, ntfs-3g)
UIO / VFIO    device drivers in user mode (DPDK)
CUSE          character devices in user mode
libusb        USB drivers in user mode
ublk          block devices in user mode
eBPF          verified programs that run INSIDE the kernel"""
            )
        }
    }
    item {
        SectionCard(title = "What Type Is Windows?") {
            BodyText("Windows NT is usually classified as a HYBRID kernel. Its design has microkernel influences: a small kernel layer below the executive, separate environment subsystems, and message passing (ALPC) between processes.")
            CodeBlock(
                """user mode     applications
              csrss.exe, lsass.exe, services.exe, UMDF drivers
              ntdll.dll
----------------------------------------------------------
kernel mode   ntoskrnl.exe   executive + kernel
              win32k.sys     windowing and graphics
              *.sys          drivers (KMDF / WDM), NTFS, TCP/IP
              hal.dll        hardware abstraction *

*  since Windows 10 version 2004 the HAL code is part of
   ntoskrnl.exe on x64; hal.dll only forwards to it"""
            )
            BodyText("In practice most of the important services run in kernel mode, as in a monolithic kernel. Windowing and graphics were even moved INTO the kernel in NT 4.0 for speed. What runs outside: subsystem processes, security services, and drivers written for UMDF.")
        }
    }
    item {
        SectionCard(title = "Side by Side") {
            CodeBlock(
                """                     Linux               Windows NT
Label                monolithic,         hybrid
                     modular
Loadable drivers     .ko                 .sys
File systems         kernel (or FUSE)    kernel
Windowing system     user mode           mostly kernel
                     (Wayland, X11)      (win32k)
User-mode drivers    UIO, VFIO, libusb   UMDF
Stable driver ABI    no                  largely yes
Driver bug           oops / panic        bug check
                                         (blue screen)"""
            )
            BodyText("The practical lesson for a driver writer is the same on both: your code runs with full privileges, and one wild pointer can bring down the machine.")
        }
    }
}
