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
fun KernelExWfpScreen(navController: NavController) {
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
            text = "A SIMPLE WFP FILTER",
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
            "The Windows Filtering Platform (WFP) lets a driver see and block network activity. This driver watches three points in the ALE layers (Application Layer Enforcement), where Windows decides whether a program may use the network. For simplicity it handles IPv4 only:"
        )

        Spacer(modifier = Modifier.height(8.dp))
        CodeBlock(
            "CONNECT  FWPM_LAYER_ALE_AUTH_CONNECT_V4\n" +
            "  before an outgoing connection, or the\n" +
            "  first UDP packet to an address\n" +
            "\n" +
            "LISTEN   FWPM_LAYER_ALE_AUTH_LISTEN_V4\n" +
            "  before a TCP socket starts to listen\n" +
            "\n" +
            "ACCEPT   FWPM_LAYER_ALE_AUTH_RECV_ACCEPT_V4\n" +
            "  before an incoming connection is accepted,\n" +
            "  or the first UDP packet from an address"
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "For each one it prints the process ID, the protocol, the local and remote address and port, and the path of the program. It never blocks anything."
        )

        Spacer(modifier = Modifier.height(16.dp))
        SectionHeader(
            "THE CODE: SampleWfp.c"
        )

        Spacer(modifier = Modifier.height(8.dp))
        SourceBlock(
            "// SampleWfp.c - watches IPv4 connect/listen/accept\n" +
            "#define NDIS630 1\n" +
            "#include <ntddk.h>\n" +
            "#pragma warning(push)\n" +
            "#pragma warning(disable: 4201) // nameless union\n" +
            "#include <fwpsk.h>\n" +
            "#pragma warning(pop)\n" +
            "#include <fwpmk.h>\n" +
            "#include <initguid.h>\n" +
            "\n" +
            "DEFINE_GUID(SAMPLE_SUBLAYER,\n" +
            "    0x2b7f1c10, 0x5a3e, 0x4c67, 0x8d, 0x21,\n" +
            "    0x11, 0x6e, 0x94, 0xd0, 0x3a, 0x01);\n" +
            "DEFINE_GUID(SAMPLE_CONNECT,\n" +
            "    0x2b7f1c11, 0x5a3e, 0x4c67, 0x8d, 0x21,\n" +
            "    0x11, 0x6e, 0x94, 0xd0, 0x3a, 0x01);\n" +
            "DEFINE_GUID(SAMPLE_LISTEN,\n" +
            "    0x2b7f1c12, 0x5a3e, 0x4c67, 0x8d, 0x21,\n" +
            "    0x11, 0x6e, 0x94, 0xd0, 0x3a, 0x01);\n" +
            "DEFINE_GUID(SAMPLE_ACCEPT,\n" +
            "    0x2b7f1c13, 0x5a3e, 0x4c67, 0x8d, 0x21,\n" +
            "    0x11, 0x6e, 0x94, 0xd0, 0x3a, 0x01);\n" +
            "\n" +
            "typedef struct _HOOK {\n" +
            "    const GUID* Callout;\n" +
            "    const GUID* Layer;\n" +
            "    PWSTR       Name;\n" +
            "    UINT32      Id;      // run-time callout id\n" +
            "} HOOK;\n" +
            "\n" +
            "static HOOK g_Hooks[] = {\n" +
            "    { &SAMPLE_CONNECT,\n" +
            "      &FWPM_LAYER_ALE_AUTH_CONNECT_V4,\n" +
            "      L\"Sample connect\", 0 },\n" +
            "    { &SAMPLE_LISTEN,\n" +
            "      &FWPM_LAYER_ALE_AUTH_LISTEN_V4,\n" +
            "      L\"Sample listen\", 0 },\n" +
            "    { &SAMPLE_ACCEPT,\n" +
            "      &FWPM_LAYER_ALE_AUTH_RECV_ACCEPT_V4,\n" +
            "      L\"Sample accept\", 0 },\n" +
            "};\n" +
            "\n" +
            "static PDEVICE_OBJECT g_Device;\n" +
            "static HANDLE         g_Engine;\n" +
            "\n" +
            "DRIVER_INITIALIZE DriverEntry;\n" +
            "DRIVER_UNLOAD     SampleUnload;\n" +
            "\n" +
            "// A field can be FWP_EMPTY (for example in a\n" +
            "// reauthorization), so always check the type\n" +
            "static UINT32 GetNum(const FWP_VALUE0* v)\n" +
            "{\n" +
            "    switch (v->type) {\n" +
            "    case FWP_UINT8:  return v->uint8;\n" +
            "    case FWP_UINT16: return v->uint16;\n" +
            "    case FWP_UINT32: return v->uint32;\n" +
            "    default:         return 0;\n" +
            "    }\n" +
            "}\n" +
            "\n" +
            "// The address is in host byte order\n" +
            "#define IP(a) ((a) >> 24) & 0xFF, \\\n" +
            "              ((a) >> 16) & 0xFF, \\\n" +
            "              ((a) >> 8) & 0xFF, (a) & 0xFF\n" +
            "\n" +
            "static VOID NTAPI SampleClassify(\n" +
            "    const FWPS_INCOMING_VALUES0* In,\n" +
            "    const FWPS_INCOMING_METADATA_VALUES0* Meta,\n" +
            "    VOID* LayerData,\n" +
            "    const VOID* ClassifyContext,\n" +
            "    const FWPS_FILTER1* Filter,\n" +
            "    UINT64 FlowContext,\n" +
            "    FWPS_CLASSIFY_OUT0* Out)\n" +
            "{\n" +
            "    const FWPS_INCOMING_VALUE0* v =\n" +
            "        In->incomingValue;\n" +
            "    const FWP_VALUE0* app = NULL;\n" +
            "    UINT32 lip = 0, rip = 0, lport = 0, rport = 0;\n" +
            "    UINT32 proto = 0, flags = 0;\n" +
            "    UINT64 pid = 0;\n" +
            "    PCSTR what = \"?\";\n" +
            "\n" +
            "    UNREFERENCED_PARAMETER(LayerData);\n" +
            "    UNREFERENCED_PARAMETER(ClassifyContext);\n" +
            "    UNREFERENCED_PARAMETER(Filter);\n" +
            "    UNREFERENCED_PARAMETER(FlowContext);\n" +
            "\n" +
            "    // We only look: let other filters decide\n" +
            "    if (Out->rights & FWPS_RIGHT_ACTION_WRITE)\n" +
            "        Out->actionType = FWP_ACTION_CONTINUE;\n" +
            "\n" +
            "// FLD(CONNECT, FLAGS) reads\n" +
            "// FWPS_FIELD_ALE_AUTH_CONNECT_V4_FLAGS\n" +
            "#define FLD(l, f) \\\n" +
            "    GetNum(&v[FWPS_FIELD_ALE_AUTH_##l##_V4_##f].value)\n" +
            "\n" +
            "    switch (In->layerId) {\n" +
            "    case FWPS_LAYER_ALE_AUTH_CONNECT_V4:\n" +
            "        what  = \"CONNECT\";\n" +
            "        lip   = FLD(CONNECT, IP_LOCAL_ADDRESS);\n" +
            "        lport = FLD(CONNECT, IP_LOCAL_PORT);\n" +
            "        rip   = FLD(CONNECT, IP_REMOTE_ADDRESS);\n" +
            "        rport = FLD(CONNECT, IP_REMOTE_PORT);\n" +
            "        proto = FLD(CONNECT, IP_PROTOCOL);\n" +
            "        flags = FLD(CONNECT, FLAGS);\n" +
            "        app = &v[\n" +
            "      FWPS_FIELD_ALE_AUTH_CONNECT_V4_ALE_APP_ID\n" +
            "            ].value;\n" +
            "        break;\n" +
            "    case FWPS_LAYER_ALE_AUTH_LISTEN_V4:\n" +
            "        what  = \"LISTEN\";\n" +
            "        lip   = FLD(LISTEN, IP_LOCAL_ADDRESS);\n" +
            "        lport = FLD(LISTEN, IP_LOCAL_PORT);\n" +
            "        flags = FLD(LISTEN, FLAGS);\n" +
            "        proto = 6;      // listen exists for TCP\n" +
            "        app = &v[\n" +
            "      FWPS_FIELD_ALE_AUTH_LISTEN_V4_ALE_APP_ID\n" +
            "            ].value;\n" +
            "        break;\n" +
            "    case FWPS_LAYER_ALE_AUTH_RECV_ACCEPT_V4:\n" +
            "        what  = \"ACCEPT\";\n" +
            "        lip   = FLD(RECV_ACCEPT, IP_LOCAL_ADDRESS);\n" +
            "        lport = FLD(RECV_ACCEPT, IP_LOCAL_PORT);\n" +
            "        rip   = FLD(RECV_ACCEPT, IP_REMOTE_ADDRESS);\n" +
            "        rport = FLD(RECV_ACCEPT, IP_REMOTE_PORT);\n" +
            "        proto = FLD(RECV_ACCEPT, IP_PROTOCOL);\n" +
            "        flags = FLD(RECV_ACCEPT, FLAGS);\n" +
            "        app = &v[\n" +
            "   FWPS_FIELD_ALE_AUTH_RECV_ACCEPT_V4_ALE_APP_ID\n" +
            "            ].value;\n" +
            "        break;\n" +
            "    }\n" +
            "\n" +
            "    if (FWPS_IS_METADATA_FIELD_PRESENT(Meta,\n" +
            "            FWPS_METADATA_FIELD_PROCESS_ID))\n" +
            "        pid = Meta->processId;\n" +
            "\n" +
            "    DbgPrint(\"SampleWfp: %s%s PID %I64u proto %u \"\n" +
            "        \"%u.%u.%u.%u:%u - %u.%u.%u.%u:%u\\n\",\n" +
            "        what,\n" +
            "        (flags & FWP_CONDITION_FLAG_IS_REAUTHORIZE)\n" +
            "            ? \" (REAUTH)\" : \"\",\n" +
            "        pid, proto, IP(lip), lport,\n" +
            "        IP(rip), rport);\n" +
            "\n" +
            "    // Unicode output is legal only at PASSIVE.\n" +
            "    // ALE_APP_ID = the program's NT path.\n" +
            "    if (app && app->type == FWP_BYTE_BLOB_TYPE &&\n" +
            "        app->byteBlob && app->byteBlob->data &&\n" +
            "        app->byteBlob->size >= sizeof(WCHAR) &&\n" +
            "        app->byteBlob->size <= 0xFFFE &&\n" +
            "        KeGetCurrentIrql() == PASSIVE_LEVEL) {\n" +
            "        UNICODE_STRING s;\n" +
            "        s.Buffer = (PWSTR)app->byteBlob->data;\n" +
            "        // Without the terminating zero\n" +
            "        s.Length = (USHORT)(app->byteBlob->size\n" +
            "                            - sizeof(WCHAR));\n" +
            "        s.MaximumLength = s.Length;\n" +
            "        DbgPrint(\"SampleWfp:   %wZ\\n\", &s);\n" +
            "    }\n" +
            "}\n" +
            "\n" +
            "// Filters that use our callout come and go\n" +
            "static NTSTATUS NTAPI SampleNotify(\n" +
            "    FWPS_CALLOUT_NOTIFY_TYPE Type,\n" +
            "    const GUID* FilterKey,\n" +
            "    FWPS_FILTER1* Filter)\n" +
            "{\n" +
            "    UNREFERENCED_PARAMETER(Type);\n" +
            "    UNREFERENCED_PARAMETER(FilterKey);\n" +
            "    UNREFERENCED_PARAMETER(Filter);\n" +
            "    return STATUS_SUCCESS;\n" +
            "}\n" +
            "\n" +
            "static NTSTATUS AddHook(HOOK* h)\n" +
            "{\n" +
            "    FWPS_CALLOUT1 run = { 0 };\n" +
            "    FWPM_CALLOUT0 callout = { 0 };\n" +
            "    FWPM_FILTER0  filter = { 0 };\n" +
            "    NTSTATUS status;\n" +
            "\n" +
            "    // 1. Our function, in the kernel engine\n" +
            "    run.calloutKey = *h->Callout;\n" +
            "    run.classifyFn = SampleClassify;\n" +
            "    run.notifyFn   = SampleNotify;\n" +
            "    status = FwpsCalloutRegister1(g_Device, &run,\n" +
            "                                  &h->Id);\n" +
            "    if (!NT_SUCCESS(status))\n" +
            "        return status;\n" +
            "\n" +
            "    // 2. Tell the Base Filtering Engine about it\n" +
            "    callout.calloutKey = *h->Callout;\n" +
            "    callout.displayData.name = h->Name;\n" +
            "    callout.applicableLayer = *h->Layer;\n" +
            "    status = FwpmCalloutAdd0(g_Engine, &callout,\n" +
            "                             NULL, NULL);\n" +
            "    if (!NT_SUCCESS(status))\n" +
            "        return status;\n" +
            "\n" +
            "    // 3. The filter that calls the callout.\n" +
            "    //    No conditions = match everything.\n" +
            "    filter.displayData.name = h->Name;\n" +
            "    filter.layerKey = *h->Layer;\n" +
            "    filter.subLayerKey = SAMPLE_SUBLAYER;\n" +
            "    filter.weight.type = FWP_EMPTY; // automatic\n" +
            "    filter.action.type =\n" +
            "        FWP_ACTION_CALLOUT_INSPECTION;\n" +
            "    filter.action.calloutKey = *h->Callout;\n" +
            "    return FwpmFilterAdd0(g_Engine, &filter,\n" +
            "                          NULL, NULL);\n" +
            "}\n" +
            "\n" +
            "static VOID Cleanup(VOID)\n" +
            "{\n" +
            "    ULONG i;\n" +
            "    // Dynamic session: closing it deletes the\n" +
            "    // filters, the callouts and the sublayer\n" +
            "    if (g_Engine) {\n" +
            "        FwpmEngineClose0(g_Engine);\n" +
            "        g_Engine = NULL;\n" +
            "    }\n" +
            "    for (i = 0; i < ARRAYSIZE(g_Hooks); i++) {\n" +
            "        if (g_Hooks[i].Id) {\n" +
            "            FwpsCalloutUnregisterById0(\n" +
            "                g_Hooks[i].Id);\n" +
            "            g_Hooks[i].Id = 0;\n" +
            "        }\n" +
            "    }\n" +
            "    if (g_Device) {\n" +
            "        IoDeleteDevice(g_Device);\n" +
            "        g_Device = NULL;\n" +
            "    }\n" +
            "}\n" +
            "\n" +
            "VOID SampleUnload(PDRIVER_OBJECT DriverObject)\n" +
            "{\n" +
            "    UNREFERENCED_PARAMETER(DriverObject);\n" +
            "    Cleanup();\n" +
            "    DbgPrint(\"SampleWfp: unloaded\\n\");\n" +
            "}\n" +
            "\n" +
            "NTSTATUS DriverEntry(PDRIVER_OBJECT DriverObject,\n" +
            "                     PUNICODE_STRING RegistryPath)\n" +
            "{\n" +
            "    FWPM_SESSION0  session = { 0 };\n" +
            "    FWPM_SUBLAYER0 sub = { 0 };\n" +
            "    BOOLEAN inTransaction = FALSE;\n" +
            "    NTSTATUS status;\n" +
            "    ULONG i;\n" +
            "    UNREFERENCED_PARAMETER(RegistryPath);\n" +
            "\n" +
            "    // WFP wants a device object, it needs no name\n" +
            "    status = IoCreateDevice(DriverObject, 0, NULL,\n" +
            "        FILE_DEVICE_NETWORK,\n" +
            "        FILE_DEVICE_SECURE_OPEN, FALSE, &g_Device);\n" +
            "    if (!NT_SUCCESS(status))\n" +
            "        return status;\n" +
            "\n" +
            "    session.flags = FWPM_SESSION_FLAG_DYNAMIC;\n" +
            "    status = FwpmEngineOpen0(NULL,\n" +
            "        RPC_C_AUTHN_WINNT, NULL, &session,\n" +
            "        &g_Engine);\n" +
            "    if (!NT_SUCCESS(status))\n" +
            "        goto Exit;\n" +
            "\n" +
            "    // All or nothing\n" +
            "    status = FwpmTransactionBegin0(g_Engine, 0);\n" +
            "    if (!NT_SUCCESS(status))\n" +
            "        goto Exit;\n" +
            "    inTransaction = TRUE;\n" +
            "\n" +
            "    sub.subLayerKey = SAMPLE_SUBLAYER;\n" +
            "    sub.displayData.name = L\"Sample sublayer\";\n" +
            "    sub.weight = 0x100;\n" +
            "    status = FwpmSubLayerAdd0(g_Engine, &sub, NULL);\n" +
            "\n" +
            "    for (i = 0; NT_SUCCESS(status) &&\n" +
            "                i < ARRAYSIZE(g_Hooks); i++)\n" +
            "        status = AddHook(&g_Hooks[i]);\n" +
            "    if (!NT_SUCCESS(status))\n" +
            "        goto Exit;\n" +
            "\n" +
            "    status = FwpmTransactionCommit0(g_Engine);\n" +
            "    if (NT_SUCCESS(status))\n" +
            "        inTransaction = FALSE;\n" +
            "\n" +
            "Exit:\n" +
            "    if (!NT_SUCCESS(status)) {\n" +
            "        if (inTransaction)\n" +
            "            FwpmTransactionAbort0(g_Engine);\n" +
            "        Cleanup();\n" +
            "        DbgPrint(\"SampleWfp: failed 0x%08X\\n\",\n" +
            "                 status);\n" +
            "        return status;\n" +
            "    }\n" +
            "    DriverObject->DriverUnload = SampleUnload;\n" +
            "    DbgPrint(\"SampleWfp: watching\\n\");\n" +
            "    return STATUS_SUCCESS;\n" +
            "}"
        )

        Spacer(modifier = Modifier.height(16.dp))
        SectionHeader(
            "HOW IT WORKS"
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "Three objects work together, for each layer:\n" +
            "\n" +
            "• The CALLOUT FUNCTION is registered with the kernel engine (FwpsCalloutRegister).\n" +
            "• The CALLOUT OBJECT tells the Base Filtering Engine, BFE, that this callout exists (FwpmCalloutAdd).\n" +
            "• The FILTER says \"at this layer, when these conditions match, call this callout\" (FwpmFilterAdd). Without a filter the function is never called.\n" +
            "\n" +
            "A name with Fwps belongs to the kernel engine, a name with Fwpm to the management side."
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "INSPECTION. The filter action is FWP_ACTION_CALLOUT_INSPECTION: the callout only looks, and answers FWP_ACTION_CONTINUE, so the other filters decide. A callout that wants to block uses FWP_ACTION_CALLOUT_TERMINATING in the filter, and in the classify function:"
        )

        Spacer(modifier = Modifier.height(8.dp))
        CodeBlock(
            "if (Out->rights & FWPS_RIGHT_ACTION_WRITE) {\n" +
            "    Out->actionType = FWP_ACTION_BLOCK;\n" +
            "    Out->rights &= ~FWPS_RIGHT_ACTION_WRITE;\n" +
            "}"
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "To limit the filter to some traffic, give it conditions, for example only remote port 443:"
        )

        Spacer(modifier = Modifier.height(8.dp))
        CodeBlock(
            "FWPM_FILTER_CONDITION0 c = { 0 };\n" +
            "c.fieldKey  = FWPM_CONDITION_IP_REMOTE_PORT;\n" +
            "c.matchType = FWP_MATCH_EQUAL;\n" +
            "c.conditionValue.type   = FWP_UINT16;\n" +
            "c.conditionValue.uint16 = 443;\n" +
            "filter.filterCondition     = &c;\n" +
            "filter.numFilterConditions = 1;"
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "IRQL. A classify function can be called at DISPATCH_LEVEL, so it must be quick and must not wait. The program path is a Unicode string, which DbgPrint may print only at PASSIVE_LEVEL, so the code checks this first."
        )

        Spacer(modifier = Modifier.height(16.dp))
        SectionHeader(
            "COMPILE"
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "VISUAL STUDIO. Install Visual Studio 2022, the Windows SDK and the WDK of the same version. Create a new project of type \"Empty WDM Driver\", add the source file, choose x64, and delete the .inf file that the template added (we load through the Service Control Manager, so there is no INF). In Linker > Input > Additional Dependencies add \$(DDK_LIB_PATH)fwpkclnt.lib and uuid.lib. Visual Studio test-signs the .sys automatically (Properties > Driver Signing)."
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "COMMAND LINE, with mkdrv.cmd from the WDM driver example:"
        )

        Spacer(modifier = Modifier.height(8.dp))
        CodeBlock(
            "mkdrv SampleWfp fwpkclnt.lib uuid.lib"
        )

        Spacer(modifier = Modifier.height(16.dp))
        SectionHeader(
            "ADD THE FILTER"
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "In this example the driver adds its own filters, so starting the driver is what adds them. Sign it, and in the test mode VM, elevated:"
        )

        Spacer(modifier = Modifier.height(8.dp))
        CodeBlock(
            "drvctl install SampleWfp C:\\drv\\SampleWfp.sys\n" +
            "drvctl start SampleWfp"
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "Check that they are there. This writes filters.xml in the current folder. Search in it for \"Sample connect\":"
        )

        Spacer(modifier = Modifier.height(8.dp))
        CodeBlock(
            "netsh wfp show filters"
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "Now open a web page, or run \"curl http://example.com\":"
        )

        Spacer(modifier = Modifier.height(8.dp))
        OutputBlock(
            "SampleWfp: watching\n" +
            "SampleWfp: CONNECT PID 8124 proto 6 192.168.1.20:50312 - 93.184.215.14:80\n" +
            "SampleWfp:   \\device\\harddiskvolume3\\windows\\system32\\curl.exe"
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "proto 6 = TCP, 17 = UDP, 1 = ICMP (for ICMP the \"ports\" are the type and code)."
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "To see the DbgPrint lines run DebugView as administrator, with Capture > Capture Kernel and Capture > Enable Verbose Kernel Output. See \"A Note About Drivers\" for the details, for signing and for test mode."
        )

        Spacer(modifier = Modifier.height(16.dp))
        SectionHeader(
            "REMOVE THE FILTER"
        )

        Spacer(modifier = Modifier.height(8.dp))
        CodeBlock(
            "drvctl stop SampleWfp\n" +
            "drvctl remove SampleWfp"
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "The driver opened the engine with FWPM_SESSION_FLAG_DYNAMIC. Everything added in a dynamic session is deleted automatically when the session closes, which happens in the unload function. If the start fails in the middle, nothing is left behind either."
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "There are two other kinds of filters:\n" +
            "\n" +
            "• STATIC (a normal session): remains after the program or driver ends, until BFE stops or the machine reboots.\n" +
            "• PERSISTENT (FWPM_FILTER_FLAG_PERSISTENT): remains also after a reboot.\n" +
            "\n" +
            "These must be deleted explicitly, by key or by the filterId that is written in filters.xml. A small user mode tool:"
        )

        Spacer(modifier = Modifier.height(8.dp))
        SourceBlock(
            "// wfpdel.cpp - delete one WFP filter by its id\n" +
            "#include <windows.h>\n" +
            "#include <fwpmu.h>\n" +
            "#include <stdio.h>\n" +
            "#include <stdlib.h>\n" +
            "#pragma comment(lib, \"fwpuclnt.lib\")\n" +
            "\n" +
            "int wmain(int argc, wchar_t** argv)\n" +
            "{\n" +
            "    if (argc != 2) {\n" +
            "        wprintf(L\"wfpdel <filterId>\\n\");\n" +
            "        return 1;\n" +
            "    }\n" +
            "    HANDLE engine = nullptr;\n" +
            "    DWORD err = FwpmEngineOpen0(nullptr,\n" +
            "        RPC_C_AUTHN_WINNT, nullptr, nullptr,\n" +
            "        &engine);\n" +
            "    if (err == ERROR_SUCCESS) {\n" +
            "        err = FwpmFilterDeleteById0(engine,\n" +
            "            _wcstoui64(argv[1], nullptr, 10));\n" +
            "        FwpmEngineClose0(engine);\n" +
            "    }\n" +
            "    wprintf(L\"Result: 0x%08lX\\n\", err);\n" +
            "    return err ? 1 : 0;\n" +
            "}"
        )

        Spacer(modifier = Modifier.height(8.dp))
        WarningText(
            "Be careful with this tool: the Windows firewall is also made of WFP filters. Delete only filters that you added. And a blocking filter whose callout driver is not running blocks the traffic, so remove the filters before the driver."
        )

        Spacer(modifier = Modifier.height(16.dp))
        SectionHeader(
            "REAUTHORIZATION"
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "ALE normally asks only ONCE for each connection. After it was allowed, the packets flow without another question. Sometimes Windows must ask again about a connection that already exists. This is REAUTHORIZATION. It happens only at the CONNECT and RECV_ACCEPT layers, not at LISTEN."
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "WHEN IT COMES:\n" +
            "\n" +
            "• POLICY CHANGE: a filter was added or removed at the layer where the connection was allowed. The existing connections are checked again when their next packet passes. Our own driver causes this when it starts, so you will see REAUTH lines for connections that were already open.\n" +
            "\n" +
            "• A DIFFERENT ARRIVAL INTERFACE: a packet arrives through another network interface than before. This applies to computers configured as weak hosts, which is not the default.\n" +
            "\n" +
            "• A PENDED OPERATION: a callout postponed the first decision with FwpsPendOperation0. After it calls FwpsCompleteOperation0, Windows asks again, and this is when the callout gives its real answer."
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "HOW TO RECOGNIZE IT: the FLAGS field contains FWP_CONDITION_FLAG_IS_REAUTHORIZE. The sample prints (REAUTH)."
        )

        Spacer(modifier = Modifier.height(8.dp))
        BodyText(
            "WHAT IS EXPECTED FROM US:\n" +
            "\n" +
            "• Decide again, by the policy of NOW. If the connection is no longer allowed, return FWP_ACTION_BLOCK, and the existing connection stops working. This is how a new firewall rule also affects open connections.\n" +
            "\n" +
            "• Answer immediately. A reauthorization cannot be pended: FwpsPendOperation0 fails with STATUS_FWP_CANNOT_PEND. If you need a slow decision, remember the earlier answer for this connection and use it.\n" +
            "\n" +
            "• Do not count it as a new connection, and do not ask the user again.\n" +
            "\n" +
            "• Do not trust the direction of the packet. An incoming packet can cause a reauthorization at CONNECT, and an outgoing one at RECV_ACCEPT. The layer tells who opened the connection.\n" +
            "\n" +
            "• Some fields can be missing (FWP_EMPTY). Check the type before reading a value, as GetNum does.\n" +
            "\n" +
            "• A driver that only watches, like this one, just returns FWP_ACTION_CONTINUE."
        )

        Spacer(modifier = Modifier.height(32.dp))

        HackerButton("BACK") { navController.popBackStack() }
    }
}
