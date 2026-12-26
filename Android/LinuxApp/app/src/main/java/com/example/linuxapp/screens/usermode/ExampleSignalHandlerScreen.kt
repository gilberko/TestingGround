package com.example.linuxapp.screens.usermode

import androidx.compose.runtime.Composable
import com.example.linuxapp.screens.kernel.BodyText
import com.example.linuxapp.screens.kernel.CodeBlock
import com.example.linuxapp.screens.kernel.ModuleExampleScaffold
import com.example.linuxapp.screens.kernel.SectionCard

private const val SIGNAL_SOURCE = """/* signals.c - handle some signals, and show which
 * ones cannot be handled */
#define _GNU_SOURCE
#include <errno.h>
#include <signal.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <unistd.h>

/* The only safe kind of variable to share with a handler */
static volatile sig_atomic_t got_int;
static volatile sig_atomic_t got_term;
static volatile sig_atomic_t got_hup;
static volatile sig_atomic_t got_usr1;

/* The handler only takes a note. main() does the work. */
static void on_signal(int sig)
{
    switch (sig) {
    case SIGINT:  got_int = 1;  break;
    case SIGTERM: got_term = 1; break;
    case SIGHUP:  got_hup = 1;  break;
    case SIGUSR1: got_usr1 = 1; break;
    }
}

static int add_handler(int sig)
{
    struct sigaction sa;

    memset(&sa, 0, sizeof(sa));
    sa.sa_handler = on_signal;
    sigemptyset(&sa.sa_mask);
    return sigaction(sig, &sa, NULL);
}

/* Show that the kernel refuses these handlers */
static void try_impossible(int sig, const char *name)
{
    if (add_handler(sig) < 0)
        printf("Cannot handle %s: %s\n",
               name, strerror(errno));
}

int main(void)
{
    static const int handled[] = {
        SIGINT, SIGTERM, SIGHUP, SIGUSR1
    };
    sigset_t block, wait_mask;
    int ctrl_c_count = 0;
    size_t i;

    /* Hold the signals back until we are ready */
    sigemptyset(&block);
    for (i = 0; i < 4; i++)
        sigaddset(&block, handled[i]);
    if (sigprocmask(SIG_BLOCK, &block, &wait_mask) < 0) {
        perror("sigprocmask");
        return 1;
    }

    for (i = 0; i < 4; i++) {
        if (add_handler(handled[i]) < 0) {
            perror("sigaction");
            return 1;
        }
        /* While waiting, let this signal through */
        sigdelset(&wait_mask, handled[i]);
    }

    try_impossible(SIGKILL, "SIGKILL");
    try_impossible(SIGSTOP, "SIGSTOP");

    printf("My PID is %d\n", (int)getpid());
    fflush(stdout);

    for (;;) {
        /* Let the signals in and sleep, in one step.
         * Returns after a handler has run. */
        sigsuspend(&wait_mask);

        if (got_usr1) {
            got_usr1 = 0;
            printf("SIGUSR1: still working\n");
        }
        if (got_hup) {
            got_hup = 0;
            printf("SIGHUP: reloading settings\n");
        }
        if (got_int) {
            got_int = 0;
            ctrl_c_count++;
            printf("SIGINT: Ctrl+C number %d of 3\n",
                   ctrl_c_count);
        }
        if (got_term || ctrl_c_count == 3) {
            printf("Cleaning up and leaving\n");
            return 0;
        }
        fflush(stdout);
    }
}"""

@Composable
fun ExampleSignalHandlerScreen(onBack: () -> Unit) {
    ModuleExampleScaffold(title = "Signal Handler", onBack = onBack) {
        item {
            SectionCard(title = "What This Program Does") {
                BodyText("It installs a handler for four signals and waits for them:\n\n• SIGUSR1: prints that it is still working\n• SIGHUP: pretends to reload its settings\n• SIGINT (Ctrl+C): counts, and leaves at the third one\n• SIGTERM: cleans up and leaves\n\nAt the start it also tries to handle SIGKILL and SIGSTOP, to show that the kernel refuses.\n\nThe code was checked against the documentation, but it has not been compiled or run.")
            }
        }
        item {
            SectionCard(title = "signals.c") {
                CodeBlock(SIGNAL_SOURCE)
            }
        }
        item {
            SectionCard(title = "Compile, Run And Test") {
                CodeBlock(
                    """gcc -Wall -Wextra -o signals signals.c
./signals
# Cannot handle SIGKILL: Invalid argument
# Cannot handle SIGSTOP: Invalid argument
# My PID is 4321

# In another terminal, with your own PID:
kill -USR1 4321    # SIGUSR1: still working
kill -HUP 4321     # SIGHUP: reloading settings
kill 4321          # SIGTERM: cleaning up, leaving

# Start it again and try the one it cannot stop:
kill -KILL 4321    # the shell reports: Killed"""
                )
                BodyText("After SIGKILL there is no \"Cleaning up\" line. The program gets no chance to run any more code.")
            }
        }
        item {
            SectionCard(title = "Signals We Cannot Stop") {
                CodeBlock(
                    """SIGKILL  (9)   kills the process
SIGSTOP  (19)  freezes the process
               (19 on x86 and ARM)"""
                )
                BodyText("These two cannot be handled, blocked or ignored. sigaction() fails with EINVAL, and sigprocmask() silently leaves them out.\n\nOnly SIGKILL kills. SIGSTOP suspends the process until SIGCONT arrives.\n\nThe reason is control: the administrator must always be able to stop a program, even a broken or malicious one.")
            }
        }
        item {
            SectionCard(title = "Killed By Default, But Can Be Handled") {
                CodeBlock(
                    """SIGINT   Ctrl+C
SIGTERM  polite request to end (default of kill)
SIGHUP   the terminal was closed
SIGQUIT  Ctrl+\, also writes a core dump
SIGPIPE  wrote to a closed pipe or socket
SIGALRM  a timer ended
SIGUSR1  free for your own use
SIGUSR2  free for your own use"""
                )
                BodyText("Without a handler, each of these ends the process. A program should react to SIGTERM by cleaning up and leaving. Service managers and docker stop send SIGTERM first and SIGKILL if the program takes too long.")
            }
        }
        item {
            SectionCard(title = "SIGSEGV And Other Faults") {
                BodyText("SIGSEGV, SIGBUS, SIGFPE and SIGILL report an error in the program itself. You can install a handler, but that does not repair anything. When the handler returns, the same instruction usually runs again and fails again, forever.\n\nIf such a signal comes from a real fault while it is blocked or ignored, the kernel kills the process anyway.\n\nSIGABRT is similar: abort() ends the process even if your handler returns.\n\nUse these handlers only to write a short message and then end the program.")
            }
        }
        item {
            SectionCard(title = "Why The Handler Does So Little") {
                BodyText("A signal can interrupt the program at any point, for example in the middle of printf or malloc. If the handler calls the same function, the program can hang or corrupt its memory.\n\nInside a handler, call only async-signal-safe functions. write() and _exit() are safe. printf(), malloc() and exit() are not. The full list is in: man 7 signal-safety\n\nSetting a volatile sig_atomic_t variable is always safe, so the handler sets a flag and main() does the rest.")
            }
        }
        item {
            SectionCard(title = "Why sigsuspend?") {
                BodyText("With pause(), a signal could arrive just after the flags were checked and just before the program goes to sleep. The program would then sleep although there is work to do.\n\nHere the signals stay blocked while main() works. sigsuspend() unblocks them and sleeps in a single step, so no signal falls into the gap.")
            }
        }
        item {
            SectionCard(title = "Good To Know") {
                BodyText("• Ordinary signals are not counted. If SIGUSR1 arrives five times while it is blocked, the handler runs once.\n\n• Use sigaction() rather than signal(), whose behaviour differs between systems.\n\n• A handler can interrupt calls such as read(), which then fail with EINTR. The SA_RESTART flag restarts many of them automatically.\n\n• A process stuck in uninterruptible sleep (state D in ps) dies from SIGKILL only when that sleep ends.")
            }
        }
    }
}
