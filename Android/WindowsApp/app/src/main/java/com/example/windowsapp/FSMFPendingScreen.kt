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
fun FSMFPendingScreen(navController: NavController) {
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
            text = "PENDING",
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

        SectionHeader("WHAT PENDING MEANS")
        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "Pending an operation means telling the Filter Manager \"I am not done with this I/O yet — don't let it continue down the stack, and don't return to the caller.\" The operation is parked; you resume it later, possibly from a different thread, after some async work (a user-mode round trip, a timer, a scan on a worker thread).\n\n" +
            "A pended operation holds up the calling thread (for synchronous I/O) or simply isn't completed yet (for async I/O). You OWN it until you complete it — if you lose it, the caller hangs forever."
        )

        Spacer(modifier = Modifier.height(16.dp))

        SectionHeader("PENDING FROM A PRE-OPERATION")
        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "The normal place to pend. Return FLT_PREOP_PENDING from your pre-op. The Filter Manager stops processing the operation and waits. You resume it later — from ANY thread — with FltCompletePendedPreOperation, supplying the real return value the pre-op would have given:"
        )
        Spacer(modifier = Modifier.height(8.dp))
        CodeBlock(
            "FLT_PREOP_CALLBACK_STATUS PreRead(\n" +
            "    PFLT_CALLBACK_DATA Data,\n" +
            "    PCFLT_RELATED_OBJECTS FltObjects,\n" +
            "    PVOID* CompletionContext)\n" +
            "{\n" +
            "    if (!FLT_IS_IRP_OPERATION(Data))\n" +
            "        return FLT_PREOP_SUCCESS_NO_CALLBACK;\n\n" +
            "    QueueForLater(Data);        // park it\n" +
            "    return FLT_PREOP_PENDING;   // we own it now\n" +
            "}\n\n" +
            "// later, on a worker thread:\n" +
            "FltCompletePendedPreOperation(\n" +
            "    Data,\n" +
            "    FLT_PREOP_SUCCESS_NO_CALLBACK, // or COMPLETE etc.\n" +
            "    NULL);"
        )

        Spacer(modifier = Modifier.height(16.dp))

        SectionHeader("CAN YOU PEND FROM A POST-OPERATION?")
        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "Yes, but it is a different mechanism. In a post-op you cannot return FLT_PREOP_PENDING — you return FLT_POSTOP_MORE_PROCESSING_REQUIRED. That halts the completion walk and keeps the operation alive. You resume it later with FltCompletePendedPostOperation.\n\n" +
            "Critical restriction: post-op can run at DISPATCH_LEVEL and in an arbitrary thread, and during teardown the Filter Manager DRAINS outstanding operations. If the FLTFL_POST_OPERATION_DRAINING flag is set in your post-op Flags, the filter is being torn down — you MUST NOT pend. Return FLT_POSTOP_FINISHED_PROCESSING immediately and clean up."
        )
        Spacer(modifier = Modifier.height(8.dp))
        CodeBlock(
            "FLT_POSTOP_CALLBACK_STATUS PostRead(\n" +
            "    PFLT_CALLBACK_DATA Data,\n" +
            "    PCFLT_RELATED_OBJECTS FltObjects,\n" +
            "    PVOID Ctx,\n" +
            "    FLT_POST_OPERATION_FLAGS Flags)\n" +
            "{\n" +
            "    if (Flags & FLTFL_POST_OPERATION_DRAINING)\n" +
            "        return FLT_POSTOP_FINISHED_PROCESSING;\n\n" +
            "    QueueWorkItem(Data);\n" +
            "    return FLT_POSTOP_MORE_PROCESSING_REQUIRED;\n" +
            "}\n\n" +
            "// later:\n" +
            "FltCompletePendedPostOperation(Data);"
        )
        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "If your post-op pends, it also usually needs to be able to run at PASSIVE_LEVEL to do its work. Use FltDoCompletionProcessingWhenSafe, or queue to a worker, so the heavy work runs at PASSIVE_LEVEL."
        )

        Spacer(modifier = Modifier.height(16.dp))

        SectionHeader("WHAT CAN AND CANNOT BE PENDED")
        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "You can pend IRP-based operations. You must NOT pend fast I/O or FS filter (callback) operations — those have no IRP to park and no mechanism to resume them asynchronously; the Filter Manager expects a synchronous answer.\n\n" +
            "Also do not pend:\n" +
            "  - Paging I/O that is on a path that cannot block (you can deadlock the memory manager).\n" +
            "  - Operations where you are not at a point you can safely block the requestor.\n\n" +
            "If you want to do async work on a fast-I/O operation, the trick is to force it to an IRP: return FLT_PREOP_DISALLOW_FASTIO from the pre-op, and the I/O manager reissues it as an IRP-based operation, which you can then pend."
        )

        Spacer(modifier = Modifier.height(16.dp))

        SectionHeader("HOW TO CHECK THAT YOU CAN PEND")
        Spacer(modifier = Modifier.height(8.dp))
        BodyText("Guard every pend with the operation-type macros before you commit:")
        Spacer(modifier = Modifier.height(8.dp))
        CodeBlock(
            "if (!FLT_IS_IRP_OPERATION(Data)) {\n" +
            "    // fast I/O or FS-filter op: cannot pend\n" +
            "    return FLT_PREOP_DISALLOW_FASTIO; // or pass through\n" +
            "}\n\n" +
            "// Useful classifiers:\n" +
            "//   FLT_IS_IRP_OPERATION(Data)      -> pendable\n" +
            "//   FLT_IS_FASTIO_OPERATION(Data)   -> NOT pendable\n" +
            "//   FLT_IS_FS_FILTER_OPERATION(Data)-> NOT pendable\n\n" +
            "// Paging I/O is still an IRP op, but check it:\n" +
            "//   Data->Iopb->IrpFlags & IRP_PAGING_IO\n" +
            "//   Data->Iopb->IrpFlags & IRP_SYNCHRONOUS_PAGING_IO"
        )

        Spacer(modifier = Modifier.height(16.dp))

        SectionHeader("WHAT IS CANCELLATION?")
        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "Cancellation is the I/O manager asking to abort an operation that is still outstanding — the caller closed the handle, called CancelIo / CancelIoEx, or the thread/process exited while your filter was sitting on the pended operation.\n\n" +
            "Is it always supported? No. A pended operation is only cancellable if YOU wire up a cancel path. If you park an operation in a plain list with no cancel hook, it simply cannot be cancelled — and that is a bug: a hung handle that CancelIo cannot free. Some operations are also inherently non-cancellable; you honour that by simply never registering a cancel for them."
        )

        Spacer(modifier = Modifier.height(16.dp))

        SectionHeader("SUPPORTING CANCELLATION: THE CANCEL-SAFE QUEUE")
        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "The Filter Manager gives you a cancel-safe queue (FltCbdq) so you do not have to hand-roll cancel locking. You provide six callbacks; the framework calls Cancel for you when the operation is aborted while queued."
        )
        Spacer(modifier = Modifier.height(8.dp))
        CodeBlock(
            "FltCbdqInitialize(\n" +
            "    Filter, &Cbdq,\n" +
            "    QInsertIo,   // put on your list\n" +
            "    QRemoveIo,   // take a specific one off\n" +
            "    QPeekNextIo, // find the next to service\n" +
            "    QAcquire,    // lock\n" +
            "    QRelease,    // unlock\n" +
            "    QCancel);    // complete w/ STATUS_CANCELLED\n\n" +
            "// pend: enqueue (registers the cancel hook)\n" +
            "FltCbdqInsertIo(&Cbdq, Data, NULL, NULL);\n" +
            "return FLT_PREOP_PENDING;\n\n" +
            "// service later: dequeue, then complete\n" +
            "data = FltCbdqRemoveNextIo(&Cbdq, NULL);\n" +
            "if (data)\n" +
            "    FltCompletePendedPreOperation(data,\n" +
            "        FLT_PREOP_SUCCESS_NO_CALLBACK, NULL);"
        )

        Spacer(modifier = Modifier.height(16.dp))

        SectionHeader("AVOIDING THE CANCEL vs COMPLETE RACE")
        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "The danger: your worker thread decides to complete an operation at the same instant the caller cancels it. If both run, you complete the same operation twice and bugcheck.\n\n" +
            "The rule that removes the race: whoever successfully REMOVES the operation from the queue owns it. The queue's lock makes removal atomic.\n\n" +
            "  - Worker removes first (FltCbdqRemoveNextIo returns the op): the cancel callback can no longer find it, so Cancel does nothing. The worker completes it.\n" +
            "  - Cancel fires first: the framework removes it and completes it with STATUS_CANCELLED. Your worker's FltCbdqRemoveNextIo now returns NULL, so it touches nothing.\n\n" +
            "Never call FltCompletePendedPreOperation on an operation that is still in the queue — always dequeue first. After FltCbdqInsertIo returns, do not touch Data again until you have removed it, because the cancel callback may already have completed it."
        )

        Spacer(modifier = Modifier.height(16.dp))

        SectionHeader("SEE THE WORKED EXAMPLE")
        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "The CODE EXAMPLES hub (Kernel Programming -> CODE EXAMPLES -> MINIFILTER) contains a complete, compiled cancel-safe-queue minifilter that delays reads of a .slow file by one second and completes a cancelled read immediately. It shows the QInsert/QRemove/QPeek/QAcquire/QRelease/QCancel callbacks end to end."
        )

        Spacer(modifier = Modifier.height(32.dp))

        HackerButton("BACK") { navController.popBackStack() }
    }
}
