package com.example.linuxapp.screens.kernel

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun BuildingLoadingTracingScreen(onBack: () -> Unit) {
    ModuleExampleScaffold(title = "Building, Loading, Tracing", onBack = onBack) {
        item {
            SectionCard(title = "Which Kernel Version Is Running?") {
                CodeBlock(
                    """uname -r
# Debian:  6.12.48+deb13-amd64
# Ubuntu:  6.8.0-85-generic
# Fedora:  6.17.4-200.fc42.x86_64
# Red Hat: 5.14.0-570.12.1.el9_6.x86_64
# (examples: your numbers will differ)

uname -a             # also build date and architecture
cat /proc/version    # also the compiler that built it"""
                )
                BodyText("The full string matters, not only 6.12. Everything after the numbers identifies one specific build by the distribution.")
                Spacer(modifier = Modifier.height(8.dp))
                BodyText("The distribution's version is something else. To see it:")
                CodeBlock("cat /etc/os-release")
                BodyText("After a kernel update, uname -r still shows the old kernel until you reboot.")
            }
        }
        item {
            SectionCard(title = "Why We Need The Kernel Headers") {
                BodyText("A Loadable Kernel Module is compiled outside the kernel, but it runs inside it. It must be built with the headers of the exact kernel that will load it. By default, that is the kernel that is running now.")
                Spacer(modifier = Modifier.height(8.dp))
                BodyText("The headers package contains:")
                BodyText("• The kernel's internal header files (linux/module.h, linux/fs.h ...). Structure layouts can change between versions and with the configuration.")
                BodyText("• The configuration this kernel was built with, and the headers generated from it.")
                BodyText("• The kbuild Makefiles and scripts that build the module.")
                BodyText("• Module.symvers: the exported symbols and their checksums.")
                Spacer(modifier = Modifier.height(8.dp))
                BodyText("It does not contain the kernel's full source code, and we do not need it.")
                Spacer(modifier = Modifier.height(8.dp))
                BodyText("Every module stores the version it was built for (vermagic). If it does not match, the kernel refuses to load it:")
                CodeBlock("insmod: ERROR: could not insert module hello.ko: Invalid module format")
            }
        }
        item {
            SectionCard(title = "Installing The Headers") {
                BodyText("Debian:")
                CodeBlock(
                    """sudo apt update
sudo apt install build-essential linux-headers-$(uname -r)

# Optional: also get headers with every kernel update
sudo apt install linux-headers-amd64"""
                )
                BodyText("Ubuntu:")
                CodeBlock(
                    """sudo apt update
sudo apt install build-essential linux-headers-$(uname -r)

# Optional: also get headers with every kernel update
sudo apt install linux-headers-generic"""
                )
                BodyText("Fedora and Red Hat Enterprise Linux (also Rocky and AlmaLinux):")
                CodeBlock(
                    """sudo dnf install gcc make elfutils-libelf-devel \
    kernel-devel-$(uname -r)"""
                )
                BodyText("Here the package is kernel-devel. The package named kernel-headers is something else: it has only the headers for user-space programs, and is not enough for building a module.")
                Spacer(modifier = Modifier.height(8.dp))
                BodyText("If the package is not found, the running kernel is probably older than the one in the repository. Update, reboot into the new kernel, and install again:")
                CodeBlock(
                    """# Debian, Ubuntu
sudo apt update && sudo apt full-upgrade

# Fedora, Red Hat
sudo dnf upgrade

sudo reboot"""
                )
            }
        }
        item {
            SectionCard(title = "Making Sure We Have Them") {
                BodyText("On any distribution, this directory must exist and contain a Makefile:")
                CodeBlock(
                    """ls /lib/modules/$(uname -r)/build/Makefile

# build is normally a link to the real directory:
readlink -f /lib/modules/$(uname -r)/build"""
                )
                BodyText("\"No such file or directory\" means that the headers for the running kernel are missing, even if headers for another version are installed.")
                Spacer(modifier = Modifier.height(8.dp))
                BodyText("Ask the package manager:")
                CodeBlock(
                    """# Debian, Ubuntu
dpkg -l linux-headers-$(uname -r)

# Fedora, Red Hat
rpm -q kernel-devel-$(uname -r)"""
                )
                BodyText("After building, check that the module matches the kernel. The first word must be the same as uname -r:")
                CodeBlock(
                    """modinfo -F vermagic hello.ko
uname -r"""
                )
            }
        }
        item {
            SectionCard(title = "Writing a Makefile") {
                BodyText("The kernel uses its own build system (kbuild). Your Makefile delegates to it:")
                CodeBlock(
                    """obj-m += hello.o

KDIR := /lib/modules/$(shell uname -r)/build
PWD  := $(shell pwd)

all:
	$(MAKE) -C $(KDIR) M=$(PWD) modules

clean:
	$(MAKE) -C $(KDIR) M=$(PWD) clean"""
                )
                Spacer(modifier = Modifier.height(8.dp))
                BodyText("obj-m tells kbuild to build hello.o as an out-of-tree module.")
                BodyText("-C \$(KDIR) changes to the kernel source directory which contains the build rules.")
                BodyText("M=\$(PWD) tells kbuild where your module source lives.")
                Spacer(modifier = Modifier.height(4.dp))
                BodyText("For a module from multiple source files:")
                CodeBlock(
                    """obj-m += mymodule.o
mymodule-objs := main.o utils.o ops.o"""
                )
            }
        }
        item {
            SectionCard(title = "Compiling") {
                BodyText("With the matching headers installed (see above), build the module in its own directory:")
                CodeBlock("make")
                Spacer(modifier = Modifier.height(8.dp))
                BodyText("Output files created:")
                CodeBlock(
                    """hello.ko        ← the module itself
hello.o         ← intermediate object
hello.mod.c     ← generated glue code
hello.mod.o
Module.symvers  ← exported symbol versions
modules.order"""
                )
                Spacer(modifier = Modifier.height(8.dp))
                CodeBlock("make clean")
            }
        }
        item {
            SectionCard(title = "Loading & Unloading") {
                BodyText("Load directly from a .ko file:")
                CodeBlock("sudo insmod hello.ko")
                Spacer(modifier = Modifier.height(8.dp))
                BodyText("Load with parameters:")
                CodeBlock("sudo insmod hello.ko my_count=5 my_name=\"test\"")
                Spacer(modifier = Modifier.height(8.dp))
                BodyText("Unload (by name, no .ko extension):")
                CodeBlock("sudo rmmod hello")
                Spacer(modifier = Modifier.height(8.dp))
                BodyText("List all loaded modules:")
                CodeBlock("lsmod")
                Spacer(modifier = Modifier.height(8.dp))
                BodyText("Show module metadata (license, author, params, dependencies):")
                CodeBlock("modinfo hello.ko")
                Spacer(modifier = Modifier.height(8.dp))
                BodyText("Load via modprobe (resolves dependencies, reads /etc/modprobe.d/):")
                CodeBlock(
                    """sudo mkdir -p /lib/modules/$(uname -r)/extra
sudo cp hello.ko /lib/modules/$(uname -r)/extra/
sudo depmod
sudo modprobe hello"""
                )
            }
        }
        item {
            SectionCard(title = "Tracing The Module") {
                BodyText("View kernel messages from printk:")
                CodeBlock(
                    """sudo dmesg | tail -20
sudo dmesg -w            # follow in real time

# The same messages through systemd's journal:
sudo journalctl -k -f"""
                )
                BodyText("Many distributions allow only root to read the kernel log, so these commands use sudo.")
                Spacer(modifier = Modifier.height(8.dp))
                BodyText("pr_debug() messages are hidden by default. If the kernel has CONFIG_DYNAMIC_DEBUG, turn them on for one module while it is loaded:")
                CodeBlock(
                    """echo 'module hello +p' | \
    sudo tee /sys/kernel/debug/dynamic_debug/control

# and off again:
echo 'module hello -p' | \
    sudo tee /sys/kernel/debug/dynamic_debug/control"""
                )
                BodyText("See the state of a loaded module:")
                CodeBlock(
                    """lsmod | grep hello
ls /sys/module/hello/
cat /sys/module/hello/refcnt      # how many users it has"""
                )
                BodyText("For function tracing, kprobes and debuggers, see Linux Symbols, Tracing and Debugging.")
            }
        }
    }
}
