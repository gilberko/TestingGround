package com.example.linuxapp.screens.kernel

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

private val ARCHITECTURES_TABS = listOf(
    SectionTab("One Codebase") { oneCodebaseTab() },
    SectionTab("#ifdef and CONFIG_") { ifdefTab() },
    SectionTab("A File Per Architecture") { filePerArchTab() },
    SectionTab("Includes") { archIncludesTab() },
    SectionTab("Portable Code") { portableCodeTab() },
    SectionTab("Building") { archBuildingTab() }
)

@Composable
fun ArchitecturesScreen(onBack: () -> Unit) {
    TabbedSectionScreen(title = "x86, x86-64, ARM, ...", onBack = onBack, tabs = ARCHITECTURES_TABS)
}

private fun LazyListScope.oneCodebaseTab() {
    item {
        SectionCard(title = "Is It the Same Codebase?") {
            BodyText("Yes. There is one Linux source tree for all architectures. Most of it is shared: the scheduler, the file systems, the network stack and most drivers are the same C files everywhere.")
            Spacer(modifier = Modifier.height(8.dp))
            BodyText("Only the part that touches the CPU itself is separate, in the arch/ folder: booting, entry from user mode, page tables, switching between threads, atomic operations.")
            CodeBlock(
                """shared code            kernel/ mm/ fs/ net/ drivers/ ...
                              |
                 calls functions with fixed names
                              |
         +--------------------+--------------------+
         v                    v                    v
      arch/x86            arch/arm64            arch/arm
   (x86 AND x86-64)      (64-bit ARM)         (32-bit ARM)"""
            )
        }
    }
    item {
        SectionCard(title = "x86 and x86-64 Share a Folder, ARM Doesn't") {
            CodeBlock(
                """CPU                 Folder        Main CONFIG option
x86, 32-bit         arch/x86      CONFIG_X86_32
x86-64              arch/x86      CONFIG_X86_64
ARM, 32-bit         arch/arm      CONFIG_ARM
ARM, 64-bit         arch/arm64    CONFIG_ARM64
RISC-V              arch/riscv    CONFIG_RISCV"""
            )
            BodyText("x86-64 grew out of x86, and the two were merged into one folder in 2007. 64-bit ARM is a new design with a new instruction set, so it got its own folder.")
        }
    }
    item {
        SectionCard(title = "Same Source, Different Binary") {
            BodyText("One source file can serve all of them, but the compiled result can't. A .ko built for x86-64 doesn't load on ARM. You compile once for each architecture, and also for each kernel version.")
        }
    }
    item {
        SectionCard(title = "Do I Need Special Code at All?") {
            BodyText("Usually not. A driver that uses the kernel's functions (readl, spin_lock, kmalloc, copy_to_user) works everywhere, because each architecture supplies its own version of them.")
            Spacer(modifier = Modifier.height(8.dp))
            BodyText("You need architecture-specific code only when you:")
            BodyText("• write inline assembly\n• access CPU registers, such as CR3 or MSRs on x86\n• read the registers of an interrupted program (struct pt_regs)\n• use special instructions, such as AVX or NEON\n• work with page tables at a low level")
        }
    }
}

private fun LazyListScope.ifdefTab() {
    item {
        SectionCard(title = "What Is #ifdef?") {
            BodyText("It is an instruction to the preprocessor, which runs before the compiler. If the name is defined, the lines stay. If not, they are removed, and the compiler never sees them.")
            CodeBlock(
                """#ifdef CONFIG_X86_64
    /* compiled only for x86-64 */
#elif defined(CONFIG_X86_32)
    /* compiled only for 32-bit x86 */
#elif defined(CONFIG_ARM64)
    /* compiled only for 64-bit ARM */
#elif defined(CONFIG_ARM)
    /* compiled only for 32-bit ARM */
#else
#error "This driver does not support this architecture"
#endif"""
            )
            BodyText("#error stops the build with a clear message. That is better than a driver that compiles and then does the wrong thing.")
        }
    }
    item {
        SectionCard(title = "Where Do the CONFIG_ Names Come From?") {
            CodeBlock(
                """make ARCH=arm64 defconfig
      |
      v
.config                         CONFIG_ARM64=y
      |
      v
include/generated/autoconf.h    #define CONFIG_ARM64 1
      |
      v
included automatically in every file of the kernel"""
            )
            BodyText("You don't include anything for this. The build adds it to every kernel file, and also to your own module.")
        }
    }
    item {
        SectionCard(title = "Which Name Should I Test?") {
            CodeBlock(
                """Name            Defined on
CONFIG_X86      x86 and x86-64 (both)
CONFIG_X86_32   only 32-bit x86
CONFIG_X86_64   only x86-64
CONFIG_ARM      only 32-bit ARM
CONFIG_ARM64    only 64-bit ARM
CONFIG_64BIT    any 64-bit kernel"""
            )
            BodyText("A common mistake: CONFIG_ARM is NOT defined on 64-bit ARM. To cover both, test both:")
            CodeBlock("#if defined(CONFIG_ARM) || defined(CONFIG_ARM64)")
            BodyText("If your code only depends on the size of a pointer, test CONFIG_64BIT and not the name of a CPU.")
        }
    }
    item {
        SectionCard(title = "IS_ENABLED: Often Better Than #ifdef") {
            CodeBlock(
                """if (IS_ENABLED(CONFIG_X86_64))
    pr_info("running on x86-64\n");
else
    pr_info("running on something else\n");"""
            )
            BodyText("This is a normal C if. The compiler checks both sides for mistakes and then drops the side that can't run. With #ifdef, an error in the hidden part stays unnoticed until somebody builds for that architecture.")
            Spacer(modifier = Modifier.height(8.dp))
            BodyText("The limit: everything in both sides must exist. If a function, a register or a header exists only on x86, you need #ifdef.")
        }
    }
    item {
        SectionCard(title = "Keep #ifdef Out of Your Functions") {
            BodyText("The kernel coding style asks for this: put the #ifdef in a header, with an empty version for the other case. The .c file then stays clean.")
            CodeBlock(
                """/* my_cpu.h */
#ifdef CONFIG_X86
void my_cpu_setup(void);
#else
static inline void my_cpu_setup(void) { }
#endif

/* main.c - no #ifdef needed */
my_cpu_setup();"""
            )
        }
    }
    item {
        SectionCard(title = "In User Mode Programs") {
            BodyText("CONFIG_ names exist only in the kernel. In a normal program, test what the compiler itself defines:")
            CodeBlock(
                """__x86_64__     x86-64
__i386__       32-bit x86
__aarch64__    64-bit ARM
__arm__        32-bit ARM
__riscv        RISC-V"""
            )
        }
    }
}

private fun LazyListScope.filePerArchTab() {
    item {
        SectionCard(title = "One .c File for Each Architecture") {
            BodyText("Yes, you can, and for more than a few lines it is the preferred way. All the files implement the same functions, and the Makefile picks one of them.")
            CodeBlock(
                """mydrv/
    Makefile
    main.c            shared by everybody
    my_cpu.h          declares the common functions
    cpu_x86_32.c      32-bit x86
    cpu_x86_64.c      x86-64
    cpu_arm.c         32-bit ARM
    cpu_arm64.c       64-bit ARM
    cpu_generic.c     any other architecture"""
            )
        }
    }
    item {
        SectionCard(title = "The Makefile") {
            CodeBlock(
                """obj-m := mydrv.o

# always compiled
mydrv-y := main.o

# only one of these is compiled
mydrv-$(CONFIG_X86_32) += cpu_x86_32.o
mydrv-$(CONFIG_X86_64) += cpu_x86_64.o
mydrv-$(CONFIG_ARM)    += cpu_arm.o
mydrv-$(CONFIG_ARM64)  += cpu_arm64.o

# none of the above
ifeq ($(CONFIG_X86)$(CONFIG_ARM)$(CONFIG_ARM64),)
mydrv-y += cpu_generic.o
endif"""
            )
            BodyText("How it works: on x86-64 the option CONFIG_X86_64 is y, so the line becomes mydrv-y += cpu_x86_64.o. On ARM the option is empty, so the line becomes mydrv- += ..., and kbuild ignores that list.")
            Spacer(modifier = Modifier.height(8.dp))
            BodyText("Watch out: when a module is built from several files, none of them may have the module's own name. Here that means no mydrv.c, because mydrv.o is the combined result.")
        }
    }
    item {
        SectionCard(title = "The Code") {
            CodeBlock(
                """/* ---- my_cpu.h ---- */
#include <linux/types.h>
const char *my_cpu_name(void);
u64 my_read_counter(void);

/* ---- cpu_x86_64.c ---- */
#include <asm/tsc.h>      /* asm/msr.h in older kernels */
#include "my_cpu.h"

const char *my_cpu_name(void) { return "x86-64"; }
u64 my_read_counter(void)     { return rdtsc(); }

/* ---- cpu_arm64.c ---- */
#include <asm/sysreg.h>
#include "my_cpu.h"

const char *my_cpu_name(void) { return "arm64"; }
u64 my_read_counter(void)
{
    return read_sysreg(cntvct_el0);
}

/* ---- main.c ---- */
#include "my_cpu.h"
pr_info("%s, counter %llu\n",
        my_cpu_name(), my_read_counter());"""
            )
            BodyText("main.c doesn't know which CPU it runs on. It calls the same functions everywhere. These are fragments to show the idea, and they weren't compiled. In real code, use ktime_get(), which already works on every architecture.")
        }
    }
    item {
        SectionCard(title = "The Kernel Does the Same") {
            BodyText("x86 has pairs of files. In arch/x86/kernel/Makefile, BITS is 32 or 64:")
            CodeBlock(
                """obj-y += process_$(BITS).o signal.o signal_$(BITS).o

process_32.c     for x86
process_64.c     for x86-64"""
            )
            BodyText("lib/crypto/ has a folder for each architecture. This is from its Makefile, shortened:")
            CodeBlock(
                """libsha256-y := sha256.o
libsha256-$(CONFIG_RISCV) += riscv/sha256-riscv64-...o
libsha256-$(CONFIG_X86)   += x86/sha256-ssse3-asm.o \
                             x86/sha256-avx2-asm.o ..."""
            )
        }
    }
    item {
        SectionCard(title = "Limit a Driver to Some Architectures") {
            BodyText("Inside the kernel tree this is written in Kconfig:")
            CodeBlock(
                """config MY_DRIVER
    tristate "My driver"
    depends on X86 || ARM64 || COMPILE_TEST"""
            )
            BodyText("On other architectures the option isn't offered. COMPILE_TEST lets developers build the driver anyway, only to find compile errors. Leave it out if the code really can't compile elsewhere.")
        }
    }
}

private fun LazyListScope.archIncludesTab() {
    item {
        SectionCard(title = "Do I Need Different Include Folders?") {
            BodyText("No. You write the same line for every architecture, and never a path into arch/:")
            CodeBlock(
                """#include <asm/io.h>              /* right */
#include "../arch/x86/include/asm/io.h"   /* wrong */"""
            )
            BodyText("The build passes a different folder to the compiler each time, so the same line finds a different file:")
            CodeBlock(
                """ARCH=x86_64   ->  arch/x86/include/asm/io.h
ARCH=arm64    ->  arch/arm64/include/asm/io.h
ARCH=arm      ->  arch/arm/include/asm/io.h"""
            )
        }
    }
    item {
        SectionCard(title = "Where the Compiler Looks") {
            BodyText("From the kernel's main Makefile, in this order (shortened):")
            CodeBlock(
                """-I arch/$(SRCARCH)/include             <asm/...>
-I arch/$(SRCARCH)/include/generated   made by the build
-I include                             <linux/...>
-I arch/$(SRCARCH)/include/uapi        shared with programs
-I include/uapi"""
            )
            BodyText("SRCARCH is the name of the folder in arch/. A module that you build outside the kernel gets the same list.")
        }
    }
    item {
        SectionCard(title = "What Is asm-generic?") {
            BodyText("include/asm-generic/ holds ordinary versions of these headers. An architecture that has nothing special to say uses them in one of two ways:")
            BodyText("• Its own header defines what is special and then includes the generic one for the rest.")
            BodyText("• It has no header at all, only a line in its Kbuild file. The build then creates a small file that points to the generic one:")
            CodeBlock(
                """# arch/arm64/include/asm/Kbuild
generic-y += parport.h
generic-y += user.h"""
            )
        }
    }
    item {
        SectionCard(title = "Prefer <linux/...> Over <asm/...>") {
            CodeBlock(
                """Use this               instead of
<linux/io.h>           <asm/io.h>
<linux/uaccess.h>      <asm/uaccess.h>
<linux/unaligned.h>    <asm/unaligned.h>  (since 6.12)"""
            )
            BodyText("The linux/ header includes the asm/ one and adds shared code and checks.")
        }
    }
    item {
        SectionCard(title = "Headers That Exist on Only One Side") {
            BodyText("<asm/msr.h> exists on x86 but not on ARM, because MSRs are an x86 feature. Including it in shared code breaks the ARM build. Put it in the file of that architecture, or protect it:")
            CodeBlock(
                """#ifdef CONFIG_X86
#include <asm/msr.h>
#endif"""
            )
        }
    }
}

private fun LazyListScope.portableCodeTab() {
    item {
        SectionCard(title = "Sizes of Types") {
            CodeBlock(
                """Type             32-bit kernel   64-bit kernel
int              4 bytes         4 bytes
long             4 bytes         8 bytes
pointer          4 bytes         8 bytes
size_t           4 bytes         8 bytes
long long, u64   8 bytes         8 bytes"""
            )
            BodyText("• For hardware registers, files and network data use types with a fixed size: u8, u16, u32, u64.")
            BodyText("• To keep an address in an integer use unsigned long, never int. In Linux it always has the size of a pointer.")
            BodyText("• In printk use %zu for size_t, %p for pointers, and %llu for u64.")
            BodyText("• If you know Windows: there, long stays 4 bytes even on 64-bit.")
        }
    }
    item {
        SectionCard(title = "Dividing 64-bit Numbers") {
            BodyText("On a 32-bit kernel, dividing a u64 with / fails when linking, with a message such as undefined reference to __udivdi3. Use the kernel's functions, which work everywhere:")
            CodeBlock(
                """#include <linux/math64.h>
result = div_u64(big, 1000);      /* u64 / u32 */
result = div64_u64(big, other);   /* u64 / u64 */"""
            )
        }
    }
    item {
        SectionCard(title = "Byte Order") {
            BodyText("x86 is little-endian, and ARM almost always runs that way too. Some others, such as s390, are big-endian. State the order of data that comes from outside:")
            CodeBlock(
                """struct disk_header {
    __le32 magic;            /* stored little-endian */
    __be16 port;             /* network order        */
};

u32 magic = le32_to_cpu(h->magic);
u16 port  = be16_to_cpu(h->port);"""
            )
            BodyText("If the order already matches, the conversion costs nothing.")
        }
    }
    item {
        SectionCard(title = "Page Size") {
            BodyText("Don't write 4096. x86 uses pages of 4 KB, but an arm64 kernel can be built with 4, 16 or 64 KB. Use PAGE_SIZE, PAGE_SHIFT and PAGE_ALIGN().")
        }
    }
    item {
        SectionCard(title = "Unaligned Access") {
            BodyText("x86 lets you read a u32 from any address. Some CPUs are slower at it or refuse. If the address may not be a multiple of 4, for example inside a packet:")
            CodeBlock(
                """#include <linux/unaligned.h>   /* asm/ before 6.12 */
u32 v = get_unaligned_le32(packet + 3);"""
            )
        }
    }
    item {
        SectionCard(title = "Memory Order: The Hidden Bug") {
            BodyText("x86 keeps most reads and writes in order. ARM reorders much more. Code with a missing barrier can work for years on x86 and fail on ARM.")
            CodeBlock(
                """/* writer */
data = 42;
smp_store_release(&ready, 1);

/* reader */
if (smp_load_acquire(&ready))
    use(data);                /* surely sees 42 */"""
            )
            BodyText("Locks already contain the barriers they need. You have to think about this only in code without locks. See Memory Barriers in Low Level Principles.")
        }
    }
    item {
        SectionCard(title = "Talking to Hardware") {
            BodyText("• Use readl() and writel() on memory from ioremap(), never a plain pointer. They add the barriers that each CPU needs.")
            BodyText("• Use the DMA API (dma_alloc_coherent, dma_map_single). On x86 devices see the CPU caches, but on many ARM chips they don't, and the DMA API handles the difference.")
            BodyText("• The in and out port instructions exist only on x86.")
        }
    }
    item {
        SectionCard(title = "32-bit Programs on a 64-bit Kernel") {
            BodyText("A 32-bit program can call the ioctl of your 64-bit driver. If the structure contains a pointer or a long, the two sides disagree about its layout.")
            BodyText("• Best: use only __u32 and __u64 in the structure, put pointers in a __u64, and add padding by hand so that every __u64 starts at a multiple of 8.")
            BodyText("• Then set .compat_ioctl = compat_ptr_ioctl in file_operations.")
        }
    }
}

private fun LazyListScope.archBuildingTab() {
    item {
        SectionCard(title = "Building for Another Architecture") {
            BodyText("You can build an ARM kernel on an x86-64 computer. This is called cross-compiling. Two variables control it:")
            CodeBlock(
                """ARCH            which architecture to build
CROSS_COMPILE   the start of the compiler's name

# 64-bit ARM with GCC (Debian, Ubuntu)
sudo apt install gcc-aarch64-linux-gnu
export ARCH=arm64
export CROSS_COMPILE=aarch64-linux-gnu-
make defconfig
make -j$(nproc)

# the same with Clang, which includes all targets
make ARCH=arm64 LLVM=1 defconfig
make ARCH=arm64 LLVM=1 -j$(nproc)"""
            )
            BodyText("Without ARCH, the build uses the architecture of your computer.")
        }
    }
    item {
        SectionCard(title = "Building Your Own Module") {
            CodeBlock(
                """make -C /path/to/arm64-kernel M=$(pwd) \
     ARCH=arm64 CROSS_COMPILE=aarch64-linux-gnu- \
     modules"""
            )
            BodyText("The path must lead to a kernel that was configured and built for ARM, in the version that the target runs. The headers of your own computer don't fit.")
        }
    }
    item {
        SectionCard(title = "Names, Names, Names") {
            CodeBlock(
                """uname -m    ARCH=            Folder        Compiler
i686        i386             arch/x86      i686-linux-gnu-
x86_64      x86_64 or x86    arch/x86      x86_64-linux-gnu-
armv7l      arm              arch/arm      arm-linux-
                                             gnueabihf-
aarch64     arm64            arch/arm64    aarch64-linux-gnu-
riscv64     riscv            arch/riscv    riscv64-linux-gnu-"""
            )
            BodyText("i386 and x86_64 are both accepted and lead to the same folder. aarch64 and arm64 are two names for the same thing, and so are amd64 and x86-64.")
        }
    }
    item {
        SectionCard(title = "What Did I Build?") {
            CodeBlock(
                """file mydrv.ko
# ELF 64-bit LSB relocatable, ARM aarch64, ...

modinfo mydrv.ko | grep vermagic
# vermagic: 7.4.0 SMP preempt mod_unload aarch64"""
            )
            BodyText("If the architecture is wrong, insmod fails with Invalid module format or Exec format error.")
        }
    }
    item {
        SectionCard(title = "Test Without the Hardware") {
            BodyText("QEMU can run a whole ARM system on your computer:")
            CodeBlock(
                """qemu-system-aarch64 -M virt -cpu cortex-a57 \
    -m 1G -nographic \
    -kernel arch/arm64/boot/Image \
    -initrd rootfs.cpio.gz -append "console=ttyAMA0""""
            )
            BodyText("It is slow compared to a real CPU, but good enough to see whether the code works. rootfs.cpio.gz is a small root file system that you prepare yourself.")
        }
    }
    item {
        SectionCard(title = "Finding the Hardware") {
            BodyText("Another difference that drivers meet: PCs describe their hardware with ACPI. Most ARM boards use a Device Tree, and ARM servers usually use ACPI. A platform driver can support both by filling in of_match_table and acpi_match_table. PCI and USB devices are found the same way everywhere.")
            Spacer(modifier = Modifier.height(8.dp))
            BodyText("More on this in the Device Trees & ACPI screen.")
        }
    }
}
