package com.example.linuxapp.screens.kernel

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun KernelMemoryScreen(onBack: () -> Unit, onDriverMmap: () -> Unit) {
    val tabs = remember(onDriverMmap) {
        listOf(
            SectionTab("mmap & sbrk") { mmapSbrkTab(onDriverMmap) },
            SectionTab("kmalloc / vmalloc") { kmallocVmallocTab() },
            SectionTab("Pages & Buddy") { buddyCards() },
            SectionTab("SLUB") { slubCards() },
            SectionTab("Reclaim & Shrinkers") { reclaimCards() },
            SectionTab("Memory Pools") { mempoolCards() },
            SectionTab("Fragmentation") { fragmentationCards() },
            SectionTab("Allocation Walkthrough") { allocationWalkthroughCards() },
            SectionTab("Page Faults") { pageFaultTab() }
        )
    }
    TabbedSectionScreen(title = "Memory Management", onBack = onBack, tabs = tabs)
}

private fun LazyListScope.mmapSbrkTab(onDriverMmap: () -> Unit) {
    item {
        SectionCard(title = "mmap() and sbrk()") {
            BodyText("User-space programs need virtual memory for heap growth, anonymous buffers, and file mappings. Two fundamental kernel interfaces make this possible.")
            Spacer(Modifier.height(8.dp))

            BodyText("sbrk() / brk()")
            BodyText(
                "brk(addr) sets the program break — the end of the heap segment. " +
                "sbrk(n) is a convenience wrapper that increments it by n bytes and returns the old break.\n\n" +
                "glibc malloc() calls sbrk() for small allocations. The kernel does not allocate physical pages immediately; it only expands the anonymous VMA that covers the heap region. Physical pages are faulted in on first access."
            )
            CodeBlock(
                "/* direct use (rarely done outside libc) */\n" +
                "void *old_break = sbrk(0);   /* query current break */\n" +
                "sbrk(4096);                  /* grow heap by 4 KB   */\n" +
                "brk(old_break);              /* shrink back         */"
            )
            BodyText("Limitations: the heap is a single contiguous region. You cannot selectively free a block in the middle, and you cannot munmap() a sbrk-extended region.")
            Spacer(Modifier.height(8.dp))

            BodyText("mmap() — anonymous")
            BodyText(
                "mmap() with MAP_ANONYMOUS|MAP_PRIVATE creates a new, independent VMA anywhere in the address space. " +
                "glibc uses it for allocations ≥ MMAP_THRESHOLD (~128 KB). Each mapping can be munmap()ped independently."
            )
            CodeBlock(
                "void *p = mmap(\n" +
                "    NULL,                          /* kernel chooses address  */\n" +
                "    size,\n" +
                "    PROT_READ | PROT_WRITE,\n" +
                "    MAP_PRIVATE | MAP_ANONYMOUS,\n" +
                "    -1, 0                          /* no file descriptor      */\n" +
                ");\n" +
                "if (p == MAP_FAILED) { /* error */ }\n" +
                "/* ... use p ... */\n" +
                "munmap(p, size);"
            )
            BodyText("mmap() — file-backed")
            BodyText(
                "When a valid fd is passed, the VMA is backed by the file's page cache. Reads/writes go directly to/from cached pages — no explicit read()/write() needed. " +
                "MAP_SHARED flushes changes back to the file; MAP_PRIVATE gives a copy-on-write snapshot."
            )
            CodeBlock(
                "int fd = open(\"data.bin\", O_RDWR);\n" +
                "char *map = mmap(NULL, size, PROT_READ|PROT_WRITE,\n" +
                "                 MAP_SHARED, fd, 0);\n" +
                "map[0] = 'X';   /* writes directly into page cache */\n" +
                "msync(map, size, MS_SYNC);   /* flush to disk if needed */\n" +
                "munmap(map, size);\n" +
                "close(fd);"
            )
            BodyText("sbrk vs mmap — quick comparison:")
            CodeBlock(
                "                  sbrk/brk          mmap (anon)\n" +
                "Layout            contiguous heap    independent VMA\n" +
                "Free selectively  no                 yes (munmap)\n" +
                "Typical use       small allocations  large buffers\n" +
                "Kernel action     extend heap VMA    create new VMA\n" +
                "Physical pages    lazy (on fault)    lazy (on fault)"
            )
        }
    }
    item {
        SectionCard(title = "Driver mmap() Implementation") {
            BodyText("A driver can implement mmap() too, so that a process maps the driver's memory or a device's registers directly. This has its own screen, which also explains what mmap() does to the reference count of the open file.")
            Spacer(Modifier.height(8.dp))
            RelatedScreenButton("Open Driver mmap() Implementation", onDriverMmap)
        }
    }
}

private fun LazyListScope.kmallocVmallocTab() {
    item {
        SectionCard(title = "vmalloc vs kmalloc") {
            BodyText(
                "The kernel has two main general-purpose allocators. Choosing the wrong one causes either wasted memory, allocation failures, or broken DMA."
            )
            Spacer(Modifier.height(8.dp))

            BodyText("kmalloc(size, flags)")
            BodyText(
                "Returns memory that is both physically and virtually contiguous. Backed by the SLUB allocator (slab caches). " +
                "Very fast — typically sub-microsecond. The maximum is 4 MB with 4 KB pages (order 10, the largest buddy block). " +
                "Safe in interrupt context with GFP_ATOMIC. Required whenever hardware DMA must access the buffer (DMA engines need a single physical range)."
            )
            CodeBlock(
                "/* allocate 256 bytes, can sleep */\n" +
                "void *buf = kmalloc(256, GFP_KERNEL);\n\n" +
                "/* allocate in interrupt context (no sleep) */\n" +
                "void *buf = kmalloc(64, GFP_ATOMIC);\n\n" +
                "/* zero-filled variant */\n" +
                "void *buf = kzalloc(256, GFP_KERNEL);\n\n" +
                "kfree(buf);"
            )
            Spacer(Modifier.height(4.dp))

            BodyText("vmalloc(size)")
            BodyText(
                "Returns memory that is virtually contiguous but not necessarily physically contiguous — each page may be at a different physical address. " +
                "Can allocate large regions (hundreds of megabytes) by stitching together physically scattered pages. " +
                "Slower because it must set up new kernel page-table entries. Cannot be used for DMA. " +
                "Typical uses: large driver buffers, dynamically loaded module text, large temporary arrays."
            )
            CodeBlock(
                "void *buf = vmalloc(16 * 1024 * 1024);  /* 16 MB */\n\n" +
                "/* zero-filled */\n" +
                "void *buf = vzalloc(16 * 1024 * 1024);\n\n" +
                "vfree(buf);"
            )
            Spacer(Modifier.height(4.dp))

            BodyText("kvmalloc — best of both")
            BodyText(
                "kvmalloc(size, flags) first tries kmalloc; if the allocation fails (e.g. too large or memory pressure), it falls back to vmalloc. " +
                "Use when you want physically contiguous memory if possible but can tolerate virtually-contiguous fallback."
            )
            CodeBlock(
                "void *buf = kvmalloc(size, GFP_KERNEL);\n" +
                "kvfree(buf);   /* works for both kmalloc and vmalloc results */"
            )
            Spacer(Modifier.height(4.dp))

            BodyText("Comparison table:")
            CodeBlock(
                "                    kmalloc          vmalloc\n" +
                "Physical contiguous yes              no\n" +
                "Virtual contiguous  yes              yes\n" +
                "DMA safe            yes              no\n" +
                "Max size            4 MB             hundreds of MB\n" +
                "Interrupt context   yes (GFP_ATOMIC) no *\n" +
                "Speed               very fast        slower\n" +
                "Page table setup    no               yes\n" +
                "Free function       kfree()          vfree()"
            )
            BodyText("* Plain vmalloc() may sleep. Since Linux 6.19, __vmalloc() also accepts GFP_ATOMIC and GFP_NOWAIT, for example under a spinlock, but it still can't be called from an interrupt.\n\nThe Allocation Walkthrough tab shows what happens inside these calls.")
        }
    }
}

private fun LazyListScope.pageFaultTab() {
    item {
        SectionCard(title = "Page Fault Handling Flow") {
            BodyText(
                "When a process accesses a virtual address that has no valid page-table entry, the CPU raises a #PF (page fault) exception. " +
                "The kernel resolves it by locating the responsible VMA, allocating a physical page, and updating the page tables — all without the process knowing anything happened."
            )
            Spacer(Modifier.height(8.dp))

            BodyText("Step 1 — CPU raises #PF")
            BodyText(
                "The CPU saves the faulting address in CR2, pushes an error code onto the kernel stack, and jumps to the page-fault handler entry point (exc_page_fault on x86-64)."
            )
            Spacer(Modifier.height(4.dp))

            BodyText("Step 2 — do_page_fault / handle_mm_fault")
            BodyText(
                "exc_page_fault() reads CR2, determines if the fault came from user space, and calls handle_mm_fault(mm, vma, address, flags). " +
                "mm is current->mm — the memory descriptor of the faulting process."
            )
            Spacer(Modifier.height(4.dp))

            BodyText("Step 3 — VMA lookup")
            BodyText(
                "The kernel searches mm->mm_mt (a maple tree, replacing the older red-black tree in Linux 6.1) for the VMA that covers the faulting address. " +
                "If no VMA covers that address, the access is invalid → SIGSEGV is sent to the process."
            )
            CodeBlock(
                "/* simplified kernel view */\n" +
                "struct vm_area_struct *vma =\n" +
                "    find_vma(mm, fault_address);\n" +
                "if (!vma || vma->vm_start > fault_address)\n" +
                "    return send_sigsegv(...);"
            )
            Spacer(Modifier.height(4.dp))

            BodyText("Step 4 — page-table walk and PTE allocation")
            BodyText(
                "handle_pte_fault() walks the 4-level page tables rooted at mm->pgd (PGD → P4D → PUD → PMD → PTE). " +
                "If a PTE is absent (not-present bit clear), a new physical page is allocated."
            )
            CodeBlock(
                "/* mm->pgd is the root (loaded into CR3 on context switch) */\n" +
                "pgd_t *pgd = pgd_offset(mm, address);\n" +
                "p4d_t *p4d = p4d_alloc(mm, pgd, address);\n" +
                "pud_t *pud = pud_alloc(mm, p4d, address);\n" +
                "pmd_t *pmd = pmd_alloc(mm, pud, address);\n" +
                "pte_t *pte = pte_alloc_map(mm, pmd, address);"
            )
            Spacer(Modifier.height(4.dp))

            BodyText("Step 5 — page allocation and PTE update")
            BodyText(
                "For an anonymous VMA (heap, stack, MAP_ANONYMOUS), the kernel allocates a zero-filled page from the buddy allocator, " +
                "then installs it in the page table:"
            )
            CodeBlock(
                "struct page *page =\n" +
                "    alloc_page(GFP_HIGHUSER_MOVABLE | __GFP_ZERO);\n\n" +
                "pte_t entry = mk_pte(page, vma->vm_page_prot);\n" +
                "entry = pte_sw_mkyoung(entry);\n" +
                "if (vma->vm_flags & VM_WRITE)\n" +
                "    entry = pte_mkwrite(pte_mkdirty(entry));\n\n" +
                "set_pte_at(mm, address, pte, entry);\n" +
                "/* TLB flush happens on return to user space */"
            )
            Spacer(Modifier.height(4.dp))

            BodyText("Role of mm_struct and task_struct")
            BodyText(
                "task_struct is the kernel's per-process descriptor. Its mm field points to mm_struct, which holds everything the kernel needs to manage a process's virtual address space:"
            )
            CodeBlock(
                "struct task_struct {\n" +
                "    struct mm_struct *mm;        /* user-space memory      */\n" +
                "    struct mm_struct *active_mm; /* for kernel threads     */\n" +
                "    /* ... */\n" +
                "};\n\n" +
                "struct mm_struct {\n" +
                "    pgd_t            *pgd;       /* root page table (→CR3) */\n" +
                "    struct maple_tree mm_mt;     /* ordered set of VMAs    */\n" +
                "    unsigned long    start_brk;  /* heap start             */\n" +
                "    unsigned long    brk;        /* heap end (program brk) */\n" +
                "    unsigned long    start_stack;\n" +
                "    atomic_t         mm_users;   /* threads sharing this mm*/\n" +
                "    /* ... */\n" +
                "};"
            )
            BodyText(
                "On a context switch, the kernel loads mm->pgd into CR3, which instantly makes the new process's entire virtual address space visible to the MMU."
            )
            Spacer(Modifier.height(4.dp))

            BodyText("Step 6 — return and instruction retry")
            BodyText(
                "After set_pte_at(), the fault handler returns. The CPU executes iret, which returns to user space and automatically retries the faulting instruction. " +
                "This time the PTE is present, the TLB is primed, and the access succeeds — the process never sees any of this."
            )
            Spacer(Modifier.height(4.dp))

            BodyText("Major vs minor faults")
            CodeBlock(
                "Minor fault  page was already in memory\n" +
                "             (page cache, zero page, COW)\n" +
                "             → no disk I/O, fast\n\n" +
                "Major fault  page must be read from disk\n" +
                "             (swapped-out page, file-backed\n" +
                "             page not yet in cache)\n" +
                "             → process sleeps in\n" +
                "               wait_on_page_locked()\n" +
                "               until I/O completes"
            )
            BodyText(
                "You can see per-process fault counts in /proc/<pid>/stat fields majflt and minflt, or with the time command's 'major/minor page faults' output."
            )
        }
    }
}
