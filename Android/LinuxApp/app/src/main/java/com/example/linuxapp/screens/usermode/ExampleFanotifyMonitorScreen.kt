package com.example.linuxapp.screens.usermode

import androidx.compose.runtime.Composable
import com.example.linuxapp.screens.kernel.BodyText
import com.example.linuxapp.screens.kernel.CodeBlock
import com.example.linuxapp.screens.kernel.ModuleExampleScaffold
import com.example.linuxapp.screens.kernel.SectionCard

private const val FANOTIFY_SOURCE = """/* dirmon.c - print file activity in one directory */
#define _GNU_SOURCE
#include <errno.h>
#include <fcntl.h>
#include <limits.h>
#include <poll.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <sys/fanotify.h>
#include <unistd.h>

#define WATCHED (FAN_OPEN | FAN_MODIFY | \
                 FAN_CLOSE_WRITE | FAN_CLOSE_NOWRITE)

/* The name of the process, if it still exists */
static void process_name(int pid, char *name, size_t size)
{
    char path[64];
    FILE *f;

    snprintf(name, size, "?");
    snprintf(path, sizeof(path), "/proc/%d/comm", pid);
    f = fopen(path, "re");
    if (!f)
        return;
    if (fgets(name, (int)size, f))
        name[strcspn(name, "\n")] = '\0';
    fclose(f);
}

/* The path behind an open file descriptor */
static void file_path(int fd, char *path, size_t size)
{
    char link[64];
    ssize_t n;

    snprintf(link, sizeof(link), "/proc/self/fd/%d", fd);
    n = readlink(link, path, size - 1);
    if (n < 0) {
        snprintf(path, size, "?");
        return;
    }
    path[n] = '\0';
}

static void print_event(
        const struct fanotify_event_metadata *event)
{
    char path[PATH_MAX];
    char name[64];

    process_name(event->pid, name, sizeof(name));
    file_path(event->fd, path, sizeof(path));

    /* One event can carry several flags */
    if (event->mask & FAN_OPEN)
        printf("OPEN ");
    if (event->mask & FAN_MODIFY)
        printf("MODIFY ");
    if (event->mask & FAN_CLOSE_WRITE)
        printf("CLOSE_WRITE ");
    if (event->mask & FAN_CLOSE_NOWRITE)
        printf("CLOSE_NOWRITE ");
    printf("pid=%d (%s) %s\n", event->pid, name, path);
}

/* Read and handle all events that are waiting */
static void handle_events(int fan)
{
    struct fanotify_event_metadata buf[200];
    struct fanotify_event_metadata *event;
    ssize_t len;

    len = read(fan, buf, sizeof(buf));
    if (len < 0) {
        if (errno == EAGAIN || errno == EINTR)
            return;
        perror("read");
        exit(1);
    }

    for (event = buf; FAN_EVENT_OK(event, len);
         event = FAN_EVENT_NEXT(event, len)) {
        if (event->vers != FANOTIFY_METADATA_VERSION) {
            fprintf(stderr, "Unexpected event version\n");
            exit(1);
        }
        if (event->fd < 0) {
            printf("Too many events, some were lost\n");
            continue;
        }
        /* Do not report our own activity */
        if (event->pid != getpid())
            print_event(event);

        close(event->fd);   /* or we run out of fds */
    }
}

int main(int argc, char **argv)
{
    struct pollfd pfd;
    int fan;

    if (argc != 2) {
        fprintf(stderr, "Usage: %s <directory>\n", argv[0]);
        return 1;
    }
    setvbuf(stdout, NULL, _IOLBF, 0);

    /* FAN_CLASS_NOTIF: only be told, never block */
    fan = fanotify_init(FAN_CLASS_NOTIF | FAN_CLOEXEC |
                        FAN_NONBLOCK,
                        O_RDONLY | O_LARGEFILE | O_CLOEXEC);
    if (fan < 0) {
        perror("fanotify_init");
        return 1;
    }

    /* Watch the files directly inside the directory */
    if (fanotify_mark(fan, FAN_MARK_ADD | FAN_MARK_ONLYDIR,
                      WATCHED | FAN_EVENT_ON_CHILD,
                      AT_FDCWD, argv[1]) < 0) {
        perror("fanotify_mark");
        return 1;
    }
    printf("Monitoring %s (Ctrl+C to stop)\n", argv[1]);

    pfd.fd = fan;
    pfd.events = POLLIN;
    for (;;) {
        /* Sleep until something happens */
        if (poll(&pfd, 1, -1) < 0) {
            if (errno == EINTR)
                continue;
            perror("poll");
            return 1;
        }
        if (pfd.revents & POLLIN)
            handle_events(fan);
    }
}"""

private const val FANOTIFY_BLOCKING = """/* 1. Ask for a class that may decide */
fan = fanotify_init(FAN_CLASS_CONTENT | FAN_CLOEXEC |
                    FAN_NONBLOCK,
                    O_RDONLY | O_LARGEFILE | O_CLOEXEC);

/* 2. Add the permission event */
#define WATCHED (FAN_OPEN_PERM | FAN_MODIFY | \
                 FAN_CLOSE_WRITE | FAN_CLOSE_NOWRITE)

/* 3. The rule: refuse files ending in .secret */
static int is_allowed(int fd)
{
    char path[PATH_MAX];
    size_t len;

    file_path(fd, path, sizeof(path));
    len = strlen(path);
    return len < 7 ||
           strcmp(path + len - 7, ".secret") != 0;
}

/* 4. In handle_events(), just before close(event->fd) */
if (event->mask & FAN_OPEN_PERM) {
    struct fanotify_response answer = {
        .fd = event->fd,
        .response = is_allowed(event->fd) ? FAN_ALLOW
                                          : FAN_DENY,
    };

    if (write(fan, &answer, sizeof(answer)) < 0)
        perror("write");
}

/* 5. In print_event() */
if (event->mask & FAN_OPEN_PERM)
    printf("OPEN_PERM ");"""

private const val FANOTIFY_EXEC = """/* 1. Add the execution event */
#define WATCHED (FAN_OPEN | FAN_OPEN_EXEC | FAN_MODIFY | \
                 FAN_CLOSE_WRITE | FAN_CLOSE_NOWRITE)

/* 2. In print_event() */
if (event->mask & FAN_OPEN_EXEC)
    printf("OPEN_EXEC ");"""

private const val FANOTIFY_EXEC_BLOCKING = """/* 2. Instead of FAN_OPEN_PERM */
#define WATCHED (FAN_OPEN_EXEC_PERM | FAN_MODIFY | \
                 FAN_CLOSE_WRITE | FAN_CLOSE_NOWRITE)

/* 3. The rule: refuse to run files ending in .blocked */
static int is_allowed(int fd)
{
    char path[PATH_MAX];
    size_t len;

    file_path(fd, path, sizeof(path));
    len = strlen(path);
    return len < 8 ||
           strcmp(path + len - 8, ".blocked") != 0;
}

/* 4. In handle_events(), just before close(event->fd) */
if (event->mask & FAN_OPEN_EXEC_PERM) {
    struct fanotify_response answer = {
        .fd = event->fd,
        .response = is_allowed(event->fd) ? FAN_ALLOW
                                          : FAN_DENY,
    };

    if (write(fan, &answer, sizeof(answer)) < 0)
        perror("write");
}

/* 5. In print_event() */
if (event->mask & FAN_OPEN_EXEC_PERM)
    printf("OPEN_EXEC_PERM ");"""

@Composable
fun ExampleFanotifyMonitorScreen(onBack: () -> Unit) {
    ModuleExampleScaffold(title = "File Monitoring With fanotify", onBack = onBack) {
        item {
            SectionCard(title = "What This Program Does") {
                BodyText("It monitors the directory that you give as a parameter. When a program opens, changes or closes a file there, it prints the event, the process ID, the process name and the full path.\n\nIt only observes and never blocks access to a file. A later card shows how to change it so that it can.\n\nThe program, and each of the changes below, compile without warnings for Linux, but they have not been run.")
            }
        }
        item {
            SectionCard(title = "dirmon.c") {
                CodeBlock(FANOTIFY_SOURCE)
            }
        }
        item {
            SectionCard(title = "Compile, Run And Test") {
                CodeBlock(
                    """gcc -Wall -Wextra -o dirmon dirmon.c
mkdir -p /tmp/watched
sudo ./dirmon /tmp/watched
# Monitoring /tmp/watched (Ctrl+C to stop)

# In another terminal:
echo hello > /tmp/watched/a.txt
cat /tmp/watched/a.txt

# The first terminal shows something like:
# OPEN pid=4100 (bash) /tmp/watched/a.txt
# MODIFY pid=4100 (bash) /tmp/watched/a.txt
# CLOSE_WRITE pid=4100 (bash) /tmp/watched/a.txt
# OPEN pid=4188 (cat) /tmp/watched/a.txt
# CLOSE_NOWRITE pid=4188 (cat) /tmp/watched/a.txt"""
                )
                BodyText("The kernel may merge events that happen close together, so you can also see OPEN MODIFY CLOSE_WRITE on one line. If a process has already ended, its name is shown as a question mark.")
            }
        }
        item {
            SectionCard(title = "How It Works") {
                BodyText("fanotify_init — creates the monitoring group and returns a descriptor. The second parameter sets how the kernel opens the files it hands to us.")
                BodyText("\nfanotify_mark — says what to watch. FAN_EVENT_ON_CHILD means the files inside the directory, and FAN_MARK_ONLYDIR fails if the path is not a directory.")
                BodyText("\nread — returns one or more events. FAN_EVENT_OK and FAN_EVENT_NEXT walk through them.")
                BodyText("\nevent->fd — the kernel opens the affected file for us. /proc/self/fd gives its path. Each one must be closed.")
                BodyText("\npoll and FAN_NONBLOCK — the program sleeps in poll without using the CPU, and read never waits.")
                BodyText("\nCtrl+C — ends the program. The kernel then removes the marks by itself.")
            }
        }
        item {
            SectionCard(title = "Monitoring Files Opened For Execution") {
                BodyText("Can we see that a file is being opened in order to run it? Yes. Since Linux 5.0 there is a separate event for this, FAN_OPEN_EXEC. Two small changes are enough:")
                CodeBlock(FANOTIFY_EXEC)
                CodeBlock(
                    """cp /bin/ls /tmp/watched/myls

/tmp/watched/myls            # run it
# OPEN OPEN_EXEC pid=4210 (bash) /tmp/watched/myls

cat /tmp/watched/myls > /dev/null    # only read it
# OPEN pid=4215 (cat) /tmp/watched/myls"""
                )
                BodyText("Running a file is also a normal open, so OPEN and OPEN_EXEC appear together. To see only executions, set WATCHED to FAN_OPEN_EXEC alone.")
                BodyText("\nThe rest of the program stays the same. FAN_CLASS_NOTIF is still enough, because we only observe.")
                BodyText("\nWhat is reported:")
                BodyText("• Files that are run directly, with execve() or execveat().")
                BodyText("• ./script.sh is reported. bash script.sh is not: there bash is the program that runs, and it opens the script only to read it. The same is true for python script.py.")
                BodyText("• Shared libraries (.so) are opened in the normal way, so they appear only as OPEN.")
                BodyText("\nThe event is created before the new program replaces the old one. The name can therefore still be that of the program that started it, such as bash, or already the new one. The process ID is correct in both cases.")
                BodyText("\nOn kernels older than 5.0, fanotify_mark fails with EINVAL.")
            }
        }
        item {
            SectionCard(title = "Changing It To Block Access") {
                BodyText("Permission events make the kernel stop the other program inside open() until we answer. Make these changes:")
                CodeBlock(FANOTIFY_BLOCKING)
                CodeBlock(
                    """echo x | sudo tee /tmp/watched/b.secret
# tee: /tmp/watched/b.secret: Operation not permitted"""
                )
                BodyText("FAN_ALLOW lets the program continue. FAN_DENY makes its open() fail with EPERM, even for root.\n\nUse FAN_ACCESS_PERM to decide on reads, or FAN_OPEN_EXEC_PERM to decide only when a file is executed (next card).")
            }
        }
        item {
            SectionCard(title = "Blocking Only Execution") {
                BodyText("FAN_OPEN_EXEC_PERM (Linux 5.0) asks us only when a file is opened to be run. Start from the previous card. Step 1, FAN_CLASS_CONTENT, stays the same, and these steps replace the others:")
                CodeBlock(FANOTIFY_EXEC_BLOCKING)
                CodeBlock(
                    """cp /bin/ls /tmp/watched/myls.blocked

/tmp/watched/myls.blocked
# bash: /tmp/watched/myls.blocked: Operation not permitted

# Reading it still works:
cat /tmp/watched/myls.blocked > /dev/null"""
                )
                BodyText("This is not complete protection. A copy outside the directory still runs, and bash script.sh still works, because bash only reads the script. To control execution on a real system, use a security module such as AppArmor or SELinux, or fapolicyd, which is built on fanotify.")
            }
        }
        item {
            SectionCard(title = "Be Careful When Blocking") {
                BodyText("• Answer every permission event, including those of your own process. Until you do, the other program hangs.")
                BodyText("\n• Never open a watched file yourself from the thread that answers. It would wait for an answer that only it can give. Use event->fd, which causes no new events.")
                BodyText("\n• Answer before you close event->fd, because the answer uses that number to identify the event.")
                BodyText("\n• Test in a small directory, never on / or /usr. One mistake there can freeze the whole system. If the program ends, the kernel allows all waiting requests.")
                BodyText("\n• FAN_CLASS_NOTIF does not allow permission events: fanotify_mark fails with EINVAL.")
                BodyText("\n• The kernel needs CONFIG_FANOTIFY_ACCESS_PERMISSIONS=y. Check with: grep FANOTIFY /boot/config-$(uname -r)")
            }
        }
        item {
            SectionCard(title = "Limits") {
                BodyText("• Root is needed (CAP_SYS_ADMIN). Since Linux 5.13 other users can use a restricted fanotify, but this program needs more than that.\n\n• Only files directly in the directory are watched, not those in subdirectories. FAN_MARK_FILESYSTEM (Linux 4.20) watches the whole filesystem.\n\n• Creating, deleting and renaming have their own events: FAN_CREATE, FAN_DELETE and FAN_MOVE (Linux 5.1). They need the FAN_REPORT_FID family of flags, which report file handles instead of open descriptors.\n\n• Changes made through mmap() are not reported.\n\n• For a simple tool without root, inotify is often enough. It does not tell you which process did it, and it cannot block.")
            }
        }
    }
}
