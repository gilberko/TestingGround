package com.example.linuxapp.screens.kernel

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
private fun Gap() = Spacer(Modifier.height(8.dp))

fun LazyListScope.buddyCards() {
    item {
        SectionCard(title = "The Layers") {
            BodyText("Kernel memory allocators are built on top of each other. At the bottom, the buddy allocator hands out whole physical pages. Everything else gets its memory from it.")
            CodeBlock(
                """ kmalloc()   kmem_cache_alloc()     vmalloc()
      \          /                     |
      SLUB allocator                   |
   (small objects inside pages)        |
             |                         |
             v                         v
   Buddy allocator: alloc_pages(gfp, order)
             |
             v
      Physical memory (RAM)"""
            )
            BodyText("Facts on these tabs were checked against the Linux 7.4 source. Sizes assume 4 KB pages and the default configuration. The C samples were not compiled or run.")
        }
    }
    item {
        SectionCard(title = "alloc_pages()") {
            BodyText("alloc_pages() asks for a block of physically contiguous pages. It returns a struct page pointer, which describes the page. It is not the address of the memory.")
            CodeBlock(
                """#include <linux/gfp.h>
#include <linux/mm.h>

/* 4 contiguous pages (order 2) */
struct page *page = alloc_pages(GFP_KERNEL, 2);
if (!page)
    return -ENOMEM;

void *addr = page_address(page);   /* the usable address */

__free_pages(page, 2);             /* the SAME order! */

/* Variants */
alloc_page(GFP_KERNEL);            /* one page (order 0) */
__get_free_pages(GFP_KERNEL, 2);   /* returns an address */
get_zeroed_page(GFP_KERNEL);       /* one zeroed page */
free_pages(address, 2);
free_page(address);"""
            )
            BodyText("Use it when you need whole pages: to map them into user space, for DMA, or to work with struct page. For ordinary objects use kmalloc().")
        }
    }
    item {
        SectionCard(title = "Allocation Order") {
            BodyText("You don't ask the buddy allocator for a number of pages, but for an order. Order n means 2 to the power of n pages, contiguous and aligned to their own size.")
            CodeBlock(
                """order   pages    size
0       1        4 KB
1       2        8 KB
2       4        16 KB
3       8        32 KB   <- last "cheap" order
4       16       64 KB
5       32       128 KB
6       64       256 KB
7       128      512 KB
8       256      1 MB
9       512      2 MB    (a huge page on x86-64)
10      1024     4 MB    <- the largest (MAX_PAGE_ORDER)"""
            )
            BodyText("get_order(size) converts bytes to an order, rounding up. 20 KB needs 5 pages, so it gets order 3: 8 pages, 32 KB.")
            Gap()
            BodyText("Order 3 matters: it is PAGE_ALLOC_COSTLY_ORDER. The kernel tries very hard to satisfy orders 0 to 3. Above that, it gives up much sooner and returns NULL.")
        }
    }
    item {
        SectionCard(title = "The Buddy Allocator") {
            BodyText("It keeps a list of free blocks for each order. If there is no free block of the wanted size, it takes a larger one and splits it in half, again and again. The two halves are called buddies.")
            CodeBlock(
                """We want order 0 (1 page). The smallest free block
is order 3 (8 pages):

[ 0  1  2  3  4  5  6  7 ]           order 3
        split
[ 0  1  2  3 ] [ 4  5  6  7 ]        4-7 -> free list 2
        split
[ 0  1 ] [ 2  3 ]                    2-3 -> free list 1
        split
[ 0 ] [ 1 ]                          1   -> free list 0
  ^
  returned to the caller"""
            )
            BodyText("Freeing does the reverse. When page 0 is freed, the kernel checks whether its buddy, page 1, is free too. If so, they merge into an order 1 block, whose buddy is 2-3, and so on, up to order 10.")
            Gap()
            BodyText("Finding the buddy is cheap: its page number differs in a single bit.")
            CodeBlock("buddy_pfn = pfn ^ (1 << order)")
            BodyText("The merging is why blocks are powers of two, and it is what fights fragmentation. But one page that is never freed prevents its whole neighborhood from merging.")
        }
    }
    item {
        SectionCard(title = "Zones, Migrate Types, Per-CPU Lists") {
            BodyText("• Zones: memory is divided by address, for example DMA (first 16 MB on x86), DMA32 (first 4 GB) and Normal. Each zone has its own free lists. Old devices that can't reach high addresses need the low zones.")
            Gap()
            BodyText("• Migrate types: within a zone, there are separate lists for unmovable pages (most kernel allocations), reclaimable pages (caches that can be freed) and movable pages (user memory). Keeping them apart limits fragmentation.")
            Gap()
            BodyText("• Per-CPU page lists: each CPU keeps a small stock of free pages of orders 0 to 3 (and huge pages), so that most allocations don't need the zone lock.")
        }
    }
    item {
        SectionCard(title = "Look at It Yourself") {
            CodeBlock(
                """cat /proc/buddyinfo
# Number of free blocks per order, 0 to 10:
# Node 0, zone Normal  4381 2107 980 412 97 21 6 2 0 0 0
#                      ^order 0 ...            order 10^

sudo cat /proc/pagetypeinfo   # also by migrate type
cat /proc/zoneinfo            # zones and watermarks"""
            )
            BodyText("In this example there is plenty of memory in small blocks, but not even one free 1 MB block (order 8). The numbers are an illustration.")
        }
    }
}

fun LazyListScope.slubCards() {
    item {
        SectionCard(title = "Why SLUB Exists") {
            BodyText("Most kernel objects are small: tens or hundreds of bytes. Giving each one a 4 KB page would waste almost all of it. SLUB takes pages from the buddy allocator and divides them into equal objects.")
            CodeBlock(
                """cache   all the objects of one size or type
        (struct kmem_cache)
slab    one or more contiguous pages from the buddy
        allocator, cut into objects
object  what the caller gets

slab of the kmalloc-256 cache, one page:
[obj][obj][free][obj][free] ... 16 objects of 256 bytes"""
            )
            BodyText("SLUB is the only slab allocator left. SLOB was removed in Linux 6.4 and the original SLAB in 6.8. People still say \"slab\" for the general idea.")
        }
    }
    item {
        SectionCard(title = "kmalloc() Uses SLUB") {
            BodyText("kmalloc() is a set of ready-made caches, one for each size. It picks the smallest one that fits.")
            CodeBlock(
                """Caches: 8 16 32 64 96 128 192 256 512
        1k 2k 4k 8k

kmalloc(100)   -> kmalloc-128   28 bytes unused
kmalloc(260)   -> kmalloc-512   252 bytes unused
kmalloc(8192)  -> kmalloc-8k
kmalloc(8193)  -> no cache: straight to the buddy
                  allocator, order 2 (16 KB)"""
            )
            BodyText("So up to 8 KB (two pages) kmalloc is served by SLUB. Above that it is a thin wrapper around the page allocator, up to 4 MB. Some architectures don't have the smallest caches. ksize() and kmalloc_size_roundup() tell the real sizes.")
        }
    }
    item {
        SectionCard(title = "Your Own Cache") {
            BodyText("If a driver allocates many objects of the same type, a cache of its own packs them tightly and is visible by name in the statistics.")
            CodeBlock(
                """#include <linux/slab.h>

struct my_req { struct list_head node; u32 id; };

static struct kmem_cache *req_cache;

/* module init */
req_cache = KMEM_CACHE(my_req, SLAB_HWCACHE_ALIGN);
if (!req_cache)
    return -ENOMEM;

struct my_req *r = kmem_cache_alloc(req_cache, GFP_KERNEL);
if (r)
    kmem_cache_free(req_cache, r);

/* module exit, after all objects were freed */
kmem_cache_destroy(req_cache);"""
            )
            BodyText("SLUB may merge your cache with another one of the same size and flags to save memory. SLAB_NO_MERGE prevents it.")
        }
    }
    item {
        SectionCard(title = "Inside an Allocation (7.x)") {
            BodyText("SLUB tries the cheapest source first. A sheaf is an array of pointers to free objects, ready to use.")
            CodeBlock(
                """1. This CPU's main sheaf        take one pointer. Done.
        | empty
2. This CPU's spare sheaf       swap the two
        | empty
3. The barn                     a per-node store of full
        | none                  sheaves: swap one
4. Partial slabs of the node    collect free objects from
        | none                  slabs that are partly used
5. new_slab()                   get pages from the BUDDY
                                allocator, cut into objects"""
            )
            BodyText("Step 1 handles most allocations. Only step 5 needs new memory, so only there can kmalloc run into memory reclaim.")
            Gap()
            BodyText("In step 5 SLUB first asks for a larger block without waiting for it. If memory is too fragmented, it settles for the smallest order that can hold an object.")
            Gap()
            BodyText("Older kernels: sheaves appeared in 6.18 for some caches and became the general mechanism in 7.0. Before that, each CPU owned a whole \"cpu slab\" (struct kmem_cache_cpu) and took objects from it. Most books describe that version.")
        }
    }
    item {
        SectionCard(title = "Look at It Yourself") {
            CodeBlock(
                """sudo cat /proc/slabinfo       # all caches and counts
sudo slabtop                  # the same, live
ls /sys/kernel/slab/          # settings of each cache

grep -i slab /proc/meminfo
# Slab, SReclaimable (can be freed under pressure),
# SUnreclaim (can't)"""
            )
        }
    }
}

fun LazyListScope.reclaimCards() {
    item {
        SectionCard(title = "What Is Memory Reclaim?") {
            BodyText("Linux deliberately uses almost all free RAM for caches. When someone needs memory, the kernel takes some back. This is called reclaim.")
            CodeBlock(
                """What                      How it is reclaimed
clean file pages          dropped; can be read again
dirty file pages          written to disk, then dropped
anonymous memory          written to swap (needs swap)
(heap, stack)
kernel caches with a      the shrinker frees objects
shrinker (dentries,
inodes, driver caches)

ordinary kmalloc and      NOT reclaimable. Only the owner
vmalloc memory            can free it"""
            )
        }
    }
    item {
        SectionCard(title = "Watermarks") {
            BodyText("Every zone has three thresholds of free memory. They decide when reclaim starts and who does it.")
            CodeBlock(
                """free memory
  |
  |  high  ---- kswapd goes back to sleep
  |
  |  low   ---- an allocation wakes kswapd
  |
  |  min   ---- normal allocations must reclaim by
  |             themselves (direct reclaim)
  |  (reserve: for atomic and emergency allocations)
  0"""
            )
        }
    }
    item {
        SectionCard(title = "The Reclaim Paths") {
            BodyText("1. kswapd, in the background. One kernel thread per memory node. It is woken below the low watermark and works until the high one. The allocating code doesn't wait.")
            Gap()
            BodyText("2. Direct reclaim, in the caller. If kswapd doesn't keep up and free memory is below min, the task that called kmalloc() must free memory itself before it gets any. This is why GFP_KERNEL \"may sleep\", and a common reason for latency spikes.")
            CodeBlock(
                """__alloc_pages_slowpath()
  __alloc_pages_direct_reclaim()
    try_to_free_pages()
      shrink_node()
        scan the LRU lists     (page cache, anonymous)
        shrink_slab()          (calls the shrinkers)"""
            )
            BodyText("3. Memory cgroup reclaim. When a container reaches its memory limit, the kernel reclaims from that cgroup only, even if the machine has free memory.")
            Gap()
            BodyText("4. The OOM killer. If reclaim made no progress at all, the kernel kills a process to free its memory. This is the last resort, and it isn't used for orders above 3.")
            Gap()
            BodyText("Reclaim should not be confused with compaction, which doesn't free memory but moves pages to create larger blocks. See Fragmentation.")
        }
    }
    item {
        SectionCard(title = "GFP Flags Decide What Is Allowed") {
            CodeBlock(
                """Flag         wakes    direct    may call
             kswapd   reclaim   filesystem / disk
GFP_KERNEL   yes      yes       yes / yes
GFP_NOFS     yes      yes       no  / yes
GFP_NOIO     yes      yes       no  / no
GFP_NOWAIT   yes      no        -
GFP_ATOMIC   yes      no        -   (+ may use part
                                     of the reserve)"""
            )
            BodyText("• GFP_NOFS and GFP_NOIO prevent deadlocks. If a filesystem holds its own lock and allocates with GFP_KERNEL, reclaim could call back into the same filesystem and wait for the same lock.")
            Gap()
            BodyText("• New code marks the whole section instead, with memalloc_nofs_save() and memalloc_nofs_restore() (or noio). Every allocation in between then behaves accordingly.")
            Gap()
            BodyText("• __GFP_NORETRY: one light attempt, then fail. __GFP_RETRY_MAYFAIL: try hard, but fail instead of invoking the OOM killer. __GFP_NOFAIL: never fail, loop forever.")
        }
    }
    item {
        SectionCard(title = "What Is a Shrinker?") {
            BodyText("A shrinker is a pair of callbacks that a cache registers so that reclaim can ask it to give memory back. Without one, a driver's cache only grows, because the kernel has no idea that its contents can be thrown away.")
            Gap()
            BodyText("• count_objects(): how many objects could you free? It must be quick. Return SHRINK_EMPTY if there are none.")
            BodyText("• scan_objects(): try to free up to nr_to_scan objects, and return how many were freed. Return SHRINK_STOP if it isn't possible now.")
            Gap()
            BodyText("Known users: the dentry and inode caches, filesystems such as ext4 and XFS, and graphics drivers.")
        }
    }
    item {
        SectionCard(title = "Shrinker Example") {
            CodeBlock(
                """#include <linux/shrinker.h>
#include <linux/slab.h>
#include <linux/list.h>
#include <linux/mutex.h>

struct item { struct list_head node; char data[200]; };

static LIST_HEAD(cache_list);          /* oldest first */
static DEFINE_MUTEX(cache_lock);
static unsigned long cache_count;
static struct shrinker *my_shrinker;

static unsigned long my_count(struct shrinker *s,
                              struct shrink_control *sc)
{
    unsigned long n = READ_ONCE(cache_count);

    return n ? n : SHRINK_EMPTY;
}

static unsigned long my_scan(struct shrinker *s,
                             struct shrink_control *sc)
{
    unsigned long freed = 0;

    /* Never wait here: see "The Deadlock" below */
    if (!mutex_trylock(&cache_lock))
        return SHRINK_STOP;

    while (freed < sc->nr_to_scan && !list_empty(&cache_list)) {
        struct item *it = list_first_entry(&cache_list,
                                           struct item, node);
        list_del(&it->node);
        kfree(it);
        cache_count--;
        freed++;
    }
    mutex_unlock(&cache_lock);
    return freed;
}

/* module init */
my_shrinker = shrinker_alloc(0, "mydrv-cache");
if (!my_shrinker)
    return -ENOMEM;
my_shrinker->count_objects = my_count;
my_shrinker->scan_objects  = my_scan;
shrinker_register(my_shrinker);

/* module exit: also unregisters it and waits */
shrinker_free(my_shrinker);"""
            )
            BodyText("shrinker_alloc() and shrinker_free() exist since Linux 6.7. Before that, a static struct shrinker was passed to register_shrinker().")
        }
    }
    item {
        SectionCard(title = "The Deadlock") {
            BodyText("A shrinker can run inside ANY allocation that allows direct reclaim, including your own:")
            CodeBlock(
                """my_add()
  mutex_lock(&cache_lock)
  kmalloc(GFP_KERNEL)
    memory is low -> direct reclaim
      shrink_slab()
        my_scan()
          mutex_lock(&cache_lock)   waits for itself!"""
            )
            BodyText("So use trylock in scan_objects(), or allocate before taking the lock. Also, don't allocate memory inside the shrinker.")
        }
    }
    item {
        SectionCard(title = "Look at It Yourself") {
            CodeBlock(
                """grep -E "pgscan|pgsteal|allocstall" /proc/vmstat
# ..._kswapd   background reclaim
# ..._direct   direct reclaim
# allocstall_* how often a caller had to reclaim

cat /proc/pressure/memory     # time lost waiting (PSI)
sudo dmesg | grep -i "out of memory"

# Drop clean caches, dentries and inodes (tests only)
echo 3 | sudo tee /proc/sys/vm/drop_caches"""
            )
        }
    }
}

fun LazyListScope.mempoolCards() {
    item {
        SectionCard(title = "What Is a Memory Pool?") {
            BodyText("A memory pool (mempool) sets aside a few objects in advance, so that an important operation can always make progress, even if the system has no free memory.")
            Gap()
            BodyText("The classic case is writing to disk. To free memory, the kernel must write dirty pages. To write them, the block layer needs a small request structure. If allocating it failed for lack of memory, the system would be stuck: no memory without writing, no writing without memory.")
        }
    }
    item {
        SectionCard(title = "How It Works") {
            CodeBlock(
                """mempool_alloc(pool, gfp)
  1. normal allocation, without direct reclaim
        success -> return it (the usual case)
  2. take an object from the reserve
        success -> return it
  3. normal allocation again, with all the flags
        success -> return it
  4. gfp may sleep?   wait until someone calls
                      mempool_free(), then try again
     may not sleep?   return NULL

mempool_free(obj, pool)
  reserve not full?   put it back in the reserve
                      and wake a waiter
  reserve full?       free it normally"""
            )
            BodyText("• The reserve is touched only when the normal allocation fails. A pool is not a faster allocator.")
            BodyText("• With a flag that may sleep, such as GFP_NOIO, mempool_alloc() never returns NULL. With GFP_ATOMIC it can.")
            BodyText("• This works only if the objects are certain to come back. One task must not take several objects from the same small pool one after another: two such tasks could each hold half and wait forever.")
        }
    }
    item {
        SectionCard(title = "Example") {
            CodeBlock(
                """#include <linux/mempool.h>
#include <linux/slab.h>

#define MIN_REQS 16
static struct kmem_cache *req_cache;
static mempool_t *req_pool;

/* module init */
req_cache = KMEM_CACHE(my_req, 0);
if (!req_cache)
    return -ENOMEM;
req_pool = mempool_create_slab_pool(MIN_REQS, req_cache);
if (!req_pool) {
    kmem_cache_destroy(req_cache);
    return -ENOMEM;
}

/* in the I/O path */
struct my_req *r = mempool_alloc(req_pool, GFP_NOIO);
/* ... send it; on completion: */
mempool_free(r, req_pool);

/* module exit */
mempool_destroy(req_pool);
kmem_cache_destroy(req_cache);"""
            )
            BodyText("There are also mempool_create_kmalloc_pool(min, size) and mempool_create_page_pool(min, order). Objects are not zeroed: __GFP_ZERO isn't supported, because an object from the reserve may hold old data.")
        }
    }
    item {
        SectionCard(title = "When to Use One") {
            BodyText("Yes: storage drivers, device mapper, and code that runs while the system is writing out memory.")
            Gap()
            BodyText("No: most drivers. The reserve is memory that nobody else can use. If you can return -ENOMEM to the user, do that.")
            Gap()
            BodyText("Not the same thing: DMA pools (dma_pool_create) hand out small DMA-coherent buffers, and the network stack's page_pool recycles receive pages for speed.")
        }
    }
}

fun LazyListScope.fragmentationCards() {
    item {
        SectionCard(title = "Two Kinds of Fragmentation") {
            BodyText("Internal: waste inside an allocated block, because you got more than you asked for. kmalloc(260) takes 512 bytes; alloc_pages for 20 KB takes 32 KB.")
            Gap()
            BodyText("External: there is enough free memory, but in pieces that are too small.")
            CodeBlock(
                """U = used, . = free (each is one 4 KB page)

[U . U . U . U . U . U . U . U .]

8 pages are free = 32 KB
order 0 (4 KB)   works, 8 times
order 1 (8 KB)   FAILS: no two free neighbors"""
            )
        }
    }
    item {
        SectionCard(title = "Which Calls Suffer from It?") {
            BodyText("Only those that need physically contiguous pages: alloc_pages with order 1 and up, and large kmalloc(). A process's memory and vmalloc() are assembled from single pages through page tables, so external fragmentation doesn't matter to them.")
            Gap()
            BodyText("In practice: up to 32 KB (order 3) it is rarely a problem. A 1 MB kmalloc may work right after boot and fail a week later on the same machine.")
        }
    }
    item {
        SectionCard(title = "What the Kernel Does About It") {
            BodyText("1. Merging buddies: every freed block is joined with its neighbor if possible.")
            Gap()
            BodyText("2. Grouping by mobility: unmovable, reclaimable and movable pages get separate areas (2 MB each on x86-64), so one long-lived kernel page doesn't spoil an area of user memory.")
            Gap()
            BodyText("3. Compaction: movable pages are copied to one end of the zone and the page tables are updated, which leaves contiguous free space at the other.")
            CodeBlock(
                """before   [U . U . U . U .]
after    [. . . . U U U U]    order 2 is available"""
            )
            BodyText("Compaction runs in the background (the kcompactd thread) or directly in the caller, like direct reclaim. It can't move kernel objects from kmalloc, since the code holds their direct addresses.")
        }
    }
    item {
        SectionCard(title = "What You Can Do") {
            BodyText("• Don't need physical contiguity? Use kvmalloc(), or vmalloc() for very large buffers.")
            BodyText("• Allocate large buffers once, when the module is loaded.")
            BodyText("• For DMA, use several small blocks with a scatter-gather list. If the device can't do that, use dma_alloc_coherent(). It can use an IOMMU, or CMA, an area reserved at boot for large contiguous buffers.")
            BodyText("• Always handle NULL.")
        }
    }
    item {
        SectionCard(title = "Look at It Yourself") {
            CodeBlock(
                """cat /proc/buddyinfo             # zeros on the right =
                                # no large blocks
grep compact /proc/vmstat       # how often it ran

# Compact all memory now (tests only)
echo 1 | sudo tee /proc/sys/vm/compact_memory

sudo dmesg | grep "page allocation failure"
# "order:5" in the message = it wanted 32 pages"""
            )
        }
    }
}

fun LazyListScope.allocationWalkthroughCards() {
    item {
        SectionCard(title = "The Short Answer") {
            BodyText("Can all this happen when I call kmalloc, vmalloc or kvmalloc? Yes. Almost always the call ends in the first step. When memory is short, the same call may wake kswapd, reclaim memory by itself, run shrinkers, compact memory, and even cause a process to be killed.")
            CodeBlock(
                """                 kmalloc  kmalloc  vmalloc  kvmalloc
                 KERNEL   ATOMIC            KERNEL
SLUB             <= 8 KB  <= 8 KB  records  <= 8 KB
Buddy allocator  yes *    yes *    yes      yes *
Wakes kswapd     yes      yes      yes      yes
Direct reclaim   yes      no       yes      yes **
Shrinkers in     yes      no       yes      yes **
  the caller
Compaction in    order 1+ no       no       rarely
  the caller
OOM killer       order    no       yes      yes **
                 0 to 3
Fails because    yes,     yes      no       no, falls
  fragmented     large                      back
Memory pool      no       no       no       no

*   when SLUB has no free object, or above 8 KB
**  above 4 KB: only in the vmalloc stage"""
            )
            BodyText("Memory pools are never used automatically. You get one only by calling mempool_alloc().")
        }
    }
    item {
        SectionCard(title = "Stage 1: kmalloc() Chooses a Route") {
            CodeBlock(
                """kmalloc(size, gfp)
  |
  |-- size <= 8 KB --> SLUB, cache of the right size
  |     this CPU's sheaf      -> return (nearly always)
  |     barn, partial slabs   -> return
  |     new_slab()            -> Stage 2, for a new slab
  |
  |-- 8 KB to 4 MB --> Stage 2, order = get_order(size)
  |
  '-- above 4 MB ----> a warning in the log, and NULL"""
            )
        }
    }
    item {
        SectionCard(title = "Stage 2: Buddy, the Fast Path") {
            CodeBlock(
                """alloc_pages(gfp, order)
  for each suitable zone:
    is free memory above the LOW watermark, with a
    block that is large enough?
      take it from the per-CPU list or the free lists,
      splitting a larger block if needed  -> return"""
            )
            BodyText("Nothing here sleeps. If no zone qualifies, the slow path starts.")
        }
    }
    item {
        SectionCard(title = "Stage 3: Buddy, the Slow Path") {
            CodeBlock(
                """__alloc_pages_slowpath()

1. wake kswapd                 (background reclaim)
2. try again, now down to the MIN watermark
   (GFP_ATOMIC may go below it)        -> return
3. may this caller reclaim?
      GFP_ATOMIC, GFP_NOWAIT: no       -> NULL
   ---- from here on the caller may sleep ----
4. direct reclaim: free page cache, swap out,
   call the shrinkers; try again       -> return
5. direct compaction (order 1+): move pages to
   make a large block; try again       -> return
6. __GFP_NORETRY, or order above 3     -> NULL
   (unless __GFP_RETRY_MAYFAIL)
7. some progress? go back to 1
8. OOM killer: kill a process; go back to 1"""
            )
            BodyText("• For kernel memory of order 1 and up, compaction (5) is actually tried once before reclaim (4). There are often enough free pages, only not adjacent ones.")
            Gap()
            BodyText("• Because of steps 7 and 8, a small GFP_KERNEL allocation almost never fails. It would rather kill a process. Still, always check for NULL: it can fail, for example when the calling process itself is being killed.")
            Gap()
            BodyText("• The steps are simplified. The real function also deals with NUMA nodes, cpusets, cgroups and emergency reserves.")
        }
    }
    item {
        SectionCard(title = "vmalloc(), Stage by Stage") {
            CodeBlock(
                """vmalloc(size)
1. round up to whole pages
2. reserve a free range of kernel addresses
   (its records are SLUB objects)
3. allocate an array for the page pointers
   (kmalloc, or vmalloc if it is above one page)
4. get the pages from the BUDDY allocator:
     try large blocks first, without direct reclaim
     then single pages (order 0), in batches,
     through Stages 2 and 3, including reclaim and OOM
5. write the page table entries: address -> page
6. return the address"""
            )
            BodyText("Since single pages are enough, external fragmentation can't make it fail. It fails if memory really runs out, if the address range is exhausted (mostly on 32-bit), or if the process is being killed.")
            Gap()
            BodyText("Here the physical pages are allocated immediately. This is unlike malloc() in user space, where each page comes with its first page fault.")
        }
    }
    item {
        SectionCard(title = "kvmalloc(), Stage by Stage") {
            CodeBlock(
                """kvmalloc(size, GFP_KERNEL)
  |
  |-- size <= 4 KB: exactly like kmalloc, no fallback
  |
  '-- size > 4 KB:
        a. kmalloc WITHOUT direct reclaim, no warning
           kswapd is still woken          -> return
        b. in an interrupt?               -> NULL
        c. vmalloc: may reclaim, may OOM  -> return"""
            )
            BodyText("The idea in step a: contiguous memory is nice to have, but not worth stalling for, since there is an alternative. This is how recent kernels work (checked in 6.17 and later); in older ones the first attempt could do some direct reclaim. With __GFP_RETRY_MAYFAIL it tries hard for contiguous memory before falling back.")
        }
    }
    item {
        SectionCard(title = "Practical Rules") {
            BodyText("• Holding a spinlock, or in an interrupt? GFP_KERNEL is forbidden, because steps 4 to 8 may sleep. Use GFP_ATOMIC and expect NULL.")
            Gap()
            BodyText("• In a storage or filesystem path? Step 4 could call back into your own code. Use GFP_NOIO or GFP_NOFS.")
            Gap()
            BodyText("• Holding a mutex? GFP_KERNEL is allowed, but make sure no shrinker needs the same mutex.")
            Gap()
            BodyText("• Up to one page: kmalloc. Larger, and no DMA: kvmalloc. Very large: vmalloc.")
            Gap()
            BodyText("• To watch it live: the tracepoints kmem:mm_page_alloc, vmscan:mm_vmscan_direct_reclaim_begin and compaction:mm_compaction_begin.")
        }
    }
}
