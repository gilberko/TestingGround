package com.example.linuxapp.screens.kernel

import androidx.compose.runtime.Composable

private const val RAMDRIVE_SOURCE = """// SPDX-License-Identifier: GPL-2.0
/* ramdrive.c - a fixed 16 MiB RAM drive */

#include <linux/bio.h>
#include <linux/blkdev.h>
#include <linux/bvec.h>
#include <linux/module.h>
#include <linux/sizes.h>
#include <linux/vmalloc.h>

#define RAMDRIVE_BYTES   SZ_16M
#define RAMDRIVE_SECTORS (RAMDRIVE_BYTES >> SECTOR_SHIFT)

static int ramdrive_major;
static struct gendisk *ramdrive_disk;
static char *ramdrive_data;    /* the "disk" itself */

/* Called for every read or write request */
static void ramdrive_submit_bio(struct bio *bio)
{
    struct bio_vec bv;
    struct bvec_iter iter;
    char *pos;

    /* We only support plain reads and writes */
    if (bio_op(bio) != REQ_OP_READ &&
        bio_op(bio) != REQ_OP_WRITE) {
        bio_io_error(bio);
        return;
    }

    /* Never go past the end of our memory */
    if (bio_end_sector(bio) > RAMDRIVE_SECTORS) {
        bio_io_error(bio);
        return;
    }

    pos = ramdrive_data +
          (bio->bi_iter.bi_sector << SECTOR_SHIFT);

    bio_for_each_segment(bv, bio, iter) {
        if (bio_op(bio) == REQ_OP_WRITE)
            memcpy_from_bvec(pos, &bv);
        else
            memcpy_to_bvec(&bv, pos);
        pos += bv.bv_len;
    }

    bio_endio(bio);    /* request finished */
}

static const struct block_device_operations ramdrive_ops = {
    .owner      = THIS_MODULE,
    .submit_bio = ramdrive_submit_bio,
};

static int __init ramdrive_init(void)
{
    struct queue_limits lim = {
        .logical_block_size  = SECTOR_SIZE,
        .physical_block_size = PAGE_SIZE,
        .features            = BLK_FEAT_SYNCHRONOUS,
    };
    int err;

    /* 1. The memory, filled with zeros */
    ramdrive_data = vzalloc(RAMDRIVE_BYTES);
    if (!ramdrive_data)
        return -ENOMEM;

    /* 2. A major number (0 = choose one for us) */
    ramdrive_major = register_blkdev(0, "ramdrive");
    if (ramdrive_major < 0) {
        err = ramdrive_major;
        goto out_free_data;
    }

    /* 3. The disk object */
    ramdrive_disk = blk_alloc_disk(&lim, NUMA_NO_NODE);
    if (IS_ERR(ramdrive_disk)) {
        err = PTR_ERR(ramdrive_disk);
        goto out_unregister;
    }
    ramdrive_disk->major       = ramdrive_major;
    ramdrive_disk->first_minor = 0;
    ramdrive_disk->minors      = 1;
    ramdrive_disk->fops        = &ramdrive_ops;
    strscpy(ramdrive_disk->disk_name, "ramdrive0",
            DISK_NAME_LEN);
    set_capacity(ramdrive_disk, RAMDRIVE_SECTORS);

    /* 4. Go live: I/O can arrive from here on */
    err = add_disk(ramdrive_disk);
    if (err)
        goto out_put_disk;

    pr_info("ramdrive: /dev/ramdrive0, %d MiB\n",
            RAMDRIVE_BYTES / SZ_1M);
    return 0;

out_put_disk:
    put_disk(ramdrive_disk);
out_unregister:
    unregister_blkdev(ramdrive_major, "ramdrive");
out_free_data:
    vfree(ramdrive_data);
    return err;
}

static void __exit ramdrive_exit(void)
{
    del_gendisk(ramdrive_disk);   /* stop new I/O */
    put_disk(ramdrive_disk);
    unregister_blkdev(ramdrive_major, "ramdrive");
    vfree(ramdrive_data);         /* the data is gone */
    pr_info("ramdrive: unloaded\n");
}

module_init(ramdrive_init);
module_exit(ramdrive_exit);
MODULE_LICENSE("GPL");
MODULE_DESCRIPTION("Fixed-size RAM drive");"""

private const val RAMDRIVE_MAKEFILE = """# Makefile (indent the recipe lines with a TAB)
obj-m := ramdrive.o

KDIR ?= /lib/modules/$(shell uname -r)/build

all:
	$(MAKE) -C $(KDIR) M=$(CURDIR) modules

clean:
	$(MAKE) -C $(KDIR) M=$(CURDIR) clean"""

@Composable
fun ExampleRamDriveScreen(onBack: () -> Unit) {
    ModuleExampleScaffold(title = "RAM Drive Block Device", onBack = onBack) {
        item {
            SectionCard(title = "What This Module Does") {
                BodyText("It creates /dev/ramdrive0, a 16 MiB disk whose contents live in kernel memory. Linux treats it like any other disk: you can format it, mount it and store files on it.\n\nEverything on it is lost when the module is unloaded or the machine restarts.\n\nIt needs Linux 6.11 or later, because older kernels set up disks differently. The code was checked against the kernel source, but it has not been compiled or run.")
            }
        }
        item {
            SectionCard(title = "ramdrive.c") {
                CodeBlock(RAMDRIVE_SOURCE)
            }
        }
        item {
            SectionCard(title = "How It Works") {
                BodyText("Sectors — the block layer always counts in 512-byte sectors. Shifting by SECTOR_SHIFT (9) converts between sectors and bytes.")
                BodyText("\nbio — one I/O request: an operation, a starting sector and a list of memory segments. bio_for_each_segment walks the list, and each segment is copied to or from our memory.")
                BodyText("\nmemcpy_from_bvec / memcpy_to_bvec — map the segment's page, copy, and unmap it.")
                BodyText("\nbio_endio — reports that the request is finished. Without it, the program waiting for the I/O hangs forever.")
                BodyText("\nNo lock — like a real disk, the driver does not order overlapping requests. The filesystem and page cache above it do that.")
                BodyText("\ngoto cleanup — if a step fails, the labels undo the earlier steps in reverse order.")
            }
        }
        item {
            SectionCard(title = "Compile") {
                BodyText("No special kernel flags are needed: only module support, the block layer and the headers of the running kernel. Put ramdrive.c and this Makefile in one folder:")
                CodeBlock(RAMDRIVE_MAKEFILE)
                CodeBlock(
                    """# Debian / Ubuntu
sudo apt install build-essential \
    linux-headers-$(uname -r)

make
ls *.ko
# ramdrive.ko"""
                )
            }
        }
        item {
            SectionCard(title = "Load It") {
                CodeBlock(
                    """sudo insmod ramdrive.ko
sudo dmesg | tail -1
# ramdrive: /dev/ramdrive0, 16 MiB

lsblk /dev/ramdrive0
# NAME      SIZE TYPE MOUNTPOINTS
# ramdrive0  16M disk"""
                )
            }
        }
        item {
            SectionCard(title = "Format And Mount It") {
                BodyText("A new drive is empty, so it needs a filesystem before it can be mounted. Check the device name carefully: mkfs erases whatever it is pointed at.")
                CodeBlock(
                    """# Create a filesystem (needed after every load)
sudo mkfs.ext4 /dev/ramdrive0

# Mount it
sudo mkdir -p /mnt/ramdrive
sudo mount /dev/ramdrive0 /mnt/ramdrive

# Use it
echo "hello" | sudo tee /mnt/ramdrive/test.txt
cat /mnt/ramdrive/test.txt
df -h /mnt/ramdrive"""
                )
                BodyText("df shows a little less than 16 MiB because ext4 keeps its own bookkeeping on the drive. Some filesystems, such as XFS, refuse to work on a drive this small.")
            }
        }
        item {
            SectionCard(title = "Unmount And Unload It") {
                CodeBlock(
                    """# 1. Unmount (note: umount, not "unmount")
sudo umount /mnt/ramdrive

# 2. Unload: this destroys the data
sudo rmmod ramdrive

# 3. Optional: remove the empty folder
sudo rmdir /mnt/ramdrive"""
                )
                BodyText("After umount the data is still in memory, so you can mount the drive again. Only rmmod or a restart erases it.")
            }
        }
        item {
            SectionCard(title = "If Something Is Busy") {
                CodeBlock(
                    """umount: target is busy
  -> a program or shell is still using it
     cd ~
     sudo fuser -vm /mnt/ramdrive
     sudo lsof +f -- /mnt/ramdrive

rmmod: Module ramdrive is in use
  -> it is still mounted or open
     findmnt /dev/ramdrive0
     sudo umount /mnt/ramdrive"""
                )
                BodyText("Avoid rmmod -f. Forcing out a driver that is in use can crash the kernel.")
            }
        }
        item {
            SectionCard(title = "What To Use In Real Life") {
                BodyText("This module is for learning. Linux already includes better tools:")
                CodeBlock(
                    """# tmpfs: files in RAM, no disk or mkfs needed
sudo mount -t tmpfs -o size=16M tmpfs /mnt/ram

# brd: the kernel's own RAM disk driver
# (rd_size is in KiB)
sudo modprobe brd rd_nr=1 rd_size=16384
sudo mkfs.ext4 /dev/ram0"""
                )
                BodyText("tmpfs is the usual choice. It only uses memory for the files it holds, and it can be swapped out. brd is useful when you need a real block device, for example to test a filesystem. It allocates pages when they are first written, while our example takes all 16 MiB at once.")
            }
        }
    }
}
