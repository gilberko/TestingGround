package com.example.windowsapp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.windowsapp.ui.theme.HackerGreen

@Composable
fun ForkSnapshotsScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 48.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        Text(
            text = "fork() IN WINDOWS?",
            color = HackerGreen,
            fontFamily = FontFamily.Monospace,
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "─".repeat(28),
            color = HackerGreen,
            fontFamily = FontFamily.Monospace,
            fontSize = 14.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        SectionHeader("IS THERE A fork() ON WINDOWS?")
        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "Not in the Win32 sense. Win32 has no POSIX fork() — the create-a-process model is CreateProcessW, which loads a fresh image into a brand-new address space (spawn), not a copy of the caller.\n\n" +
            "The kernel CAN duplicate an address space, though. The native primitive is NtCreateProcessEx, which optionally takes a parent process handle and builds the new process from a copy-on-write clone of the parent's address space. This is exactly what the POSIX / SUA subsystem and WSL1 used to emulate fork(): ntdll!RtlCloneUserProcess wraps NtCreateProcessEx + NtCreateThreadEx to produce a true forked child.\n\n" +
            "For everyday user-mode code there is one documented, supported way to get a fork-like copy of a running process: the Process Snapshotting (PSS) API."
        )

        Spacer(modifier = Modifier.height(16.dp))

        SectionHeader("THE PROCESS SNAPSHOTTING (PSS) API")
        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "PSS (kernel32 / processsnapshot.h) captures a point-in-time snapshot of another process so you can read it at leisure while the live process keeps running."
        )
        Spacer(modifier = Modifier.height(8.dp))
        CodeBlock(
            "HPSS snapshot;\n" +
            "PssCaptureSnapshot(\n" +
            "    hProcess,              // target, opened with\n" +
            "                           // the rights the flags need\n" +
            "    captureFlags,          // PSS_CAPTURE_*\n" +
            "    threadContextFlags,    // CONTEXT_ALL etc.\n" +
            "    &snapshot);\n\n" +
            "// ... read it: PssQuerySnapshot(snapshot, ...)\n" +
            "// ... or hand it to MiniDumpWriteDump ...\n\n" +
            "PssFreeSnapshot(GetCurrentProcess(), snapshot);"
        )
        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "Internally the call chain is:\n\n" +
            "  kernel32!PssCaptureSnapshot\n" +
            "    -> ntdll!PssNtCaptureSnapshot\n" +
            "      -> ntdll!NtCreateProcessEx   (for a VA clone)\n\n" +
            "So a snapshot that clones the address space really does create a new (hidden) process object underneath — the same kernel service fork() would use."
        )

        Spacer(modifier = Modifier.height(16.dp))

        SectionHeader("JUST MEMORY, OR THREADS TOO?")
        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "It depends entirely on the PSS_CAPTURE_FLAGS you pass. Memory and threads are SEPARATE, opt-in flags — a snapshot can be memory-only, threads-only, or both:"
        )
        Spacer(modifier = Modifier.height(8.dp))
        CodeBlock(
            "MEMORY\n" +
            "  PSS_CAPTURE_VA_SPACE\n" +
            "    region metadata (the VAD layout)\n" +
            "  PSS_CAPTURE_VA_CLONE\n" +
            "    an ACTUAL clone of cloneable pages:\n" +
            "    all MEM_PRIVATE + shareable sections.\n" +
            "    needs PROCESS_VM_READ on the handle.\n" +
            "  PSS_CAPTURE_HANDLES / _HANDLE_* \n" +
            "    the handle table + handle info\n\n" +
            "THREADS (independent of the above)\n" +
            "  PSS_CAPTURE_THREADS\n" +
            "    thread list: IDs and basic info\n" +
            "  PSS_CAPTURE_THREAD_CONTEXT\n" +
            "    the CPU register context per thread\n" +
            "  PSS_CAPTURE_THREAD_CONTEXT_EXTENDED\n" +
            "    extended/control context"
        )
        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "So the answer to \"does the snapshot have the same threads?\": only if you asked for PSS_CAPTURE_THREADS. Even then what you get is a frozen DESCRIPTION of the threads (IDs, and optionally their saved register context) — not live, running threads. A snapshot does not schedule anything."
        )

        Spacer(modifier = Modifier.height(16.dp))

        SectionHeader("THE VA CLONE — THE fork-LIKE PART")
        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "PSS_CAPTURE_VA_CLONE is the closest thing to fork() a normal app can reach. Under the hood it is implemented with process reflection: ntdll!RtlCreateProcessReflection (undocumented) creates a lightweight 'reflected' / clone process whose address space is a copy-on-write view of the target's.\n\n" +
            "Key properties of that clone:\n\n" +
            "  - It holds a frozen copy of the target's MEMORY.\n" +
            "  - It is suspended / inert — the clone is NOT scheduled to run the parent's code. There is no running duplicate thread resuming after the call the way a POSIX child returns from fork().\n" +
            "  - Copy-on-write means the capture is cheap and the live process is only briefly paused while the clone is set up, then continues.\n\n" +
            "In short: it is a memory fork, not an execution fork. You snapshot to READ a consistent copy, not to branch execution."
        )

        Spacer(modifier = Modifier.height(16.dp))

        SectionHeader("DUMPING THE SNAPSHOT")
        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "The main reason to clone the VA space is to dump it. MiniDumpWriteDump accepts a PSS snapshot handle (through the MINIDUMP_CALLBACK / handle parameter), so you dump the frozen clone while the real process runs on:"
        )
        Spacer(modifier = Modifier.height(8.dp))
        CodeBlock(
            "// 1. clone memory + threads\n" +
            "PssCaptureSnapshot(hProc,\n" +
            "    PSS_CAPTURE_VA_CLONE |\n" +
            "    PSS_CAPTURE_THREADS |\n" +
            "    PSS_CAPTURE_THREAD_CONTEXT |\n" +
            "    PSS_CAPTURE_HANDLES,\n" +
            "    CONTEXT_ALL, &snap);\n\n" +
            "// 2. dump the clone (live proc keeps running)\n" +
            "MiniDumpWriteDump(/* clone from snap */ ...);\n\n" +
            "// 3. release\n" +
            "PssFreeSnapshot(GetCurrentProcess(), snap);"
        )
        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "Because the dump reads the clone instead of the live process, the target is suspended for microseconds instead of for the whole (possibly multi-second) dump write. That is the whole point of reflection."
        )

        Spacer(modifier = Modifier.height(16.dp))

        SectionHeader("DOES WERFAULT USE THIS?")
        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "Yes. Windows Error Reporting and the Windows Diagnostic Infrastructure (WDI) use process reflection / snapshots so that generating a crash dump freezes the faulting process for as little time as possible. WerFault clones the process, then dumps the clone — the same reflection mechanism PSS exposes.\n\n" +
            "This is why the crash handler can capture a huge full-memory dump of a busy process without hanging it for the entire write."
        )

        Spacer(modifier = Modifier.height(16.dp))

        SectionHeader("WHY SECURITY TOOLS CARE")
        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "The same PSS_CAPTURE_VA_CLONE trick is abused to dump LSASS: clone LSASS, then dump the clone. The handle to the ORIGINAL lsass.exe was opened only with the rights the clone needs, and the subsequent read targets the clone — an attempt to look less like the classic 'open lsass with PROCESS_VM_READ and MiniDumpWriteDump' pattern.\n\n" +
            "Defenders now watch for exactly this: e.g. Elastic ships a detection rule for an LSASS process clone created via PssCaptureSnapshot (parent = the real lsass). PPL on LSASS still blocks it, because the clone cannot be created without sufficient access to the protected original in the first place.\n\n" +
            "So PSS is a legitimate diagnostics API that doubles as a credential-dumping primitive — which is why it shows up in both the WER internals and the EDR detection catalogue."
        )

        Spacer(modifier = Modifier.height(32.dp))

        HackerButton("BACK") { navController.popBackStack() }
    }
}
