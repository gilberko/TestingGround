package com.example.linuxapp.screens.usermode

import androidx.compose.runtime.Composable
import com.example.linuxapp.screens.kernel.BodyText
import com.example.linuxapp.screens.kernel.CodeBlock
import com.example.linuxapp.screens.kernel.ModuleExampleScaffold
import com.example.linuxapp.screens.kernel.SectionCard

private const val FORKEXEC_SOURCE = """/* forkexec.c - start another program and wait for it */
#include <errno.h>
#include <stdio.h>
#include <string.h>
#include <sys/types.h>
#include <sys/wait.h>
#include <unistd.h>

int main(int argc, char **argv)
{
    /* What to run if nothing is given.
     * Both lists must end with NULL. */
    char *default_args[] = { "/bin/ls", "-l", "/", NULL };
    char *child_env[] = {
        "PATH=/usr/bin:/bin", "LANG=C", NULL
    };
    char **child_args = argc > 1 ? &argv[1] : default_args;
    pid_t pid;
    int status;

    printf("Parent: my PID is %d\n", (int)getpid());

    /* Empty the output buffer. Otherwise the child gets a
     * copy of it, and the text may appear twice. */
    fflush(stdout);

    pid = fork();
    if (pid < 0) {
        perror("fork");
        return 1;
    }

    if (pid == 0) {
        /* ---------- Only the child runs this ---------- */
        printf("Child: my PID is %d, my parent is %d\n",
               (int)getpid(), (int)getppid());
        fflush(stdout);

        execve(child_args[0], child_args, child_env);

        /* We get here only if execve failed */
        fprintf(stderr, "Child: cannot run %s: %s\n",
                child_args[0], strerror(errno));
        _exit(127);
    }

    /* ---------- Only the parent runs this ---------- */
    printf("Parent: I created child %d\n", (int)pid);
    fflush(stdout);

    while (waitpid(pid, &status, 0) < 0) {
        if (errno != EINTR) {
            perror("waitpid");
            return 1;
        }
    }

    if (WIFEXITED(status))
        printf("Parent: child ended with exit code %d\n",
               WEXITSTATUS(status));
    else if (WIFSIGNALED(status))
        printf("Parent: child was killed by signal %d\n",
               WTERMSIG(status));
    return 0;
}"""

@Composable
fun ExampleForkExecveScreen(onBack: () -> Unit) {
    ModuleExampleScaffold(title = "Fork and Execve", onBack = onBack) {
        item {
            SectionCard(title = "What This Program Does") {
                BodyText("It creates a child process with fork(). The child uses execve() to become a different program, and the parent waits until it ends and prints the result.\n\nWithout arguments the child runs ls -l /. You can also give it another program to run.\n\nThe code was checked against the documentation, but it has not been compiled or run.")
                CodeBlock(
                    """parent (PID 5000)
   |
 fork() -------------> child (PID 5001)
   |                   the same program
   |                      |
   |                   execve("/bin/ls")
   |                      |
waitpid()              now it is ls,
   : sleeps            still PID 5001
   :                      |
   : <----------------- ends, exit code 0
prints the result"""
                )
            }
        }
        item {
            SectionCard(title = "forkexec.c") {
                CodeBlock(FORKEXEC_SOURCE)
            }
        }
        item {
            SectionCard(title = "Compile And Run") {
                CodeBlock(
                    """gcc -Wall -Wextra -o forkexec forkexec.c
./forkexec
# Parent: my PID is 5000
# Parent: I created child 5001
# Child: my PID is 5001, my parent is 5000
# ... the output of ls -l / ...
# Parent: child ended with exit code 0

# Another program. Give the full path.
./forkexec /bin/echo hello
# hello
# Parent: child ended with exit code 0

# A program that does not exist
./forkexec /bin/nothing
# Child: cannot run /bin/nothing: No such file or directory
# Parent: child ended with exit code 127

# A program that is killed
./forkexec /bin/sh -c 'kill -9 $$'
# Parent: child was killed by signal 9"""
                )
                BodyText("The PIDs will differ. The line of the parent and the first line of the child may also change places, because after fork() both run at the same time.")
            }
        }
        item {
            SectionCard(title = "fork(): One Call, Two Returns") {
                CodeBlock(
                    """fork() returns    in
the child's PID   the parent
0                 the child
-1                the parent, if it failed"""
                )
                BodyText("The child is a copy of the parent and continues from the same line. The return value is how each one knows who it is.\n\nThe copy is cheap. Memory is shared until one of them writes to it. The fork() and clone() screen explains this.")
            }
        }
        item {
            SectionCard(title = "execve(): No Return") {
                BodyText("execve() doesn't create a process. It replaces the program inside the current one. If it succeeds it never returns, because the code that called it is gone. So any line after it runs only if it failed.\n\nIt takes three things:\n\n• the path of the program\n• the arguments. The first one is the program's own name\n• the environment variables, as NAME=value\n\nBoth lists end with NULL.")
            }
        }
        item {
            SectionCard(title = "What Stays and What Is Replaced") {
                CodeBlock(
                    """Stays                       Replaced or reset
PID and parent              the code
open files (*)              all the memory
current directory           signal handlers
user and group (**)         threads: only one is left
ignored signals             program name

*  except files opened with O_CLOEXEC
** except for setuid programs, such as sudo"""
                )
                BodyText("Open files staying open is what makes the shell's ls > file.txt work. After fork() and before execve(), the child connects its output to the file. ls knows nothing about it.\n\nIt is also a risk: a file that you forgot is open in the new program too. Use O_CLOEXEC when you open files.")
            }
        }
        item {
            SectionCard(title = "Why _exit and Not exit?") {
                BodyText("If execve() fails, the child is still a copy of our program. exit() would run the cleanup functions of the parent a second time and print any text left in the copied buffers. _exit() ends the process directly.\n\nThe code 127 is a convention from the shell for a command that was not found.")
            }
        }
        item {
            SectionCard(title = "Why Wait? Zombies") {
                BodyText("When a child ends, the kernel keeps its exit code until the parent asks for it. Until then the child is a zombie: it uses no memory of its own, but still takes a place in the process table. ps shows it as <defunct>.\n\nwaitpid() collects the exit code and removes the zombie. A server that starts many children and never waits will run out of PIDs.\n\nIf the parent ends first, the child gets a new parent, usually PID 1, which collects it.")
            }
        }
        item {
            SectionCard(title = "The exec Family") {
                CodeBlock(
                    """Function   Arguments   Searches PATH?  Environment
execve     array       no              you give it
execv      array       no              the current one
execvp     array       yes             the current one
execvpe    array       yes             you give it
execl      one by one  no              the current one
execlp     one by one  yes             the current one
execle     one by one  no              you give it"""
                )
                BodyText("Only execve is the system call. The others are functions of the C library that end up calling it.\n\nThe letters help: v = vector (array), l = list, p = PATH, e = environment.")
                CodeBlock(
                    """char *args[] = { "ls", "-l", NULL };
execvp("ls", args);          /* finds /usr/bin/ls */

execlp("ls", "ls", "-l", (char *)NULL);"""
                )
            }
        }
        item {
            SectionCard(title = "Good To Know") {
                BodyText("• posix_spawn() does both steps in one call. It is a good choice if you change little between fork and exec.\n\n• In a program with several threads, only the thread that called fork() exists in the child. Until execve(), call only async-signal-safe functions there. printf() is not one of them. This example has a single thread, so it is fine.\n\n• system() is simpler, but it runs a shell. Never give it text that came from a user.\n\n• If you know Windows: CreateProcess() does the work of fork() and execve() together.\n\nThe Tracepoint example, in the kernel module examples, shows these two calls from the kernel's side.")
            }
        }
    }
}
