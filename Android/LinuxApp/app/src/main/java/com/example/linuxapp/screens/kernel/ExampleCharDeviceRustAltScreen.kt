package com.example.linuxapp.screens.kernel

import androidx.compose.runtime.Composable

private const val RUST_ALT_SOURCE = """// SPDX-License-Identifier: GPL-2.0
//! cyclic_rust_alt.rs - char device over a cyclic
//! buffer, registered with cdev, not miscdevice
//! Written for Linux 7.3 (LTS)

use core::ptr;
use kernel::{
    bindings,
    error::{from_err_ptr, from_result, to_result},
    module::this_module,
    prelude::*,
    uaccess::{UserPtr, UserSlice},
};

const DEVICE_NAME: &CStr = c"cyclic_rust_alt";
const CLASS_NAME: &CStr = c"cyclic_rust";
const RING_SIZE: usize = 4096;
const CHUNK: usize = 256;

module! {
    type: CyclicModule,
    name: "cyclic_rust_alt",
    authors: ["LinuxApp"],
    description: "Cyclic buffer char device (cdev)",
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

// ---------- The file operations ----------

/// Called by the kernel for read(2).
unsafe extern "C" fn cyclic_read(
    _file: *mut bindings::file,
    ubuf: *mut c_char,
    count: usize,
    _ppos: *mut bindings::loff_t,
) -> isize {
    from_result(|| {
        let user = UserPtr::from_ptr(ubuf.cast());
        let mut out = UserSlice::new(user, count).writer();
        let mut chunk = [0u8; CHUNK];
        let mut done = 0;

        while !out.is_empty() {
            let want = core::cmp::min(CHUNK, out.len());
            // Locked: ring -> chunk
            let n = with_ring(|r| r.pop(&mut chunk[..want]));
            if n == 0 {
                break; // ring is empty
            }
            // Unlocked: chunk -> user space
            if let Err(e) = out.write_slice(&chunk[..n]) {
                if done == 0 {
                    return Err(e);
                }
                break;
            }
            done += n;
        }
        Ok(done as isize) // 0 means end of file
    })
}

/// Called by the kernel for write(2).
unsafe extern "C" fn cyclic_write(
    _file: *mut bindings::file,
    ubuf: *const c_char,
    count: usize,
    _ppos: *mut bindings::loff_t,
) -> isize {
    from_result(|| {
        let user = UserPtr::from_ptr(ubuf.cast_mut().cast());
        let mut input = UserSlice::new(user, count).reader();
        let mut chunk = [0u8; CHUNK];
        let mut done = 0;

        while !input.is_empty() {
            let n = core::cmp::min(CHUNK, input.len());
            // Unlocked: user space -> chunk
            if let Err(e) = input.read_slice(&mut chunk[..n]) {
                if done == 0 {
                    return Err(e);
                }
                break;
            }
            // Locked: chunk -> ring
            with_ring(|r| r.push(&chunk[..n]));
            done += n;
        }
        Ok(done as isize)
    })
}

const FOPS: bindings::file_operations =
    bindings::file_operations {
        owner: this_module::<CyclicModule>().as_ptr(),
        read: Some(cyclic_read),
        write: Some(cyclic_write),
        ..pin_init::zeroed()
    };

const fn fops() -> &'static bindings::file_operations {
    &FOPS
}

// ---------- Registration ----------

/// Owns everything that was registered so far.
/// Dropping it undoes exactly those steps.
struct CharDevRegistration {
    devt: bindings::dev_t, // major + minor
    class: *mut bindings::class,
    cdev: *mut bindings::cdev,
    has_device: bool,
}

// SAFETY: The pointers are used only while loading
// and unloading, which never run at the same time.
unsafe impl Send for CharDevRegistration {}
// SAFETY: As above; there are no methods using &self.
unsafe impl Sync for CharDevRegistration {}

impl CharDevRegistration {
    fn new() -> Result<Self> {
        // 1. Reserve a major and one minor
        let mut devt: bindings::dev_t = 0;
        // SAFETY: devt is writable, the name is static.
        to_result(unsafe {
            bindings::alloc_chrdev_region(
                &mut devt,
                0,
                1,
                DEVICE_NAME.as_char_ptr(),
            )
        })?;

        // From here on, every `?` drops `reg`,
        // which cleans up the finished steps.
        let mut reg = Self {
            devt,
            class: ptr::null_mut(),
            cdev: ptr::null_mut(),
            has_device: false,
        };

        // 2. Create /sys/class/cyclic_rust
        // SAFETY: The name is a static C string.
        reg.class = from_err_ptr(unsafe {
            bindings::class_create(CLASS_NAME.as_char_ptr())
        })?;

        // 3. Connect the file operations
        // SAFETY: No requirements.
        let cdev = unsafe { bindings::cdev_alloc() };
        if cdev.is_null() {
            return Err(ENOMEM);
        }
        // SAFETY: cdev is valid and not shared yet.
        unsafe {
            (*cdev).owner =
                this_module::<CyclicModule>().as_ptr();
            (*cdev).ops = fops();
        }
        // SAFETY: cdev is ready, devt is reserved.
        let ret = unsafe { bindings::cdev_add(cdev, devt, 1) };
        if ret != 0 {
            // SAFETY: Drops our only reference, which
            // frees the cdev. It was never live.
            unsafe { bindings::kobject_put(&mut (*cdev).kobj) };
            return Err(Error::from_errno(ret));
        }
        reg.cdev = cdev;

        // 4. Ask udev for /dev/cyclic_rust_alt
        // SAFETY: class is valid; "%s" matches the one
        // extra argument, a static C string.
        from_err_ptr(unsafe {
            bindings::device_create(
                reg.class,
                ptr::null_mut(),
                devt,
                ptr::null_mut(),
                c"%s".as_char_ptr(),
                DEVICE_NAME.as_char_ptr(),
            )
        })?;
        reg.has_device = true;

        Ok(reg)
    }
}

impl Drop for CharDevRegistration {
    fn drop(&mut self) {
        // SAFETY: Each step is undone only if it
        // succeeded, once, in reverse order.
        unsafe {
            if self.has_device {
                bindings::device_destroy(self.class, self.devt);
            }
            if !self.cdev.is_null() {
                bindings::cdev_del(self.cdev);
            }
            if !self.class.is_null() {
                bindings::class_destroy(self.class);
            }
            bindings::unregister_chrdev_region(self.devt, 1);
        }
    }
}

// ---------- Load and unload ----------

struct CyclicModule {
    _reg: CharDevRegistration,
}

impl kernel::Module for CyclicModule {
    fn init(_module: &'static ThisModule) -> Result<Self> {
        // SAFETY: Called once, before the device exists.
        unsafe { RING_MUTEX.init() };
        // SAFETY: Called once, before the device exists.
        unsafe { RING_SPIN.init() };

        let reg = CharDevRegistration::new()?;
        pr_info!(
            "loaded, major = {}, lock = {}\n",
            reg.devt >> bindings::MINORBITS,
            if module_parameters::use_spinlock.value() {
                "spinlock"
            } else {
                "mutex"
            }
        );
        Ok(Self { _reg: reg })
    }
}

impl Drop for CyclicModule {
    fn drop(&mut self) {
        // _reg is dropped next, removing the device
        pr_info!("unloading\n");
    }
}"""

private const val RUST_ALT_MAKEFILE = """# Makefile (indent the recipe lines with a TAB)
obj-m := cyclic_rust_alt.o

# Path of the kernel you built with CONFIG_RUST=y
KDIR ?= /lib/modules/$(shell uname -r)/build

all:
	$(MAKE) -C $(KDIR) M=$(CURDIR) LLVM=1 modules

clean:
	$(MAKE) -C $(KDIR) M=$(CURDIR) LLVM=1 clean"""

@Composable
fun ExampleCharDeviceRustAltScreen(onBack: () -> Unit) {
    ModuleExampleScaffold(title = "Char Device In Rust (Alternative)", onBack = onBack) {
        item {
            SectionCard(title = "What This Module Does") {
                BodyText("The same cyclic buffer as Example Char Device In Rust, with the same locks and use_spinlock parameter. Only the registration differs: instead of MiscDeviceRegistration, it reserves its own major number and registers a cdev.\n\nThe device is /dev/cyclic_rust_alt, so both modules can be loaded together.")
            }
        }
        item {
            SectionCard(title = "There Is No Safe Rust API For This") {
                BodyText("The kernel's Rust library wraps miscdevice, but as of Linux 7.4 it has no wrapper for alloc_chrdev_region or cdev. New Rust char devices are expected to use miscdevice.\n\nThis module therefore calls the C functions directly through kernel::bindings, the automatically generated Rust declarations of the C API. Those calls are unsafe: the compiler cannot check that they are used correctly.\n\nTreat this example as a way to learn how the pieces fit. For a real Rust driver, prefer the miscdevice version. Kernel policy also discourages drivers from using bindings directly; the accepted way is to write a safe wrapper first.")
            }
        }
        item {
            SectionCard(title = "Which Kernel Version?") {
                CodeBlock(
                    """6.18 and older  will not work: Rust modules
                could not have parameters
6.19 to 7.2     not checked: the cdev functions
                may be missing from bindings
7.3 LTS         this listing
7.4             no edits found to be needed"""
                )
                BodyText("bindings contains only the C headers the kernel chose to include. From 7.3 on, linux/cdev.h arrives indirectly, through another header (fwctl.h). That is not a promise, so a later kernel could drop it.\n\nThe code was checked against the kernel source, but it has not been compiled or run. Expect to fix small details.")
            }
        }
        item {
            SectionCard(title = "cyclic_rust_alt.rs") {
                CodeBlock(RUST_ALT_SOURCE)
            }
        }
        item {
            SectionCard(title = "How It Works") {
                BodyText("extern \"C\" functions — the kernel calls cyclic_read and cyclic_write directly, so they must use the C calling convention and C types.")
                BodyText("\nfrom_result — lets the body use Rust's Result and turns an error into the negative number that C expects.")
                BodyText("\nUserSlice — the safe wrapper around copy_to_user and copy_from_user. It also tracks how many bytes are left.")
                BodyText("\nFOPS — the C file_operations table. pin_init::zeroed() leaves every other callback empty. owner keeps the module loaded while the device is open.")
                BodyText("\ncdev_alloc — allocates a cdev that the kernel frees by itself after the last user is gone.")
                BodyText("\nCharDevRegistration — remembers which steps succeeded. Its drop undoes them in reverse order, both when loading fails halfway and when the module is unloaded. In C this takes goto labels plus a separate exit function.")
            }
        }
        item {
            SectionCard(title = "Why Not cdev_device_add?") {
                BodyText("The C alternative uses the newer cdev_device_add(), which needs the cdev and the device inside one structure that you allocate, and a release callback to free it. In Rust that means much more unsafe code. With cdev_alloc() and device_create() the kernel owns both objects, so there is less to get wrong.")
            }
        }
        item {
            SectionCard(title = "What Does unsafe Mean Here?") {
                BodyText("Each unsafe block is a promise by the programmer, written down in its SAFETY comment. Here the main ones are:\n\n• Pointers passed to C are valid and live long enough\n• The device_create format string matches its arguments\n• Everything is undone exactly once, in the right order\n\nThe ring and its locks are still ordinary safe Rust. The unsafe code is only at the border with C.")
            }
        }
        item {
            SectionCard(title = "Build The Module") {
                BodyText("The kernel must be built with CONFIG_RUST=y. Installing the tools and building such a kernel is explained in Example Char Device In Rust, steps 1 and 2.\n\nPut cyclic_rust_alt.rs and this Makefile in one folder:")
                CodeBlock(RUST_ALT_MAKEFILE)
                CodeBlock(
                    """make
# or point at a specific kernel tree:
make KDIR=~/linux-7.3

modinfo ./cyclic_rust_alt.ko"""
                )
                BodyText("If the compiler reports that cdev_alloc or cdev_add is not found in bindings, your kernel's Rust bindings do not include linux/cdev.h.")
            }
        }
        item {
            SectionCard(title = "Load And Test") {
                CodeBlock(
                    """sudo insmod cyclic_rust_alt.ko
sudo dmesg | tail -1
# cyclic_rust_alt: loaded, major = 240, lock = mutex
# (your major may differ)

# The module has its own major number
grep cyclic /proc/devices
# 240 cyclic_rust_alt
ls /sys/class/cyclic_rust
# cyclic_rust_alt

echo "hello" | sudo tee /dev/cyclic_rust_alt
sudo cat /dev/cyclic_rust_alt
# hello

# Reload with a spinlock
sudo rmmod cyclic_rust_alt
sudo insmod cyclic_rust_alt.ko use_spinlock=1
sudo dmesg | tail -1
# cyclic_rust_alt: loaded, major = 240, lock = spinlock

sudo rmmod cyclic_rust_alt"""
                )
            }
        }
        item {
            SectionCard(title = "Compared With The miscdevice Version") {
                CodeBlock(
                    """Registration
  misc  one safe type from the kernel
  cdev  written by hand with unsafe

Callbacks
  misc  methods of a Rust trait
  cdev  extern "C" functions, raw pointers

Major number
  misc  shared major 10
  cdev  its own, chosen by the kernel

A mistake in registration
  misc  mostly caught by the compiler
  cdev  can crash the kernel, as in C"""
                )
            }
        }
    }
}
