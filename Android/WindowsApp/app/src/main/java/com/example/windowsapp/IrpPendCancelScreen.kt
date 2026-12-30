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
fun IrpPendCancelScreen(navController: NavController) {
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
            text = "IRP PEND AND CANCELLATIONS",
            color = HackerGreen,
            fontFamily = FontFamily.Monospace,
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp,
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

        SectionHeader("PENDING AN IRP")
        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "A dispatch routine that cannot finish an IRP right now pends it: it keeps the IRP, tells the I/O manager the request is not done, and completes it later from a DPC, a timer, a work item, or another thread."
        )
        Spacer(modifier = Modifier.height(8.dp))
        CodeBlock(
            "NTSTATUS DispatchRead(PDEVICE_OBJECT dev, PIRP Irp)\n" +
            "{\n" +
            "    IoMarkIrpPending(Irp);     // tell the I/O mgr\n" +
            "    QueueIrp(dev, Irp);        // keep it\n" +
            "    return STATUS_PENDING;     // not done yet\n" +
            "}\n\n" +
            "// later, when data is ready:\n" +
            "Irp->IoStatus.Status      = STATUS_SUCCESS;\n" +
            "Irp->IoStatus.Information = bytes;\n" +
            "IoCompleteRequest(Irp, IO_NO_INCREMENT);"
        )
        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "IoMarkIrpPending sets SL_PENDING_RETURNED in your stack location so the I/O manager knows the dispatch returned without completing. The two facts — call IoMarkIrpPending AND return STATUS_PENDING — must always travel together."
        )

        Spacer(modifier = Modifier.height(16.dp))

        SectionHeader("CAN YOU ALWAYS PEND?")
        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "No.\n\n" +
            "  - Synchronous paging I/O (IRP_PAGING_IO | IRP_SYNCHRONOUS_PAGING_IO) is on the memory manager's critical path; blocking it can deadlock the system. Don't park it.\n" +
            "  - Some PnP (IRP_MJ_PNP) and power (IRP_MJ_POWER) minor functions have strict rules about synchronous vs asynchronous handling — power IRPs in particular must follow the power-management protocol, not be freely queued.\n" +
            "  - If a higher driver sent the IRP synchronously and is waiting on your completion in a way that assumes forward progress, pending can stall it.\n\n" +
            "And the contract is absolute: once you return STATUS_PENDING you MUST eventually complete the IRP. Two classic bugs corrupt the I/O manager's accounting:\n" +
            "  1. Returning STATUS_PENDING without calling IoMarkIrpPending.\n" +
            "  2. Calling IoMarkIrpPending but then completing the IRP synchronously and returning the completion status.\n" +
            "Mark-pending and return-pending are all-or-nothing."
        )

        Spacer(modifier = Modifier.height(16.dp))

        SectionHeader("WHAT IS IRP CANCELLATION?")
        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "While an IRP sits in your queue, the request behind it may be abandoned. The I/O manager then CANCELS the IRP: it calls IoCancelIrp, which sets Irp->Cancel = TRUE and invokes the IRP's registered cancel routine so the IRP can be completed with STATUS_CANCELLED instead of hanging.\n\n" +
            "When does it happen?\n" +
            "  - The app calls CancelIo / CancelIoEx on the handle.\n" +
            "  - The app closes the file handle with I/O still outstanding.\n" +
            "  - The thread or process that issued the I/O exits (the I/O manager walks that thread's IRP list and cancels each one)."
        )

        Spacer(modifier = Modifier.height(16.dp))

        SectionHeader("DOES EVERY IRP SUPPORT CANCELLATION?")
        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "Only if the driver holding it registered a cancel routine. An IRP with no cancel routine cannot be cancelled while you hold it — CancelIo will not free it, and a handle close can hang. So \"supporting cancellation\" is something YOU opt into for every IRP you choose to pend.\n\n" +
            "Conversely, an IRP you are actively processing (not queued) usually has no cancel routine set — you only register one for the window during which the IRP is parked and nobody is working on it."
        )

        Spacer(modifier = Modifier.height(16.dp))

        SectionHeader("HOW TO SUPPORT IT — REGISTER UNDER THE LOCK")
        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "The cancel routine pointer inside every IRP is protected by the global cancel spin lock. Acquire it, set the routine, enqueue the IRP, release — all atomically, so the IRP can't be cancelled in the gap between queueing it and arming the cancel routine:"
        )
        Spacer(modifier = Modifier.height(8.dp))
        CodeBlock(
            "KIRQL oldIrql;\n" +
            "IoAcquireCancelSpinLock(&oldIrql);\n" +
            "IoSetCancelRoutine(Irp, MyCancelRoutine);\n" +
            "InsertTailList(&dev->PendingQueue,\n" +
            "    &Irp->Tail.Overlay.ListEntry);\n" +
            "IoReleaseCancelSpinLock(oldIrql);\n" +
            "IoMarkIrpPending(Irp);\n" +
            "return STATUS_PENDING;"
        )

        Spacer(modifier = Modifier.height(16.dp))

        SectionHeader("AVOIDING THE COMPLETE vs CANCEL RACE")
        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "Your worker may want to complete an IRP at the same moment the I/O manager cancels it. The cancel spin lock arbitrates. To complete, clear the cancel routine under the lock and read its OLD value:"
        )
        Spacer(modifier = Modifier.height(8.dp))
        CodeBlock(
            "IoAcquireCancelSpinLock(&oldIrql);\n" +
            "PDRIVER_CANCEL old = IoSetCancelRoutine(Irp, NULL);\n" +
            "RemoveEntryList(&Irp->Tail.Overlay.ListEntry);\n" +
            "IoReleaseCancelSpinLock(oldIrql);\n\n" +
            "if (old == NULL) {\n" +
            "    // cancel routine is ALREADY running on\n" +
            "    // another CPU - it will complete the IRP.\n" +
            "    // Do NOT touch the IRP.\n" +
            "    return;\n" +
            "}\n" +
            "// We cleared it first -> we own the IRP.\n" +
            "Irp->IoStatus.Status      = STATUS_SUCCESS;\n" +
            "Irp->IoStatus.Information = bytes;\n" +
            "IoCompleteRequest(Irp, IO_NO_INCREMENT);"
        )
        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "The cancel routine side is the mirror image. It is entered WITH the cancel spin lock held — release it first, then dequeue and complete:"
        )
        Spacer(modifier = Modifier.height(8.dp))
        CodeBlock(
            "VOID MyCancelRoutine(PDEVICE_OBJECT dev, PIRP Irp)\n" +
            "{\n" +
            "    IoReleaseCancelSpinLock(Irp->CancelIrql);\n" +
            "    RemoveEntryList(&Irp->Tail.Overlay.ListEntry);\n" +
            "    Irp->IoStatus.Status      = STATUS_CANCELLED;\n" +
            "    Irp->IoStatus.Information = 0;\n" +
            "    IoCompleteRequest(Irp, IO_NO_INCREMENT);\n" +
            "}"
        )
        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "The invariant: exactly one side sees a non-NULL pointer / finds the IRP in the queue, so exactly one side completes it. IoSetCancelRoutine's return value is the handshake."
        )

        Spacer(modifier = Modifier.height(16.dp))

        SectionHeader("THE MODERN WAY: IoCsq")
        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "Hand-rolling the cancel-spin-lock dance is error-prone. The I/O manager ships a cancel-safe queue (IoCsq) that encapsulates it. You provide callbacks; the framework handles the locking and the race:"
        )
        Spacer(modifier = Modifier.height(8.dp))
        CodeBlock(
            "IoCsqInitialize(&csq,\n" +
            "    CsqInsertIrp, CsqRemoveIrp,\n" +
            "    CsqPeekNextIrp,\n" +
            "    CsqAcquireLock, CsqReleaseLock,\n" +
            "    CsqCompleteCanceledIrp);\n\n" +
            "// pend: the CSQ arms the cancel routine for you\n" +
            "IoCsqInsertIrp(&csq, Irp, NULL);\n" +
            "return STATUS_PENDING;\n\n" +
            "// service: dequeue (returns NULL if cancelled)\n" +
            "PIRP irp = IoCsqRemoveNextIrp(&csq, NULL);\n" +
            "if (irp) { /* we own it, complete it */ }"
        )
        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "Same ownership rule as the minifilter FltCbdq: whoever removes the IRP owns it. IoCsqRemoveNextIrp returning NULL means it was already cancelled and completed — touch nothing. See also the IRP screen for the lower-level cancel-routine details."
        )

        Spacer(modifier = Modifier.height(32.dp))

        HackerButton("BACK") { navController.popBackStack() }
    }
}
