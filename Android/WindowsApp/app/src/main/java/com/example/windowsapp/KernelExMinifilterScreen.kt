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
fun KernelExMinifilterScreen(navController: NavController) {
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
            text = "SAMPLE FILE SYSTEM\nMINIFILTER",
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

        Spacer(modifier = Modifier.height(8.dp))
        SectionHeader(
            "WHAT IT DOES"
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "A minifilter sits between programs and the file system and is called for file operations on every volume. This one watches two operations and prints them with DbgPrint, once before they reach the file system (PRE-operation) and once after (POST-operation):\n" +
            "\n" +
            "• IRP_MJ_CREATE: a file is opened or created.\n" +
            "• IRP_MJ_CLEANUP: the last handle to an open file was closed.\n" +
            "\n" +
            "It changes nothing. Later on this page a second driver shows how to PEND an operation and complete it later."
        )

        Spacer(modifier = Modifier.height(16.dp))
        SectionHeader(
            "WHAT IS CLEANUP?"
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "When a program opens a file, the kernel creates a FILE_OBJECT, and the program gets a handle to it. DuplicateHandle or inheritance can create more handles to the same FILE_OBJECT. Two different messages mark its end:"
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "• IRP_MJ_CLEANUP: the LAST HANDLE was closed. No program can use this open file any more. It arrives in the context of the process that closed the handle. The file system releases byte range locks here, and a file marked for deletion is normally deleted at this stage.\n" +
            "\n" +
            "• IRP_MJ_CLOSE: the LAST REFERENCE to the FILE_OBJECT is gone. This can be much later, because the Cache Manager and the Memory Manager keep their own references, for example for a mapped file."
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "So reads and writes can still arrive AFTER cleanup: cached data that is written to disk later, or a memory mapped view. If you want to know \"the program finished with the file\" (for example, to scan it after it was written), cleanup is the right moment. If you want to free what you remember about the file object, wait for close, or use a stream handle context."
        )

        Spacer(modifier = Modifier.height(16.dp))
        SectionHeader(
            "THE CODE: SampleFlt.c"
        )

        Spacer(modifier = Modifier.height(8.dp))
        SourceBlock(
            "// SampleFlt.c\n" +
            "#include <fltKernel.h>\n" +
            "\n" +
            "static PFLT_FILTER g_Filter;\n" +
            "\n" +
            "DRIVER_INITIALIZE DriverEntry;\n" +
            "\n" +
            "static VOID PrintName(PCSTR What,\n" +
            "                      PFLT_CALLBACK_DATA Data)\n" +
            "{\n" +
            "    PFLT_FILE_NAME_INFORMATION info = NULL;\n" +
            "    NTSTATUS status = FltGetFileNameInformation(\n" +
            "        Data,\n" +
            "        FLT_FILE_NAME_OPENED |\n" +
            "        FLT_FILE_NAME_QUERY_DEFAULT,\n" +
            "        &info);\n" +
            "\n" +
            "    if (NT_SUCCESS(status)) {\n" +
            "        DbgPrint(\"SampleFlt: %s PID %lu %wZ\\n\",\n" +
            "            What, FltGetRequestorProcessId(Data),\n" +
            "            &info->Name);\n" +
            "        FltReleaseFileNameInformation(info);\n" +
            "    } else {\n" +
            "        // Normal for some opens\n" +
            "        DbgPrint(\"SampleFlt: %s PID %lu \"\n" +
            "                 \"(no name, 0x%08X)\\n\",\n" +
            "            What, FltGetRequestorProcessId(Data),\n" +
            "            status);\n" +
            "    }\n" +
            "}\n" +
            "\n" +
            "static FLT_PREOP_CALLBACK_STATUS FLTAPI PreCreate(\n" +
            "    PFLT_CALLBACK_DATA Data,\n" +
            "    PCFLT_RELATED_OBJECTS FltObjects,\n" +
            "    PVOID* CompletionContext)\n" +
            "{\n" +
            "    UNREFERENCED_PARAMETER(FltObjects);\n" +
            "    *CompletionContext = NULL;\n" +
            "    PrintName(\"pre-create \", Data);\n" +
            "\n" +
            "    // Call our post-operation too\n" +
            "    return FLT_PREOP_SUCCESS_WITH_CALLBACK;\n" +
            "}\n" +
            "\n" +
            "static FLT_POSTOP_CALLBACK_STATUS FLTAPI PostCreate(\n" +
            "    PFLT_CALLBACK_DATA Data,\n" +
            "    PCFLT_RELATED_OBJECTS FltObjects,\n" +
            "    PVOID CompletionContext,\n" +
            "    FLT_POST_OPERATION_FLAGS Flags)\n" +
            "{\n" +
            "    UNREFERENCED_PARAMETER(CompletionContext);\n" +
            "\n" +
            "    // Instance is being detached: do nothing\n" +
            "    if (Flags & FLTFL_POST_OPERATION_DRAINING)\n" +
            "        return FLT_POSTOP_FINISHED_PROCESSING;\n" +
            "\n" +
            "    // Only now do we know if the open worked\n" +
            "    DbgPrint(\"SampleFlt: post-create FO %p \"\n" +
            "             \"status 0x%08X\\n\",\n" +
            "        FltObjects->FileObject,\n" +
            "        Data->IoStatus.Status);\n" +
            "    return FLT_POSTOP_FINISHED_PROCESSING;\n" +
            "}\n" +
            "\n" +
            "static FLT_PREOP_CALLBACK_STATUS FLTAPI PreCleanup(\n" +
            "    PFLT_CALLBACK_DATA Data,\n" +
            "    PCFLT_RELATED_OBJECTS FltObjects,\n" +
            "    PVOID* CompletionContext)\n" +
            "{\n" +
            "    UNREFERENCED_PARAMETER(FltObjects);\n" +
            "    *CompletionContext = NULL;\n" +
            "    PrintName(\"pre-cleanup\", Data);\n" +
            "    return FLT_PREOP_SUCCESS_WITH_CALLBACK;\n" +
            "}\n" +
            "\n" +
            "static FLT_POSTOP_CALLBACK_STATUS FLTAPI PostCleanup(\n" +
            "    PFLT_CALLBACK_DATA Data,\n" +
            "    PCFLT_RELATED_OBJECTS FltObjects,\n" +
            "    PVOID CompletionContext,\n" +
            "    FLT_POST_OPERATION_FLAGS Flags)\n" +
            "{\n" +
            "    UNREFERENCED_PARAMETER(CompletionContext);\n" +
            "    if (Flags & FLTFL_POST_OPERATION_DRAINING)\n" +
            "        return FLT_POSTOP_FINISHED_PROCESSING;\n" +
            "\n" +
            "    DbgPrint(\"SampleFlt: post-cleanup FO %p \"\n" +
            "             \"status 0x%08X\\n\",\n" +
            "        FltObjects->FileObject,\n" +
            "        Data->IoStatus.Status);\n" +
            "    return FLT_POSTOP_FINISHED_PROCESSING;\n" +
            "}\n" +
            "\n" +
            "static NTSTATUS FLTAPI FilterUnload(\n" +
            "    FLT_FILTER_UNLOAD_FLAGS Flags)\n" +
            "{\n" +
            "    UNREFERENCED_PARAMETER(Flags);\n" +
            "    // Waits for callbacks that are running\n" +
            "    FltUnregisterFilter(g_Filter);\n" +
            "    DbgPrint(\"SampleFlt: unloaded\\n\");\n" +
            "    return STATUS_SUCCESS;\n" +
            "}\n" +
            "\n" +
            "// Allows \"fltmc detach\"\n" +
            "static NTSTATUS FLTAPI QueryTeardown(\n" +
            "    PCFLT_RELATED_OBJECTS FltObjects,\n" +
            "    FLT_INSTANCE_QUERY_TEARDOWN_FLAGS Flags)\n" +
            "{\n" +
            "    UNREFERENCED_PARAMETER(FltObjects);\n" +
            "    UNREFERENCED_PARAMETER(Flags);\n" +
            "    return STATUS_SUCCESS;\n" +
            "}\n" +
            "\n" +
            "static const FLT_OPERATION_REGISTRATION g_Ops[] = {\n" +
            "    { IRP_MJ_CREATE,  0, PreCreate,  PostCreate },\n" +
            "    { IRP_MJ_CLEANUP, 0, PreCleanup, PostCleanup },\n" +
            "    { IRP_MJ_OPERATION_END }\n" +
            "};\n" +
            "\n" +
            "static const FLT_REGISTRATION g_Registration = {\n" +
            "    .Size = sizeof(FLT_REGISTRATION),\n" +
            "    .Version = FLT_REGISTRATION_VERSION,\n" +
            "    .OperationRegistration = g_Ops,\n" +
            "    .FilterUnloadCallback = FilterUnload,\n" +
            "    .InstanceQueryTeardownCallback = QueryTeardown,\n" +
            "};\n" +
            "\n" +
            "NTSTATUS DriverEntry(PDRIVER_OBJECT DriverObject,\n" +
            "                     PUNICODE_STRING RegistryPath)\n" +
            "{\n" +
            "    NTSTATUS status;\n" +
            "    UNREFERENCED_PARAMETER(RegistryPath);\n" +
            "\n" +
            "    status = FltRegisterFilter(DriverObject,\n" +
            "        &g_Registration, &g_Filter);\n" +
            "    if (!NT_SUCCESS(status))\n" +
            "        return status;\n" +
            "\n" +
            "    status = FltStartFiltering(g_Filter);\n" +
            "    if (!NT_SUCCESS(status))\n" +
            "        FltUnregisterFilter(g_Filter);\n" +
            "    else\n" +
            "        DbgPrint(\"SampleFlt: filtering\\n\");\n" +
            "    return status;\n" +
            "}"
        )

        Spacer(modifier = Modifier.height(16.dp))
        SectionHeader(
            "HOW IT WORKS"
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "REGISTRATION. FltRegisterFilter gives the Filter Manager the table of operations. Nothing happens until FltStartFiltering, which attaches an instance of the filter to each volume."
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "PRE-OPERATION. Its return value decides what happens next:"
        )

        Spacer(modifier = Modifier.height(8.dp))
        CodeBlock(
            "FLT_PREOP_SUCCESS_WITH_CALLBACK\n" +
            "  continue, and call my post-operation\n" +
            "FLT_PREOP_SUCCESS_NO_CALLBACK\n" +
            "  continue, I do not need the post\n" +
            "FLT_PREOP_COMPLETE\n" +
            "  stop here: I set Data->IoStatus myself\n" +
            "  (this is how an open is blocked)\n" +
            "FLT_PREOP_PENDING\n" +
            "  wait: I will continue it later\n" +
            "FLT_PREOP_DISALLOW_FASTIO\n" +
            "  refuse fast I/O, send it as an IRP\n" +
            "FLT_PREOP_SYNCHRONIZE\n" +
            "  call my post-operation in this same thread"
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "To block an open in PreCreate:"
        )

        Spacer(modifier = Modifier.height(8.dp))
        CodeBlock(
            "Data->IoStatus.Status = STATUS_ACCESS_DENIED;\n" +
            "Data->IoStatus.Information = 0;\n" +
            "return FLT_PREOP_COMPLETE;"
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "POST-OPERATION. The result is known: Data->IoStatus.Status says whether the open succeeded. A post-create runs at PASSIVE_LEVEL, but other post-operations can run at DISPATCH_LEVEL. That is why the post functions print only numbers and not a file name (%wZ is allowed only at PASSIVE_LEVEL)."
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "FILE NAMES. The name in the FILE_OBJECT is not reliable, so we ask the Filter Manager with FltGetFileNameInformation and release the result. OPENED means the name as the caller gave it. NORMALIZED gives the full long name, but costs more."
        )

        Spacer(modifier = Modifier.height(16.dp))
        SectionHeader(
            "PENDING AN OPERATION"
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "Sometimes the decision takes time: a service must scan the file, or a user must answer. Blocking the thread inside the pre-operation is the simple way, and it is common for IRP_MJ_CREATE, which is always synchronous for the caller at this stage. For reads and writes it is better to PEND: return at once, keep the operation in a queue, and continue it later from another thread."
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "The rules:\n" +
            "\n" +
            "• Only IRP based operations can be pended. Check FLT_IS_IRP_OPERATION. For fast I/O return FLT_PREOP_DISALLOW_FASTIO, and it comes again as an IRP.\n" +
            "\n" +
            "• Put the operation in the queue, return FLT_PREOP_PENDING, and leave CompletionContext NULL. After the insert, do not touch Data: another thread may already have completed it.\n" +
            "\n" +
            "• Do not pend paging I/O or nested I/O (IoGetTopLevelIrp is not NULL). The system may be holding locks and can deadlock.\n" +
            "\n" +
            "• The operation continues in another thread, maybe in another process. If it uses a user buffer, call FltLockUserBuffer before pending.\n" +
            "\n" +
            "• Every pended operation must be completed exactly once, also when the volume or the filter goes away."
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "CANCELLED IRPs. The program can call CancelIoEx, or its thread can end, while its IRP is waiting in our queue. If we ignore that, the thread cannot finish and the process hangs. If we handle it ourselves, there is a dangerous race between \"cancel\" and \"complete\". The solution is the CANCEL-SAFE QUEUE of the Filter Manager, FltCbdqInitialize. You supply six small functions (insert, remove, peek, lock, unlock, complete-cancelled), and the Filter Manager handles the race. An operation is either cancelled or handed to you, never both."
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "COMPLETING LATER. Take the operation out of the queue with FltCbdqRemoveNextIo and call FltCompletePendedPreOperation with the answer:"
        )

        Spacer(modifier = Modifier.height(8.dp))
        CodeBlock(
            "FLT_PREOP_SUCCESS_NO_CALLBACK\n" +
            "  resume it, down to the file system\n" +
            "FLT_PREOP_SUCCESS_WITH_CALLBACK\n" +
            "  the same, and call my post-operation\n" +
            "FLT_PREOP_COMPLETE\n" +
            "  finish it here with Data->IoStatus,\n" +
            "  for example STATUS_ACCESS_DENIED"
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "Here is a complete second minifilter. It delays every read of a file with the extension .slow by one second, and a cancelled read is completed immediately:"
        )

        Spacer(modifier = Modifier.height(8.dp))
        SourceBlock(
            "// PendFlt.c - delays every read of *.slow files\n" +
            "#include <fltKernel.h>\n" +
            "\n" +
            "typedef struct _INST_CTX {\n" +
            "    FLT_CALLBACK_DATA_QUEUE Cbdq;\n" +
            "    LIST_ENTRY Head;     // the pended reads\n" +
            "    KSPIN_LOCK Lock;     // protects Head\n" +
            "    KEVENT     Wake;     // work was queued\n" +
            "    KEVENT     Stop;     // instance goes away\n" +
            "    PVOID      Thread;\n" +
            "} INST_CTX, *PINST_CTX;\n" +
            "\n" +
            "static PFLT_FILTER g_Filter;\n" +
            "DRIVER_INITIALIZE DriverEntry;\n" +
            "\n" +
            "// ---- The cancel-safe queue callbacks ----\n" +
            "// Filter Manager calls Acquire/Release around\n" +
            "// Insert, Remove and Peek: no locking in those.\n" +
            "\n" +
            "static VOID FLTAPI QAcquire(\n" +
            "    PFLT_CALLBACK_DATA_QUEUE Q, PKIRQL Irql)\n" +
            "{\n" +
            "    PINST_CTX c =\n" +
            "        CONTAINING_RECORD(Q, INST_CTX, Cbdq);\n" +
            "    KeAcquireSpinLock(&c->Lock, Irql);\n" +
            "}\n" +
            "\n" +
            "static VOID FLTAPI QRelease(\n" +
            "    PFLT_CALLBACK_DATA_QUEUE Q, KIRQL Irql)\n" +
            "{\n" +
            "    PINST_CTX c =\n" +
            "        CONTAINING_RECORD(Q, INST_CTX, Cbdq);\n" +
            "    KeReleaseSpinLock(&c->Lock, Irql);\n" +
            "}\n" +
            "\n" +
            "static NTSTATUS FLTAPI QInsert(\n" +
            "    PFLT_CALLBACK_DATA_QUEUE Q,\n" +
            "    PFLT_CALLBACK_DATA Data, PVOID Context)\n" +
            "{\n" +
            "    PINST_CTX c =\n" +
            "        CONTAINING_RECORD(Q, INST_CTX, Cbdq);\n" +
            "    UNREFERENCED_PARAMETER(Context);\n" +
            "    InsertTailList(&c->Head, &Data->QueueLinks);\n" +
            "    return STATUS_SUCCESS;\n" +
            "}\n" +
            "\n" +
            "static VOID FLTAPI QRemove(\n" +
            "    PFLT_CALLBACK_DATA_QUEUE Q,\n" +
            "    PFLT_CALLBACK_DATA Data)\n" +
            "{\n" +
            "    UNREFERENCED_PARAMETER(Q);\n" +
            "    RemoveEntryList(&Data->QueueLinks);\n" +
            "}\n" +
            "\n" +
            "static PFLT_CALLBACK_DATA FLTAPI QPeek(\n" +
            "    PFLT_CALLBACK_DATA_QUEUE Q,\n" +
            "    PFLT_CALLBACK_DATA Data, PVOID Context)\n" +
            "{\n" +
            "    PINST_CTX c =\n" +
            "        CONTAINING_RECORD(Q, INST_CTX, Cbdq);\n" +
            "    PLIST_ENTRY next = Data\n" +
            "        ? Data->QueueLinks.Flink : c->Head.Flink;\n" +
            "    UNREFERENCED_PARAMETER(Context);\n" +
            "    if (next == &c->Head)\n" +
            "        return NULL;\n" +
            "    return CONTAINING_RECORD(next,\n" +
            "        FLT_CALLBACK_DATA, QueueLinks);\n" +
            "}\n" +
            "\n" +
            "// The caller cancelled the I/O (CancelIoEx,\n" +
            "// thread exit...). It was already removed from\n" +
            "// the queue: we must complete it.\n" +
            "static VOID FLTAPI QCanceled(\n" +
            "    PFLT_CALLBACK_DATA_QUEUE Q,\n" +
            "    PFLT_CALLBACK_DATA Data)\n" +
            "{\n" +
            "    UNREFERENCED_PARAMETER(Q);\n" +
            "    Data->IoStatus.Status = STATUS_CANCELLED;\n" +
            "    Data->IoStatus.Information = 0;\n" +
            "    FltCompletePendedPreOperation(Data,\n" +
            "        FLT_PREOP_COMPLETE, NULL);\n" +
            "}\n" +
            "\n" +
            "// ---- The thread that resumes the reads ----\n" +
            "static VOID Worker(PVOID Context)\n" +
            "{\n" +
            "    PINST_CTX c = (PINST_CTX)Context;\n" +
            "    PVOID events[2] = { &c->Stop, &c->Wake };\n" +
            "    LARGE_INTEGER second;\n" +
            "    second.QuadPart = -10 * 1000 * 1000; // 1 s\n" +
            "\n" +
            "    while (KeWaitForMultipleObjects(2, events,\n" +
            "               WaitAny, Executive, KernelMode,\n" +
            "               FALSE, NULL, NULL)\n" +
            "           != STATUS_WAIT_0) {\n" +
            "        PFLT_CALLBACK_DATA data;\n" +
            "        for (;;) {\n" +
            "            // The \"long decision\". While we wait\n" +
            "            // the I/O is in the queue, so it can\n" +
            "            // still be cancelled.\n" +
            "            if (KeWaitForSingleObject(&c->Stop,\n" +
            "                    Executive, KernelMode, FALSE,\n" +
            "                    &second) == STATUS_SUCCESS)\n" +
            "                break;\n" +
            "            data = FltCbdqRemoveNextIo(\n" +
            "                &c->Cbdq, NULL);\n" +
            "            if (data == NULL)\n" +
            "                break;\n" +
            "\n" +
            "            // Ours alone now: let it continue\n" +
            "            // down to the file system\n" +
            "            FltCompletePendedPreOperation(data,\n" +
            "                FLT_PREOP_SUCCESS_NO_CALLBACK,\n" +
            "                NULL);\n" +
            "        }\n" +
            "    }\n" +
            "    PsTerminateSystemThread(STATUS_SUCCESS);\n" +
            "}\n" +
            "\n" +
            "static BOOLEAN IsSlowFile(PFLT_CALLBACK_DATA Data)\n" +
            "{\n" +
            "    static const UNICODE_STRING ext =\n" +
            "        RTL_CONSTANT_STRING(L\"slow\");\n" +
            "    PFLT_FILE_NAME_INFORMATION info;\n" +
            "    BOOLEAN match = FALSE;\n" +
            "\n" +
            "    if (!NT_SUCCESS(FltGetFileNameInformation(Data,\n" +
            "            FLT_FILE_NAME_OPENED |\n" +
            "            FLT_FILE_NAME_QUERY_DEFAULT, &info)))\n" +
            "        return FALSE;\n" +
            "    if (NT_SUCCESS(FltParseFileNameInformation(info)))\n" +
            "        match = RtlEqualUnicodeString(\n" +
            "            &info->Extension, &ext, TRUE);\n" +
            "    FltReleaseFileNameInformation(info);\n" +
            "    return match;\n" +
            "}\n" +
            "\n" +
            "static FLT_PREOP_CALLBACK_STATUS FLTAPI PreRead(\n" +
            "    PFLT_CALLBACK_DATA Data,\n" +
            "    PCFLT_RELATED_OBJECTS FltObjects,\n" +
            "    PVOID* CompletionContext)\n" +
            "{\n" +
            "    FLT_PREOP_CALLBACK_STATUS result =\n" +
            "        FLT_PREOP_SUCCESS_NO_CALLBACK;\n" +
            "    PINST_CTX c = NULL;\n" +
            "    *CompletionContext = NULL;\n" +
            "\n" +
            "    // Never delay paging I/O or nested I/O:\n" +
            "    // that is a recipe for a deadlock\n" +
            "    if ((Data->Iopb->IrpFlags & IRP_PAGING_IO) ||\n" +
            "        IoGetTopLevelIrp() != NULL)\n" +
            "        return result;\n" +
            "    if (!IsSlowFile(Data))\n" +
            "        return result;\n" +
            "\n" +
            "    // Only IRP based I/O can be pended. Refuse\n" +
            "    // fast I/O: it comes back to us as an IRP.\n" +
            "    if (FLT_IS_FASTIO_OPERATION(Data))\n" +
            "        return FLT_PREOP_DISALLOW_FASTIO;\n" +
            "    if (!FLT_IS_IRP_OPERATION(Data))\n" +
            "        return result;\n" +
            "\n" +
            "    // The read continues on another thread, so\n" +
            "    // the user's buffer must be locked here\n" +
            "    if (!NT_SUCCESS(FltLockUserBuffer(Data)))\n" +
            "        return result;\n" +
            "\n" +
            "    if (!NT_SUCCESS(FltGetInstanceContext(\n" +
            "            FltObjects->Instance, &c)))\n" +
            "        return result;\n" +
            "\n" +
            "    if (NT_SUCCESS(FltCbdqInsertIo(&c->Cbdq, Data,\n" +
            "                                   NULL, NULL))) {\n" +
            "        // Do not touch Data from here on!\n" +
            "        KeSetEvent(&c->Wake, IO_NO_INCREMENT,\n" +
            "                   FALSE);\n" +
            "        result = FLT_PREOP_PENDING;\n" +
            "    }\n" +
            "    // Insert fails once the queue is disabled:\n" +
            "    // then the read simply passes through\n" +
            "    FltReleaseContext(c);\n" +
            "    return result;\n" +
            "}\n" +
            "\n" +
            "// ---- One queue + thread per volume ----\n" +
            "static NTSTATUS FLTAPI InstanceSetup(\n" +
            "    PCFLT_RELATED_OBJECTS FltObjects,\n" +
            "    FLT_INSTANCE_SETUP_FLAGS Flags,\n" +
            "    DEVICE_TYPE DeviceType,\n" +
            "    FLT_FILESYSTEM_TYPE FsType)\n" +
            "{\n" +
            "    PINST_CTX c;\n" +
            "    HANDLE thread;\n" +
            "    NTSTATUS status;\n" +
            "    UNREFERENCED_PARAMETER(Flags);\n" +
            "    UNREFERENCED_PARAMETER(DeviceType);\n" +
            "    UNREFERENCED_PARAMETER(FsType);\n" +
            "\n" +
            "    status = FltAllocateContext(g_Filter,\n" +
            "        FLT_INSTANCE_CONTEXT, sizeof(*c),\n" +
            "        NonPagedPoolNx, &c);\n" +
            "    if (!NT_SUCCESS(status))\n" +
            "        return STATUS_FLT_DO_NOT_ATTACH;\n" +
            "\n" +
            "    RtlZeroMemory(c, sizeof(*c));\n" +
            "    InitializeListHead(&c->Head);\n" +
            "    KeInitializeSpinLock(&c->Lock);\n" +
            "    KeInitializeEvent(&c->Wake,\n" +
            "        SynchronizationEvent, FALSE);\n" +
            "    KeInitializeEvent(&c->Stop,\n" +
            "        NotificationEvent, FALSE);\n" +
            "\n" +
            "    status = FltCbdqInitialize(\n" +
            "        FltObjects->Instance, &c->Cbdq,\n" +
            "        QInsert, QRemove, QPeek,\n" +
            "        QAcquire, QRelease, QCanceled);\n" +
            "    if (!NT_SUCCESS(status))\n" +
            "        goto Exit;\n" +
            "\n" +
            "    status = PsCreateSystemThread(&thread,\n" +
            "        THREAD_ALL_ACCESS, NULL, NULL, NULL,\n" +
            "        Worker, c);\n" +
            "    if (!NT_SUCCESS(status))\n" +
            "        goto Exit;\n" +
            "    ObReferenceObjectByHandle(thread, SYNCHRONIZE,\n" +
            "        *PsThreadType, KernelMode,\n" +
            "        &c->Thread, NULL);\n" +
            "    ZwClose(thread);\n" +
            "\n" +
            "    status = FltSetInstanceContext(\n" +
            "        FltObjects->Instance,\n" +
            "        FLT_SET_CONTEXT_KEEP_IF_EXISTS, c, NULL);\n" +
            "    if (!NT_SUCCESS(status)) {\n" +
            "        KeSetEvent(&c->Stop, IO_NO_INCREMENT,\n" +
            "                   FALSE);\n" +
            "        KeWaitForSingleObject(c->Thread, Executive,\n" +
            "            KernelMode, FALSE, NULL);\n" +
            "        ObDereferenceObject(c->Thread);\n" +
            "    }\n" +
            "Exit:\n" +
            "    FltReleaseContext(c);\n" +
            "    return NT_SUCCESS(status)\n" +
            "        ? STATUS_SUCCESS : STATUS_FLT_DO_NOT_ATTACH;\n" +
            "}\n" +
            "\n" +
            "// Detach/unload: nothing may stay pended\n" +
            "static VOID FLTAPI TeardownStart(\n" +
            "    PCFLT_RELATED_OBJECTS FltObjects,\n" +
            "    FLT_INSTANCE_TEARDOWN_FLAGS Reason)\n" +
            "{\n" +
            "    PINST_CTX c;\n" +
            "    PFLT_CALLBACK_DATA data;\n" +
            "    UNREFERENCED_PARAMETER(Reason);\n" +
            "\n" +
            "    if (!NT_SUCCESS(FltGetInstanceContext(\n" +
            "            FltObjects->Instance, &c)))\n" +
            "        return;\n" +
            "\n" +
            "    FltCbdqDisable(&c->Cbdq);     // 1. no more\n" +
            "    KeSetEvent(&c->Stop,          // 2. stop thread\n" +
            "        IO_NO_INCREMENT, FALSE);\n" +
            "    KeWaitForSingleObject(c->Thread, Executive,\n" +
            "        KernelMode, FALSE, NULL);\n" +
            "    ObDereferenceObject(c->Thread);\n" +
            "\n" +
            "    // 3. release whatever is still waiting\n" +
            "    while ((data = FltCbdqRemoveNextIo(\n" +
            "                &c->Cbdq, NULL)) != NULL)\n" +
            "        FltCompletePendedPreOperation(data,\n" +
            "            FLT_PREOP_SUCCESS_NO_CALLBACK, NULL);\n" +
            "    FltReleaseContext(c);\n" +
            "}\n" +
            "\n" +
            "static NTSTATUS FLTAPI FilterUnload(\n" +
            "    FLT_FILTER_UNLOAD_FLAGS Flags)\n" +
            "{\n" +
            "    UNREFERENCED_PARAMETER(Flags);\n" +
            "    FltUnregisterFilter(g_Filter);\n" +
            "    return STATUS_SUCCESS;\n" +
            "}\n" +
            "\n" +
            "static const FLT_CONTEXT_REGISTRATION g_Ctx[] = {\n" +
            "    { FLT_INSTANCE_CONTEXT, 0, NULL,\n" +
            "      sizeof(INST_CTX), 'dneP' },\n" +
            "    { FLT_CONTEXT_END }\n" +
            "};\n" +
            "\n" +
            "static const FLT_OPERATION_REGISTRATION g_Ops[] = {\n" +
            "    { IRP_MJ_READ, 0, PreRead, NULL },\n" +
            "    { IRP_MJ_OPERATION_END }\n" +
            "};\n" +
            "\n" +
            "static const FLT_REGISTRATION g_Registration = {\n" +
            "    .Size = sizeof(FLT_REGISTRATION),\n" +
            "    .Version = FLT_REGISTRATION_VERSION,\n" +
            "    .ContextRegistration = g_Ctx,\n" +
            "    .OperationRegistration = g_Ops,\n" +
            "    .FilterUnloadCallback = FilterUnload,\n" +
            "    .InstanceSetupCallback = InstanceSetup,\n" +
            "    .InstanceTeardownStartCallback = TeardownStart,\n" +
            "};\n" +
            "\n" +
            "NTSTATUS DriverEntry(PDRIVER_OBJECT DriverObject,\n" +
            "                     PUNICODE_STRING RegistryPath)\n" +
            "{\n" +
            "    NTSTATUS status;\n" +
            "    UNREFERENCED_PARAMETER(RegistryPath);\n" +
            "    status = FltRegisterFilter(DriverObject,\n" +
            "        &g_Registration, &g_Filter);\n" +
            "    if (!NT_SUCCESS(status))\n" +
            "        return status;\n" +
            "    status = FltStartFiltering(g_Filter);\n" +
            "    if (!NT_SUCCESS(status))\n" +
            "        FltUnregisterFilter(g_Filter);\n" +
            "    return status;\n" +
            "}"
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "The thread waits BEFORE it removes the operation from the queue. While the operation is in the queue it can be cancelled. Once removed it belongs only to us."
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "A SHORTER WAY: FltQueueDeferredIoWorkItem runs a function of yours in a system thread, which then calls FltCompletePendedPreOperation. It is good for occasional short work. It fails for paging I/O, nested I/O and an instance that is being detached, it gives you no cancellation while the work waits, and heavy use can flood the system work queues."
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "A post-operation can also wait: return FLT_POSTOP_MORE_PROCESSING_REQUIRED, and later call FltCompletePendedPostOperation."
        )

        Spacer(modifier = Modifier.height(16.dp))
        SectionHeader(
            "ALTITUDES"
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "Many minifilters can be attached to one volume. The ALTITUDE sets their order. The higher number is closer to the program: it sees the pre-operation first and the post-operation last. The order matters: an anti-virus must be above an encryption filter, so that it sees the decrypted data."
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "Microsoft divides the altitudes into ranges by product category (load order group). A product gets an altitude from the range that matches what it does:"
        )

        Spacer(modifier = Modifier.height(8.dp))
        CodeBlock(
            "420000-429999  Filter\n" +
            "400000-409999  FSFilter Top\n" +
            "360000-389999  FSFilter Activity Monitor\n" +
            "340000-349999  FSFilter Undelete\n" +
            "320000-329999  FSFilter Anti-Virus\n" +
            "300000-309999  FSFilter Replication\n" +
            "280000-289999  FSFilter Continuous Backup\n" +
            "260000-269999  FSFilter Content Screener\n" +
            "240000-249999  FSFilter Quota Management\n" +
            "220000-229999  FSFilter System Recovery\n" +
            "200000-209999  FSFilter Cluster File System\n" +
            "180000-189999  FSFilter HSM\n" +
            "170000-175000  FSFilter Imaging\n" +
            "160000-169999  FSFilter Compression\n" +
            "140000-149999  FSFilter Encryption\n" +
            "130000-139999  FSFilter Virtualization\n" +
            "120000-129999  FSFilter Physical Quota Mgmt\n" +
            "100000-109999  FSFilter Open File\n" +
            " 80000- 89999  FSFilter Security Enhancer\n" +
            " 60000- 69999  FSFilter Copy Protection\n" +
            " 40000- 49999  FSFilter Bottom\n" +
            " 20000- 29999  FSFilter System"
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "Below 20000 is FSFilter Infrastructure. This range and FSFilter System are reserved by Microsoft."
        )

        Spacer(modifier = Modifier.height(16.dp))
        SectionHeader(
            "HOW A COMPANY GETS AN ALTITUDE"
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "Send a plain text e-mail to fsfcomm@microsoft.com with the subject \"Filter altitude request\". It must include:\n" +
            "\n" +
            "• Company name, and a long-term company e-mail address (not of one person)\n" +
            "• Product name, its web address and a one-paragraph description\n" +
            "• The filter file name\n" +
            "• The filter type (file system, registry or both) and start type\n" +
            "• The load order group and the altitude that you want"
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "Microsoft may assign a different number. Allow 30 business days. Altitudes are given only for products that will ship to the public, normally one whole number for each product type. The assigned altitudes are published in a list on Microsoft Learn."
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "A company that already has an altitude, for example 325000, can create more by itself with a fraction: 325000.3, 325000.7. The altitude is a string that is read as a decimal number of any length."
        )

        Spacer(modifier = Modifier.height(8.dp))
        WarningText(
            "The altitude in this example was not assigned by Microsoft. It is for learning in a VM only. Two filters cannot have the same altitude on the same volume."
        )

        Spacer(modifier = Modifier.height(16.dp))
        SectionHeader(
            "THE INF FILE: SampleFlt.inf"
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "The INF copies the driver, creates the service, and writes the instance name and altitude:"
        )

        Spacer(modifier = Modifier.height(8.dp))
        SourceBlock(
            "; SampleFlt.inf\n" +
            "[Version]\n" +
            "Signature   = \"\$WINDOWS NT\$\"\n" +
            "Class       = \"ActivityMonitor\"\n" +
            "ClassGuid   = {b86dff51-a31e-4bac-b3cf-e8cfe75c9fc2}\n" +
            "Provider    = %Provider%\n" +
            "DriverVer   = 12/25/2026,1.0.0.0\n" +
            "CatalogFile = SampleFlt.cat\n" +
            "PnpLockdown = 1\n" +
            "\n" +
            "[DestinationDirs]\n" +
            "SampleFlt.Files = 13     ; Driver Store\n" +
            "\n" +
            "[SourceDisksNames]\n" +
            "1 = %DiskName%\n" +
            "\n" +
            "[SourceDisksFiles]\n" +
            "SampleFlt.sys = 1\n" +
            "\n" +
            "[DefaultInstall.NTamd64]\n" +
            "CopyFiles = SampleFlt.Files\n" +
            "\n" +
            "[SampleFlt.Files]\n" +
            "SampleFlt.sys\n" +
            "\n" +
            "[DefaultInstall.NTamd64.Services]\n" +
            "AddService = %ServiceName%,,SampleFlt.Service\n" +
            "\n" +
            "[SampleFlt.Service]\n" +
            "DisplayName    = %ServiceName%\n" +
            "Description    = %ServiceDesc%\n" +
            "ServiceBinary  = %13%\\SampleFlt.sys\n" +
            "ServiceType    = 2       ; FILE_SYSTEM_DRIVER\n" +
            "StartType      = 3       ; DEMAND_START\n" +
            "ErrorControl   = 1       ; ERROR_NORMAL\n" +
            "LoadOrderGroup = \"FSFilter Activity Monitor\"\n" +
            "Dependencies   = FltMgr\n" +
            "AddReg         = SampleFlt.AddReg\n" +
            "\n" +
            "[SampleFlt.AddReg]\n" +
            "HKR,\"Parameters\\Instances\",\"DefaultInstance\",0x0,%InstName%\n" +
            "HKR,\"Parameters\\Instances\\\"%InstName%,\"Altitude\",0x0,%Altitude%\n" +
            "HKR,\"Parameters\\Instances\\\"%InstName%,\"Flags\",0x10001,0\n" +
            "\n" +
            "[Strings]\n" +
            "Provider    = \"Sample\"\n" +
            "DiskName    = \"SampleFlt Disk\"\n" +
            "ServiceName = \"SampleFlt\"\n" +
            "ServiceDesc = \"Sample minifilter\"\n" +
            "InstName    = \"SampleFlt Instance\"\n" +
            "Altitude    = \"370090.123\"  ; learning only"
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "• ServiceType 2 = file system driver. Dependencies = FltMgr is required.\n" +
            "\n" +
            "• %13% is the Driver Store: Windows runs the file from there, so nothing is copied to System32\\drivers.\n" +
            "\n" +
            "• Flags 0 = attach to all volumes automatically. 1 = do not attach automatically, only by \"fltmc attach\".\n" +
            "\n" +
            "• PARAMETERS\\INSTANCES: from Windows 11 24H2 the instance values belong under the Parameters subkey, as here. Older versions look for them in Instances, directly under the service key. So an older Windows needs HKR,\"Instances\",... lines instead. This INF is for 24H2 and later.\n" +
            "\n" +
            "• [DefaultUninstall] is no longer allowed (since Windows 10 1903)."
        )

        Spacer(modifier = Modifier.height(16.dp))
        SectionHeader(
            "COMPILE"
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "VISUAL STUDIO. Create a project of type \"Filter Driver: Filesystem Mini-filter\" and replace its source and INF with the ones here. The template already links to fltMgr.lib."
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "COMMAND LINE, with mkdrv.cmd from the WDM driver example:"
        )

        Spacer(modifier = Modifier.height(8.dp))
        CodeBlock(
            "mkdrv SampleFlt fltMgr.lib"
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "An INF package needs a signed catalog. Put SampleFlt.sys and SampleFlt.inf in a folder named pkg. Inf2Cat, in the bin\\...\\x86 folder of the WDK, creates the catalog. Then sign it (one line for each command):"
        )

        Spacer(modifier = Modifier.height(8.dp))
        CodeBlock(
            "infverif /w pkg\\SampleFlt.inf\n" +
            "Inf2Cat /driver:C:\\drv\\pkg /os:10_X64\n" +
            "\n" +
            "signtool sign /v /fd SHA256 /s My\n" +
            "  /n \"My Test Driver Cert\" pkg\\SampleFlt.cat"
        )

        Spacer(modifier = Modifier.height(16.dp))
        SectionHeader(
            "INSTALL AND RUN"
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "The VM must be in test mode, with your certificate in the Root and TrustedPublisher stores (\"A Note About Drivers\"). The documented way to install such an INF is the DiInstallDriver function. This small tool calls it:"
        )

        Spacer(modifier = Modifier.height(8.dp))
        SourceBlock(
            "// infctl.cpp - install/uninstall a driver by INF\n" +
            "#include <windows.h>\n" +
            "#include <newdev.h>\n" +
            "#include <stdio.h>\n" +
            "#pragma comment(lib, \"newdev.lib\")\n" +
            "\n" +
            "int wmain(int argc, wchar_t** argv)\n" +
            "{\n" +
            "    wchar_t inf[MAX_PATH];\n" +
            "    if (argc != 3 || !GetFullPathNameW(argv[2],\n" +
            "            MAX_PATH, inf, nullptr)) {\n" +
            "        wprintf(L\"infctl install|remove <inf>\\n\");\n" +
            "        return 1;\n" +
            "    }\n" +
            "    BOOL reboot = FALSE, ok = FALSE;\n" +
            "    if (!_wcsicmp(argv[1], L\"install\"))\n" +
            "        ok = DiInstallDriverW(nullptr, inf, 0,\n" +
            "                              &reboot);\n" +
            "    else if (!_wcsicmp(argv[1], L\"remove\"))\n" +
            "        ok = DiUninstallDriverW(nullptr, inf, 0,\n" +
            "                                &reboot);\n" +
            "    else\n" +
            "        SetLastError(ERROR_INVALID_PARAMETER);\n" +
            "\n" +
            "    if (!ok) {\n" +
            "        wprintf(L\"Failed: 0x%08lX\\n\",\n" +
            "                GetLastError());\n" +
            "        return 1;\n" +
            "    }\n" +
            "    wprintf(L\"OK%s\\n\",\n" +
            "            reboot ? L\" - reboot needed\" : L\"\");\n" +
            "    return 0;\n" +
            "}"
        )

        Spacer(modifier = Modifier.height(8.dp))
        CodeBlock(
            "cl /W4 /EHsc infctl.cpp\n" +
            "\n" +
            "infctl install C:\\drv\\pkg\\SampleFlt.inf"
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "Now, elevated, control it with fltmc, the command line tool of the Filter Manager:"
        )

        Spacer(modifier = Modifier.height(8.dp))
        CodeBlock(
            "fltmc load SampleFlt\n" +
            "fltmc filters          list all filters\n" +
            "fltmc instances -f SampleFlt\n" +
            "fltmc detach SampleFlt C:\n" +
            "fltmc attach SampleFlt C:\n" +
            "fltmc unload SampleFlt\n" +
            "\n" +
            "infctl remove C:\\drv\\pkg\\SampleFlt.inf"
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "What DebugView should show, among MANY lines (Windows opens files all the time):"
        )

        Spacer(modifier = Modifier.height(8.dp))
        OutputBlock(
            "SampleFlt: filtering\n" +
            "SampleFlt: pre-create  PID 6212 \\Device\\HarddiskVolume3\\test\\a.txt\n" +
            "SampleFlt: post-create FO FFFFB10A5C3E7D20 status 0x00000000\n" +
            "SampleFlt: pre-cleanup PID 6212 \\Device\\HarddiskVolume3\\test\\a.txt\n" +
            "SampleFlt: post-cleanup FO FFFFB10A5C3E7D20 status 0x00000000"
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "To see the DbgPrint lines run DebugView as administrator, with Capture > Capture Kernel and Capture > Enable Verbose Kernel Output. See \"A Note About Drivers\" for the details, for signing and for test mode."
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "To run PendFlt, compile it in the same way and make a copy of the INF: replace SampleFlt with PendFlt everywhere, and change the altitude so that the two are different."
        )

        Spacer(modifier = Modifier.height(32.dp))

        HackerButton("BACK") { navController.popBackStack() }
    }
}
