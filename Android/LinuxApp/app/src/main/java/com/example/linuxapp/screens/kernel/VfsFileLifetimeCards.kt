package com.example.linuxapp.screens.kernel

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
private fun Gap() = Spacer(Modifier.height(8.dp))

fun LazyListScope.vfsFileLifetimeCards() {
    item {
        SectionCard(title = "Does the VFS Count References?") {
            BodyText("Yes. Every open file is a kernel object, struct file, with a reference counter. The object lives as long as somebody holds a reference. When the last one is dropped, the VFS calls the driver's or filesystem's .release() and frees it.")
            Gap()
            BodyText("The counter belongs to struct file, not to the file descriptor. A descriptor is just a number: an index in the process's table. An occupied entry in the table is one reference.")
            CodeBlock(
                """process A, fd 3 --+
process A, fd 7 --+--> struct file --> dentry --> inode
process B, fd 3 --+     f_ref = 4
a mapping (VMA) --+     offset, flags"""
            )
            BodyText("The field is called f_ref since Linux 6.13. Before that it was f_count. Checked against the Linux 7.4 source.")
        }
    }
    item {
        SectionCard(title = "What Increases the Count") {
            CodeBlock(
                """open()                 a NEW struct file, count = 1
dup, dup2, dup3,       +1  another descriptor for the
fcntl(F_DUPFD)             same struct file
fork()                 +1  for each descriptor that the
                           child inherits
                       +1  for each file mapping copied
mmap(fd)               +1  held by the mapping (VMA)
send the fd through    +1  while the message is in the
a Unix socket              socket's queue
receive it             +1  for the receiver's new fd
io_uring: register     +1  until it is unregistered
a file
fget(), get_file()     +1  a driver keeps the file"""
            )
            BodyText("Opening the same file twice doesn't increase anything. It creates two separate struct file objects, each with its own offset, count = 1. What they share is the inode.")
        }
    }
    item {
        SectionCard(title = "What Decreases the Count") {
            CodeBlock(
                """close(fd)              -1
dup2(old, new)         -1  for whatever was open in new
process exit           -1  for each descriptor and each
(also when killed)         mapping
execve()               -1  for each descriptor marked
                           close-on-exec (O_CLOEXEC)
                       -1  for each file mapping
munmap()               -1  when the mapping is gone
a queued message is    -1
received or discarded
fput()                 -1  the driver is done with it"""
            )
            BodyText("After fork(), closing a file in the child doesn't close it in the parent. This is also why a pipe reader never sees end-of-file if some process forgot to close its copy of the write end.")
        }
    }
    item {
        SectionCard(title = "What Doesn't Hold a Reference") {
            BodyText("• A new thread. Threads share one descriptor table, so there are no additional entries. The table has its own counter, and the files are closed when the last thread exits.")
            Gap()
            BodyText("• read(), write(), ioctl(): at most a temporary reference during the call. This way, the file can't disappear if another thread closes it in the middle. If the table isn't shared, the kernel (fdget) skips even that, to be faster.")
            Gap()
            BodyText("• epoll. Adding a file to epoll doesn't keep it open. When the last reference is dropped, it is removed from epoll automatically. But close() alone isn't enough if a dup'ed copy exists: events continue to arrive.")
        }
    }
    item {
        SectionCard(title = "Example") {
            CodeBlock(
                """                                          count
int fd  = open("data.bin", O_RDWR);         1
int fd2 = dup(fd);                          2
void *p = mmap(NULL, 4096, PROT_READ,
               MAP_SHARED, fd, 0);          3
close(fd);                                  2
close(fd2);                                 1
/* no descriptor left, p still works */
munmap(p, 4096);                            0
/* only now: release() and free */"""
            )
            BodyText("More about mmap, and what it means for a driver: Writing Linux Kernel Modules → Driver mmap() Implementation, tab File Reference Count.")
        }
    }
    item {
        SectionCard(title = "The Last Reference") {
            CodeBlock(
                """close(fd)
  remove the entry from the table; fd is free for reuse
  f_op->flush()                 on EVERY close()
  drop the reference
     not the last?  finished
     the last one:  __fput(file)
        remove it from epoll, release its locks
        f_op->release()         ONCE per struct file
        drop the module reference (fops_put)
        drop the dentry and mount references
        free struct file"""
            )
            BodyText("• close() runs this cleanup before it returns.")
            Gap()
            BodyText("• fput() from other places, such as munmap(), only schedules it. It runs just before the task returns to user space. In an interrupt or a kernel thread, a workqueue does it a little later. This is why fput() is safe even when the caller can't sleep, although .release() may sleep.")
        }
    }
    item {
        SectionCard(title = ".flush or .release?") {
            CodeBlock(
                """             .flush              .release
called       at each close()     at the last reference
how often    many times          once
used for     reporting write     freeing private_data,
             errors (NFS)        stopping the device"""
            )
            BodyText("Most drivers need only .release. Its return value is ignored: the user can't get an error from there.")
        }
    }
    item {
        SectionCard(title = "The Objects Below: dentry and inode") {
            BodyText("They have counters of their own. An open struct file holds a reference to its dentry and mount, and the dentry holds one to the inode.")
            Gap()
            BodyText("• Deleted but still open: unlink() removes the name. The inode has a separate count of names (i_nlink), and the data is freed only when there are no names AND no users. So a deleted log file still takes up disk space while a process has it open. Find those with: sudo lsof +L1")
            Gap()
            BodyText("• Unmounting fails with \"target is busy\" while a file on it is open, or mapped.")
            Gap()
            BodyText("• When their count reaches 0, dentries and inodes usually stay in memory as a cache. A shrinker frees them when memory is short. See Memory Management → Reclaim & Shrinkers.")
        }
    }
    item {
        SectionCard(title = "In a Kernel Module") {
            CodeBlock(
                """#include <linux/file.h>

/* in an ioctl: the user passed us an fd */
struct file *f = fget(fd);      /* +1, or NULL */
if (!f)
    return -EBADF;

ctx->file = f;                  /* safe to keep */

/* later, exactly once */
fput(ctx->file);                /* -1 */"""
            )
            BodyText("• Never store the fd number for later. By then the process may have closed it, and the same number may refer to another file. In a kernel thread it has no meaning at all.")
            Gap()
            BodyText("• A forgotten fput() means the file never closes, and its filesystem can't be unmounted. One too many frees it while it is in use.")
            Gap()
            BodyText("• Avoid cycles. If a file's private data holds a reference to the file itself, its count never reaches 0 and .release() never runs.")
        }
    }
}
