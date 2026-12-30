package com.example.linuxapp.screens.kernel

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/** Shared by Kernel Memory Access and Execution Context - Working With User Memory. */
internal fun LazyListScope.pinningUserPagesCards() {
    item {
        SectionCard(title = "What Is Pinning?") {
            BodyText("A user address is valid only inside its process. But behind it there is a physical page, and the kernel can access a physical page from ANY context. Pinning means: find the pages behind a user buffer, and take a special reference so they are not freed, swapped out or moved while we use them.")
            CodeBlock(
                """user address 0x7f12_3000      only meaningful in process A
        | pin_user_pages_fast()   (called in A's context)
        v
struct page *pages[]          meaningful everywhere
        | kmap_local_page()
        v
kernel address                usable in a kthread or worker"""
            )
        }
    }
    item {
        SectionCard(title = "Pin, Use, Unpin") {
            CodeBlock(
                """#include <linux/mm.h>

int  pin_user_pages_fast(unsigned long start, int nr_pages,
                         unsigned int gup_flags,
                         struct page **pages);

void unpin_user_pages(struct page **pages, unsigned long npages);
void unpin_user_pages_dirty_lock(struct page **pages,
                                 unsigned long npages,
                                 bool make_dirty);"""
            )
            BodyText("1. Pin, in the context of the process (it may sleep):")
            CodeBlock(
                """unsigned long first = addr >> PAGE_SHIFT;
unsigned long last  = (addr + len - 1) >> PAGE_SHIFT;
int nr = last - first + 1;        /* the buffer may start in
                                     the middle of a page */
int pinned;

pages = kvmalloc_array(nr, sizeof(*pages), GFP_KERNEL);
if (!pages)
    return -ENOMEM;

pinned = pin_user_pages_fast(addr & PAGE_MASK, nr,
                             FOLL_WRITE, pages);
if (pinned != nr) {               /* error OR only some pages */
    if (pinned > 0)
        unpin_user_pages(pages, pinned);
    kvfree(pages);
    return pinned < 0 ? pinned : -EFAULT;
}"""
            )
            BodyText("2. Use, in any context:")
            CodeBlock(
                """/* one page at a time; off + n must fit in the page */
memcpy_to_page(pages[i], off, kernel_buf, n);
memcpy_from_page(kernel_buf, pages[i], off, n);

/* the same by hand */
void *va = kmap_local_page(pages[i]);
memset(va + off, 0, n);
kunmap_local(va);"""
            )
            BodyText("3. Unpin, when finished:")
            CodeBlock(
                """/* we WROTE to the pages: mark them dirty (may sleep) */
unpin_user_pages_dirty_lock(pages, nr, true);

/* we only read them */
unpin_user_pages(pages, nr);

kvfree(pages);"""
            )
        }
    }
    item {
        SectionCard(title = "Flags") {
            CodeBlock(
                """FOLL_WRITE     the KERNEL will write into the pages (user
               read() style). Also breaks copy-on-write.
               Leave it out if the kernel only reads.
FOLL_LONGTERM  the pin may last long or indefinitely, for
               example a buffer registered once and reused.
               Moves pages out of movable memory first and
               refuses some file mappings."""
            )
            BodyText("FOLL_PIN is set internally by the pin functions. Don't pass it yourself.")
        }
    }
    item {
        SectionCard(title = "pin_user_pages or get_user_pages?") {
            BodyText("If you access the DATA in the pages, use pin_user_pages*() and release with unpin_user_page*(). The older get_user_pages*() with put_page() is meant for code that only handles struct page. Never mix the two pairs.")
            Spacer(modifier = Modifier.height(8.dp))
            BodyText("Why it matters: file systems need to know that someone may write to a page behind their back. Only a real pin tells them.")
        }
    }
    item {
        SectionCard(title = "Rules and Limits") {
            BodyText("• Pin in the caller's context, in the system call itself. For another process there is pin_user_pages_remote().")
            BodyText("• Check that addr + len doesn't overflow, and limit the size. Pinned memory can't be reclaimed.")
            BodyText("• For long-lived pins count the pages against RLIMIT_MEMLOCK with account_locked_vm(current->mm, nr, true), and undo it on the same mm.")
            BodyText("• The process can still change the data while you read it. Copy what you validate, then use the copy.")
            BodyText("• If the process calls munmap() or exits, the pages stay alive until you unpin, but nobody will see what you write.")
            BodyText("• After a fork(), copy-on-write rules apply. Long-lived users mark the area with madvise(MADV_DONTFORK).")
            BodyText("• Every pin needs exactly one unpin, also on error paths and in release(). Compare nr_foll_pin_acquired and nr_foll_pin_released in /proc/vmstat to find leaks.")
        }
    }
    item {
        SectionCard(title = "One Continuous Kernel Address, or DMA") {
            BodyText("The pinned pages are usually scattered in physical memory. Two helpers:")
            CodeBlock(
                """/* a continuous KERNEL address over all the pages */
void *va = vmap(pages, nr, VM_MAP, PAGE_KERNEL);  /* may sleep */
if (!va)
    goto unpin;
memcpy(va + offset_in_page(addr), src, len);
vunmap(va);

/* a scatter-gather list for a DMA device */
struct sg_table sgt;

ret = sg_alloc_table_from_pages(&sgt, pages, nr,
                    offset_in_page(addr), len, GFP_KERNEL);
if (ret)
    goto unpin;
ret = dma_map_sgtable(dev, &sgt, DMA_FROM_DEVICE, 0);
if (ret)
    goto free_sg;
/* ... start the device, wait until it finishes ... */
dma_unmap_sgtable(dev, &sgt, DMA_FROM_DEVICE, 0);
free_sg:
sg_free_table(&sgt);
unpin:
unpin_user_pages_dirty_lock(pages, nr, true);"""
            )
        }
    }
}

/** Shared by Kernel Memory Access and Execution Context - Working With User Memory. */
internal fun LazyListScope.mdlComparisonCards() {
    item {
        SectionCard(title = "Does Linux Have an MDL?") {
            BodyText("Not as one universal structure. A Windows MDL (Memory Descriptor List) contains the virtual address, the length, the offset in the first page, and the physical page numbers. In Linux you keep the same information yourself:")
            CodeBlock(
                """struct my_umem {               /* our own "MDL" */
    struct page **pages;       /* the PFN array      */
    int           nr_pages;
    unsigned int  offset;      /* MDL ByteOffset     */
    size_t        len;         /* MDL ByteCount      */
    bool          write;       /* mark dirty at end? */
};"""
            )
            BodyText("Ready-made structures for particular subsystems:")
            BodyText("• struct sg_table: for DMA. The closest to an MDL that is passed to a device.")
            BodyText("• struct bio_vec (page, length, offset): the block layer and the network stack.")
            BodyText("• struct iov_iter: describes a buffer of any kind (user memory, kernel memory, pages) behind one interface. It is what read_iter and write_iter receive. iov_iter_extract_pages() pins the user pages behind it.")
        }
    }
    item {
        SectionCard(title = "Windows to Linux") {
            CodeBlock(
                """Windows                          Linux
IoAllocateMdl                    kvmalloc_array(struct page *)
MmProbeAndLockPages              pin_user_pages_fast
  IoReadAccess                     flags 0
  IoWriteAccess                    FOLL_WRITE
MmGetSystemAddressForMdlSafe     kmap_local_page (one page)
                                 vmap (the whole buffer)
MmUnmapLockedPages               kunmap_local / vunmap
MmUnlockPages                    unpin_user_pages_dirty_lock
IoFreeMdl                        kvfree
MmMapLockedPagesSpecifyCache     remap_pfn_range or
  (UserMode)                     vm_insert_page, in mmap()
METHOD_BUFFERED                  copy_from_user / copy_to_user
METHOD_IN/OUT_DIRECT             pin the pages yourself
KeStackAttachProcess             kthread_use_mm (kthreads only)"""
            )
            BodyText("The errors differ: MmProbeAndLockPages raises an exception, so it needs __try/__except. pin_user_pages_fast returns a negative error, or a SMALLER number of pages than you asked for. That partial result is the case people forget.")
        }
    }
}
