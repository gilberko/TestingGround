package com.example.linuxapp.screens.kernel

import androidx.compose.runtime.Composable

private const val RUST_SOURCE = """// SPDX-License-Identifier: GPL-2.0
//! cyclic_rust.rs - char device over a cyclic buffer
//! Written for Linux 7.3 (LTS)

use kernel::{
    fs::{File, Kiocb},
    iov::{IovIterDest, IovIterSource},
    miscdevice::{
        MiscDevice, MiscDeviceOptions,
        MiscDeviceRegistration,
    },
    prelude::*,
};

const RING_SIZE: usize = 4096;
const CHUNK: usize = 256;

module! {
    type: CyclicModule,
    name: "cyclic_rust",
    authors: ["LinuxApp"],
    description: "Cyclic buffer char device",
    license: "GPL",
    params: {
        use_spinlock: bool {
            default: false,
            description: "true=spinlock, false=mutex",
        },
    },
}

// ---------- The cyclic buffer ----------

struct Ring {
    buf: [u8; RING_SIZE],
    tail: usize, // index of the oldest byte
    len: usize,  // number of stored bytes
}

impl Ring {
    const fn new() -> Self {
        Ring { buf: [0; RING_SIZE], tail: 0, len: 0 }
    }

    /// Store bytes, overwriting the oldest when full.
    fn push(&mut self, data: &[u8]) {
        for &byte in data {
            let head = (self.tail + self.len) % RING_SIZE;
            self.buf[head] = byte;
            if self.len < RING_SIZE {
                self.len += 1;
            } else {
                self.tail = (self.tail + 1) % RING_SIZE;
            }
        }
    }

    /// Remove up to out.len() bytes, oldest first.
    fn pop(&mut self, out: &mut [u8]) -> usize {
        let n = core::cmp::min(out.len(), self.len);
        for slot in &mut out[..n] {
            *slot = self.buf[self.tail];
            self.tail = (self.tail + 1) % RING_SIZE;
        }
        self.len -= n;
        n
    }
}

// ---------- The two locks ----------
// Each lock owns its own Ring. Only the one chosen
// at load time is ever used.

kernel::sync::global_lock! {
    // SAFETY: Initialized in init() before first use.
    unsafe(uninit) static RING_MUTEX: Mutex<Ring> =
        Ring::new();
}

kernel::sync::global_lock! {
    // SAFETY: Initialized in init() before first use.
    unsafe(uninit) static RING_SPIN: SpinLock<Ring> =
        Ring::new();
}

/// Run `f` on the ring while holding the chosen lock.
/// `f` must not sleep: the lock may be a spinlock.
fn with_ring<R>(f: impl FnOnce(&mut Ring) -> R) -> R {
    if module_parameters::use_spinlock.value() {
        let mut guard = RING_SPIN.lock();
        f(&mut guard)
    } else {
        let mut guard = RING_MUTEX.lock();
        f(&mut guard)
    }
    // the guard is dropped here = unlock
}

// ---------- The char device ----------

#[allow(dead_code)] // only used as a type
struct CyclicDevice;

#[vtable]
impl MiscDevice for CyclicDevice {
    type Ptr = (); // no per-open-file data

    fn open(
        _file: &File,
        _misc: &MiscDeviceRegistration<Self>,
    ) -> Result<Self::Ptr> {
        Ok(())
    }

    fn read_iter(
        _kiocb: Kiocb<'_, Self::Ptr>,
        iov: &mut IovIterDest<'_>,
    ) -> Result<usize> {
        let mut chunk = [0u8; CHUNK];
        let mut done = 0;

        while !iov.is_empty() {
            let want = core::cmp::min(CHUNK, iov.len());
            // Locked: ring -> chunk
            let n = with_ring(|r| r.pop(&mut chunk[..want]));
            if n == 0 {
                break; // ring is empty
            }
            // Unlocked: chunk -> user space
            let copied = iov.copy_to_iter(&chunk[..n]);
            done += copied;
            if copied < n {
                if done == 0 {
                    return Err(EFAULT);
                }
                break;
            }
        }
        Ok(done) // 0 means end of file
    }

    fn write_iter(
        _kiocb: Kiocb<'_, Self::Ptr>,
        iov: &mut IovIterSource<'_>,
    ) -> Result<usize> {
        let mut chunk = [0u8; CHUNK];
        let mut done = 0;

        while !iov.is_empty() {
            // Unlocked: user space -> chunk
            let n = iov.copy_from_iter(&mut chunk);
            if n == 0 {
                if done == 0 {
                    return Err(EFAULT);
                }
                break;
            }
            // Locked: chunk -> ring
            with_ring(|r| r.push(&chunk[..n]));
            done += n;
        }
        Ok(done)
    }
}

// ---------- Load and unload ----------

#[pin_data(PinnedDrop)]
struct CyclicModule {
    #[pin]
    _misc: MiscDeviceRegistration<CyclicDevice>,
}

impl kernel::InPlaceModule for CyclicModule {
    fn init(
        _module: &'static ThisModule,
    ) -> impl PinInit<Self, Error> {
        // SAFETY: Called once, before the device exists.
        unsafe { RING_MUTEX.init() };
        // SAFETY: Called once, before the device exists.
        unsafe { RING_SPIN.init() };

        pr_info!(
            "loaded, lock = {}\n",
            if module_parameters::use_spinlock.value() {
                "spinlock"
            } else {
                "mutex"
            }
        );

        let options = MiscDeviceOptions {
            name: c"cyclic_rust",
        };
        try_pin_init!(Self {
            _misc <- MiscDeviceRegistration::register(options),
        })
    }
}

#[pinned_drop]
impl PinnedDrop for CyclicModule {
    fn drop(self: Pin<&mut Self>) {
        // _misc is dropped next, removing the device
        pr_info!("unloading\n");
    }
}"""

private const val RUST_74_CHANGES = """// 1. The device type is now real shared data
#[pin_data]
struct CyclicDevice {}

// 2. "Ptr" was renamed to "File"
type File = ();
//    ...so also write Self::File in open(),
//    read_iter() and write_iter()

// 3. register() is unsafe and takes the shared data
try_pin_init!(Self {
    // SAFETY: Stored in the module and dropped on
    // unload; mem::forget() is never called on it.
    _misc <- unsafe {
        MiscDeviceRegistration::register(
            options,
            try_pin_init!(CyclicDevice {}),
        )
    },
})"""

private const val RUST_OLD_CHANGES = """// 1. Only integer parameters exist: use u8
use_spinlock: u8 {
    default: 0,
    description: "1=spinlock, 0=mutex",
},

// 2. value() returns a reference: dereference it
if *module_parameters::use_spinlock.value() != 0 {"""

private const val RUST_MAKEFILE = """# Makefile (indent the recipe lines with a TAB)
obj-m := cyclic_rust.o

# Path of the kernel you built with CONFIG_RUST=y
KDIR ?= /lib/modules/$(shell uname -r)/build

all:
	$(MAKE) -C $(KDIR) M=$(CURDIR) LLVM=1 modules

clean:
	$(MAKE) -C $(KDIR) M=$(CURDIR) LLVM=1 clean"""

@Composable
fun ExampleCharDeviceRustScreen(onBack: () -> Unit) {
    ModuleExampleScaffold(title = "Char Device In Rust", onBack = onBack) {
        item {
            SectionCard(title = "What This Module Does") {
                BodyText("It creates /dev/cyclic_rust, a char device backed by a 4096-byte cyclic (ring) buffer in the kernel.\n\n• Writing stores bytes. When the buffer is full, the oldest bytes are overwritten.\n• Reading removes the oldest bytes and returns them. An empty buffer returns 0 (end of file), so cat finishes instead of hanging.\n• The buffer is shared by everyone who opens the device, so one process can write and another can read.\n• The load parameter use_spinlock chooses the lock that protects the buffer: a mutex (default) or a spinlock.")
            }
        }
        item {
            SectionCard(title = "Which Kernel Version?") {
                BodyText("The kernel's internal Rust API is not stable and changes between releases. This listing is written for Linux 7.3 LTS.")
                CodeBlock(
                    """6.18 and older  will not work: Rust modules
                could not have parameters
6.19 to 7.2     needs small edits (below)
7.3 LTS         this listing
7.4             needs small edits (below)"""
                )
                BodyText("The code was checked against the kernel source of these versions, but it has not been compiled or run. Expect to fix small details if your kernel differs.")
            }
        }
        item {
            SectionCard(title = "cyclic_rust.rs") {
                CodeBlock(RUST_SOURCE)
            }
        }
        item {
            SectionCard(title = "How It Works") {
                BodyText("module! — declares the module's name, license and parameters. Parameters are read through module_parameters::<name>.value().")
                BodyText("\nglobal_lock! — creates a static lock that owns its data. The Ring can only be reached through lock(), so forgetting to lock is a compile error. In C it is a silent bug.")
                BodyText("\nwith_ring() — the only place that knows which lock is in use. The guard returned by lock() unlocks automatically when it goes out of scope.")
                BodyText("\nMiscDevice — a trait whose methods become the C file_operations. #[vtable] fills in only the methods you implemented.")
                BodyText("\nMiscDeviceRegistration — registers the device when created and removes it when dropped. That is why there is no explicit cleanup function. Example Char Device In Rust (Alternative) shows the same module without miscdevice.")
            }
        }
        item {
            SectionCard(title = "Why Copy Through A Small Chunk?") {
                BodyText("Copying to or from user space can hit a page that is not in memory, and then the kernel sleeps until it is loaded. Sleeping is allowed while holding a mutex, but it is a bug while holding a spinlock.")
                CodeBlock(
                    """write:  user -> chunk   (no lock, may sleep)
        chunk -> ring   (locked, never sleeps)

read:   ring -> chunk   (locked, never sleeps)
        chunk -> user   (no lock, may sleep)"""
                )
                BodyText("Both locks use this same path, so the only difference between them is the lock itself.\n\nTwo consequences: large writes from several processes can be mixed in 256-byte pieces, and bytes already taken from the ring are lost if the copy to the reader fails.")
            }
        }
        item {
            SectionCard(title = "Mutex Or Spinlock?") {
                BodyText("Mutex — a waiting thread may sleep, letting others use the CPU. Good for longer work, but only usable where sleeping is allowed.\n\nSpinlock — a waiting thread loops until the lock is free. Good for very short work. Needed when the data is also used from interrupt context (which also requires the interrupt-disabling variants).\n\nThis module only runs in process context, so a mutex is the natural default.")
            }
        }
        item {
            SectionCard(title = "Kernel Flags You Need") {
                BodyText("Yes, a special flag is needed: the kernel must be built with Rust support. Installing a Rust compiler is not enough.")
                CodeBlock(
                    """CONFIG_MODULES=y
CONFIG_RUST=y     # General setup -> Rust support

# Check the kernel you are running:
grep CONFIG_RUST= /boot/config-$(uname -r)
# or, on some systems:
zgrep CONFIG_RUST= /proc/config.gz"""
                )
                BodyText("The Rust option is hidden in menuconfig until its requirements are met. Common blockers:\n\n• No suitable rustc, bindgen or Rust library source found\n• Structure layout randomization is on (RANDSTRUCT)\n• MODVERSIONS is on without GENDWARFKSYMS\n\nNeither the mutex nor the spinlock needs a flag. For testing, CONFIG_PROVE_LOCKING and CONFIG_DEBUG_ATOMIC_SLEEP help to catch locking mistakes.")
            }
        }
        item {
            SectionCard(title = "Step 1: Install The Tools") {
                BodyText("Linux 7.3 and 7.4 need at least rustc 1.85 (on x86 and arm64) and bindgen 0.71.1, plus the Rust library source and LLVM/Clang.")
                CodeBlock(
                    """# Debian / recent Ubuntu
sudo apt install rustc rust-src bindgen \
    clang llvm lld make flex bison bc \
    libssl-dev libelf-dev

# Fedora
sudo dnf install rust rust-src bindgen-cli \
    clang llvm lld make flex bison bc \
    openssl-devel elfutils-libelf-devel

# Check the versions you got
rustc --version
bindgen --version"""
                )
                BodyText("If your distribution's versions are too old, install Rust with rustup. On Ubuntu you may also need to set RUST_LIB_SRC, as described in the kernel's Documentation/rust/quick-start.rst.")
            }
        }
        item {
            SectionCard(title = "Step 2: Build A Kernel With Rust") {
                BodyText("Skip this if your kernel already has CONFIG_RUST=y and its headers package includes the Rust files.")
                CodeBlock(
                    """cd ~/linux-7.3

# Is the toolchain good enough? If not, this says why
make LLVM=1 rustavailable

# Start from your current configuration
cp /boot/config-$(uname -r) .config
scripts/config --enable RUST
make LLVM=1 olddefconfig

# Must print CONFIG_RUST=y
grep CONFIG_RUST= .config

make LLVM=1 -j$(nproc)
sudo make LLVM=1 modules_install
sudo make LLVM=1 install
sudo reboot"""
                )
                BodyText("If the grep prints nothing, one of the blockers above is still active. Use make LLVM=1 menuconfig and search for RUST with the / key to see which.")
            }
        }
        item {
            SectionCard(title = "Step 3: Build The Module") {
                BodyText("Put cyclic_rust.rs and this Makefile in one folder:")
                CodeBlock(RUST_MAKEFILE)
                CodeBlock(
                    """make
# or point at a specific kernel tree:
make KDIR=~/linux-7.3

modinfo ./cyclic_rust.ko"""
                )
                BodyText("Use exactly the same rustc that built the kernel. Rust's compiled metadata only works with the compiler version that produced it. Cargo is not used: the kernel build system calls rustc directly.")
            }
        }
        item {
            SectionCard(title = "Step 4: Load And Test") {
                CodeBlock(
                    """# Load with a mutex (default)
sudo insmod cyclic_rust.ko
sudo dmesg | tail -1
# cyclic_rust: loaded, lock = mutex

# Write, then read back
echo "hello" | sudo tee /dev/cyclic_rust
echo "world" | sudo tee /dev/cyclic_rust
sudo cat /dev/cyclic_rust
# hello
# world

# Reading removed the data: prints nothing
sudo cat /dev/cyclic_rust

# Reload with a spinlock
sudo rmmod cyclic_rust
sudo insmod cyclic_rust.ko use_spinlock=1
sudo dmesg | tail -1
# cyclic_rust: loaded, lock = spinlock

# Overflow: write 5000 bytes, 4096 remain
head -c 5000 /dev/zero | \
    sudo tee /dev/cyclic_rust > /dev/null
sudo cat /dev/cyclic_rust | wc -c
# 4096

sudo rmmod cyclic_rust"""
                )
                BodyText("The lock cannot be changed while the module is loaded. Rust parameters also do not appear under /sys/module, so dmesg is the way to see which one is active.")
            }
        }
        item {
            SectionCard(title = "Edits For Linux 7.4") {
                CodeBlock(RUST_74_CHANGES)
            }
        }
        item {
            SectionCard(title = "Edits For Linux 6.19 To 7.2") {
                CodeBlock(RUST_OLD_CHANGES)
                BodyText("Change both places that read the parameter.\n\nWarning: in these versions the Rust misc device does not hold a reference on its module. Unloading it while a program has the device open can crash the kernel, so close every user before rmmod. This was fixed by 7.3.")
            }
        }
        item {
            SectionCard(title = "Common Errors") {
                BodyText("can't find crate for `kernel` — the kernel tree was not built with CONFIG_RUST=y, or the headers package lacks the Rust files.")
                BodyText("\nfound crate compiled by an incompatible version of rustc — your rustc differs from the one that built the kernel.")
                BodyText("\ninsmod: Invalid module format — the module was built for a different kernel. Rebuild it against the running one.")
                BodyText("\ninsmod: Key was rejected by service — Secure Boot requires signed modules. Sign the module or test in a virtual machine.")
                BodyText("\nPermission denied on the device — it belongs to root by default. Use sudo, or add a udev rule.")
            }
        }
    }
}
