package com.example.linuxapp.screens.kernel

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

private val DRIVER_MMAP_TABS = listOf(
    SectionTab("Overview") { overviewTab() },
    SectionTab("Map Kernel Pages") { kernelPagesTab() },
    SectionTab("Map Hardware (MMIO)") { mmioTab() },
    SectionTab("mmap_prepare") { mmapPrepareTab() },
    SectionTab("File Reference Count") { refCountTab() }
)

@Composable
fun DriverMmapScreen(onBack: () -> Unit) {
    TabbedSectionScreen(title = "Driver mmap() Implementation", onBack = onBack, tabs = DRIVER_MMAP_TABS)
}

@Composable
private fun Gap() = Spacer(Modifier.height(8.dp))

private fun LazyListScope.overviewTab() {
    item {
        SectionCard(title = "What It Is") {
            BodyText("A kernel driver can implement the .mmap file operation to let a user-space process map kernel or hardware memory directly, with no copy_to_user(). This is the zero-copy path used by frame buffers, GPU drivers, packet capture and UIO drivers.")
            Gap()
            BodyText("For the user side of mmap(), see Linux Kernel Mode Programming → Memory Management.")
        }
    }
    item {
        SectionCard(title = "Which Drivers Implement It") {
            BodyText(
                "Any char device that needs to share a memory region with user space:\n" +
                "• Hardware MMIO registers (PCI BARs): map the physical address of device registers\n" +
                "• DMA buffers: map a contiguous kernel-allocated buffer (dma_mmap_coherent)\n" +
                "• Frame buffers (/dev/fb0): map video memory\n" +
                "• GPU drivers (DRM/KMS): map command rings, VRAM\n" +
                "• UIO (user-space I/O) drivers\n" +
                "• Shared-memory helpers (DMA-BUF heaps)"
            )
        }
    }
    item {
        SectionCard(title = "The mmap File Operation") {
            BodyText("The kernel calls .mmap(filp, vma) after it has already created a vm_area_struct (VMA) for the requested range. The driver's job is to populate that VMA.")
            CodeBlock(
                """static const struct file_operations mydev_fops = {
    .owner = THIS_MODULE,
    .open  = mydev_open,
    .mmap  = mydev_mmap,   /* <-- our hook */
};"""
            )
            CodeBlock(
                """What to map                 Function
one page of kernel memory   vm_insert_page()
a vmalloc_user() buffer     remap_vmalloc_range()
a dma_alloc_coherent()      dma_mmap_coherent()
  buffer
device registers            vm_iomap_memory()
                            remap_pfn_range()
pages on demand, at the     vm_ops->fault
  first access"""
            )
            BodyText("The code on these tabs was checked against the Linux 7.4 source, but not compiled or run.")
        }
    }
}

private fun LazyListScope.kernelPagesTab() {
    item {
        SectionCard(title = "Map a Single Kernel Page") {
            BodyText("The driver allocates one page at module init with get_zeroed_page(), then maps it into the user VMA on each mmap() call. Kernel and user space share the same physical page, so writes from either side are visible to the other.")
            CodeBlock(
                """static unsigned long buf_page;   /* kernel address */

static int __init mydev_init(void)
{
    buf_page = get_zeroed_page(GFP_KERNEL);
    if (!buf_page)
        return -ENOMEM;
    /* ... register char device ... */
    return 0;
}

static int mydev_mmap(struct file *filp,
                      struct vm_area_struct *vma)
{
    unsigned long size = vma->vm_end - vma->vm_start;

    if (size > PAGE_SIZE || vma->vm_pgoff != 0)
        return -EINVAL;

    /* can't grow with mremap(), not in core dumps */
    vm_flags_set(vma, VM_DONTEXPAND | VM_DONTDUMP);

    /* insert the physical page into the user VMA */
    return vm_insert_page(vma, vma->vm_start,
                          virt_to_page((void *)buf_page));
}

static void __exit mydev_exit(void)
{
    /* ... unregister char device ... */
    free_page(buf_page);
}"""
            )
            BodyText("vm_insert_page() takes a reference on the page, so the page itself can't disappear while it is mapped.")
        }
    }
    item {
        SectionCard(title = "The User Program") {
            CodeBlock(
                """int fd = open("/dev/mydev", O_RDWR);
char *shared = mmap(NULL, 4096, PROT_READ | PROT_WRITE,
                    MAP_SHARED, fd, 0);
if (shared == MAP_FAILED) { /* error */ }

/* shared[0] and the first byte at buf_page are now
   the same physical byte */
shared[0] = 42;"""
            )
            BodyText("Use MAP_SHARED. With MAP_PRIVATE the first write creates a private copy, and the kernel never sees it.")
        }
    }
    item {
        SectionCard(title = "Not with kmalloc Memory") {
            BodyText("Don't pass a kmalloc() buffer to vm_insert_page(). Its page belongs to the SLUB allocator, and the function rejects it with -EINVAL. It would also be a security hole: the page contains unrelated kernel objects next to yours, and the user would see them.")
            Gap()
            BodyText("The rule: map only whole pages that you allocated as pages, and zero them first.")
        }
    }
    item {
        SectionCard(title = "Map a Larger Buffer") {
            BodyText("vmalloc_user() returns zeroed memory that is allowed to be mapped, and remap_vmalloc_range() maps it all. It also checks the size and offset for you.")
            CodeBlock(
                """#include <linux/vmalloc.h>

#define BUF_SIZE (64 * PAGE_SIZE)
static void *buf;

/* init */
buf = vmalloc_user(BUF_SIZE);
if (!buf)
    return -ENOMEM;

static int mydev_mmap(struct file *filp,
                      struct vm_area_struct *vma)
{
    return remap_vmalloc_range(vma, buf, vma->vm_pgoff);
}

/* exit */
vfree(buf);"""
            )
            BodyText("Both sides now access the buffer at the same time. You still need a protocol: indexes, memory barriers, and a way to wake the other side.")
        }
    }
}

private fun LazyListScope.mmioTab() {
    item {
        SectionCard(title = "Mapping MMIO (Hardware Registers)") {
            BodyText("Device registers are not RAM. The driver maps their physical address, with caching turned off. remap_pfn_range() takes a page frame number, which is the physical address shifted right by PAGE_SHIFT.")
            CodeBlock(
                """static int mydev_mmap(struct file *filp,
                      struct vm_area_struct *vma)
{
    /* e.g. from pci_resource_start() and _len() */
    unsigned long phys = MMIO_BASE_PHYS;
    unsigned long size = vma->vm_end - vma->vm_start;

    /* Without this check, a process could map
       physical memory beyond the device! */
    if (vma->vm_pgoff != 0 || size > MMIO_SIZE)
        return -EINVAL;

    vma->vm_page_prot = pgprot_noncached(vma->vm_page_prot);

    return remap_pfn_range(vma, vma->vm_start,
                           phys >> PAGE_SHIFT,
                           size, vma->vm_page_prot);
}"""
            )
            BodyText("size comes from the user. A missing check here is a classic driver vulnerability.")
        }
    }
    item {
        SectionCard(title = "Simpler: vm_iomap_memory()") {
            BodyText("It takes the start and length of the device area, and checks the size and offset of the request by itself.")
            CodeBlock(
                """static int mydev_mmap(struct file *filp,
                      struct vm_area_struct *vma)
{
    vma->vm_page_prot = pgprot_noncached(vma->vm_page_prot);
    return vm_iomap_memory(vma, MMIO_BASE_PHYS, MMIO_SIZE);
}"""
            )
        }
    }
}

private fun LazyListScope.mmapPrepareTab() {
    item {
        SectionCard(title = "The New Callback") {
            BodyText("Linux 6.17 introduced .mmap_prepare as the replacement for .mmap, which the kernel documentation now calls deprecated. .mmap still works in 7.4, and many drivers use it. A driver sets one of the two, not both.")
            Gap()
            BodyText("The difference: .mmap receives a VMA that already exists and can do anything to it. .mmap_prepare runs earlier. It gets only a description, fills in what it wants, and the kernel does the work. That is safer, and lets the kernel merge neighboring mappings.")
        }
    }
    item {
        SectionCard(title = "Example: Device Registers") {
            CodeBlock(
                """static int mydev_mmap_prepare(struct vm_area_desc *desc)
{
    desc->page_prot = pgprot_noncached(desc->page_prot);

    /* the kernel checks the size and maps it later */
    mmap_action_simple_ioremap(desc, MMIO_BASE_PHYS,
                               MMIO_SIZE);
    return 0;
}

static const struct file_operations mydev_fops = {
    .owner        = THIS_MODULE,
    .open         = mydev_open,
    .mmap_prepare = mydev_mmap_prepare,
};"""
            )
            BodyText("This helper exists since Linux 7.1. For ordinary pages, also since 7.1, there is mmap_action_map_kernel_pages_full(desc, pages).")
        }
    }
    item {
        SectionCard(title = "The Rule") {
            BodyText("Don't allocate anything or take a reference inside .mmap_prepare. The mapping may still fail, or be merged into an existing one, and you wouldn't be told. If you need something per mapping, do it in the new vm_ops->mapped callback, and undo it in vm_ops->close.")
        }
    }
}

private fun LazyListScope.refCountTab() {
    item {
        SectionCard(title = "Does mmap() Change the Reference Count?") {
            BodyText("Yes. If you open a device and call mmap() on the descriptor, the mapping keeps its own reference to the open file. It is released when the mapping disappears, not when you call close().")
            Gap()
            BodyText("To be exact: the counter doesn't belong to the file descriptor. The descriptor is only a number, an index in the process's table. The counter is in the kernel object behind it, struct file.")
        }
    }
    item {
        SectionCard(title = "Step by Step") {
            CodeBlock(
                """                                    references to
                                    struct file
fd = open("/dev/mydev", O_RDWR);         1
      the descriptor table holds it

p = mmap(NULL, 4096, ..., fd, 0);        2
      the mapping (VMA) holds it too

close(fd);                               1
      p still works!

p[0] = 1;       /* fine */               1

munmap(p, 4096);                         0
      now the driver's .release() runs"""
            )
            BodyText("Closing the descriptor right after mmap() is therefore legal and common.")
        }
    }
    item {
        SectionCard(title = "Inside the Kernel") {
            CodeBlock(
                """mmap(fd)
  file = fget(fd)               +1  temporary, for the
                                    duration of the call
  create the VMA
    vma->vm_file = file
    get_file(file)              +1  kept by the VMA
  driver's .mmap(file, vma)
  fput(file)                    -1  the temporary one

munmap()
  remove_vma(vma)
    vma->vm_ops->close(vma)         if the driver set it
    fput(vma->vm_file)          -1  the VMA's reference"""
            )
            BodyText("The kernel does all of this. A driver doesn't call get_file() in its mmap function.")
        }
    }
    item {
        SectionCard(title = "When Is the Mapping's Reference Dropped?") {
            BodyText("• munmap() of the entire range")
            BodyText("• The process exits or is killed: all of its mappings are removed")
            BodyText("• execve(): the old address space is discarded")
            BodyText("• Another mmap() with MAP_FIXED replaces it")
            Gap()
            BodyText("close() does not drop it.")
        }
    }
    item {
        SectionCard(title = "One Reference per VMA") {
            BodyText("The number of references follows the number of VMAs, not the number of mmap() calls:")
            CodeBlock(
                """munmap() of the middle       1 VMA becomes 2      +1
munmap() of one end          still 1 VMA           0
mprotect() of the middle     1 VMA becomes 3      +2
two VMAs are merged          2 become 1           -1
fork()                       the child gets a copy of
                             each VMA (+1 each), and of
                             each descriptor (+1 each)"""
            )
            BodyText("After fork(), the file therefore stays open until both the parent and the child have closed and unmapped it. A driver can exclude a mapping from fork() with VM_DONTCOPY, and a program can do it with madvise(MADV_DONTFORK).")
        }
    }
    item {
        SectionCard(title = "Counting Mappings in the Driver") {
            BodyText("The file's reference count protects the file. If the driver has something of its own per mapping, for example a buffer that must not be resized while it is mapped, it counts with vm_operations:")
            CodeBlock(
                """static void my_vma_open(struct vm_area_struct *vma)
{
    struct my_buf *b = vma->vm_private_data;

    atomic_inc(&b->mappings);     /* fork or split */
}

static void my_vma_close(struct vm_area_struct *vma)
{
    struct my_buf *b = vma->vm_private_data;

    atomic_dec(&b->mappings);
}

static const struct vm_operations_struct my_vm_ops = {
    .open  = my_vma_open,
    .close = my_vma_close,
};

/* in .mmap, after everything succeeded */
vma->vm_private_data = b;
vma->vm_ops = &my_vm_ops;
my_vma_open(vma);     /* NOT called for the first mapping! */"""
            )
            BodyText("The kernel calls .open when a VMA is copied or split, but not at the first mmap(). That is why the driver calls it by itself.")
        }
    }
    item {
        SectionCard(title = "What This Means for a Driver") {
            BodyText("• .release() runs when the last reference is gone. That can be long after close(). Don't write a driver that assumes close() means the user has finished.")
            Gap()
            BodyText("• Memory freed in .release() is safe from this file's mappings, since a mapping would have kept the file alive. Memory freed in an ioctl or in .flush is not.")
            Gap()
            BodyText("• If you need to know about every close(), there is .flush(). It is called on each close() of a descriptor, even if other references remain.")
            Gap()
            BodyText("• The open file also holds a reference to the module, if .owner = THIS_MODULE is set. So rmmod fails with \"Module is in use\" as long as a mapping exists, even with no open descriptors.")
            Gap()
            BodyText("• The device itself may still vanish, for example an unplugged USB device. The reference keeps the struct file alive, not the hardware. Such a driver removes the mappings with unmap_mapping_range().")
        }
    }
    item {
        SectionCard(title = "See It Yourself") {
            CodeBlock(
                """# After open + mmap + close:
ls -l /proc/PID/fd            # the device is not here
grep mydev /proc/PID/maps     # but it is here
lsmod | grep mydev            # and "used by" is not 0
sudo lsof /dev/mydev          # shows it as "mem" """
            )
            BodyText("How reference counting works for all open files (dup, fork, sockets and more) is explained in Linux Kernel Mode Programming → VFS, tab File Lifetime.")
        }
    }
}
