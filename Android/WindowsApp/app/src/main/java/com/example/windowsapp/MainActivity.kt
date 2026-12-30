package com.example.windowsapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.windowsapp.ui.theme.WindowsAppTheme
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            WindowsAppTheme {
                val navController = rememberNavController()
                NavHost(navController = navController, startDestination = "splash") {
                    composable("splash") { SplashScreen(navController) }
                    composable("home") { HomeScreen(navController) }
                    composable("kernel") { KernelProgrammingScreen(navController) }
                    composable("user_mode") { UserModeProgrammingScreen(navController) }
                    composable("advanced") { AdvancedTopicsScreen(navController) }
                    composable("powershell") { PowerShellHubScreen(navController) }
                    composable("ps_01_about") { PS01AboutScreen(navController) }
                    composable("ps_02_first_script") { PS02FirstScriptScreen(navController) }
                    composable("ps_03_cmdlets") { PS03CmdletsPipelineScreen(navController) }
                    composable("ps_04_variables") { PS04VariablesTypesScreen(navController) }
                    composable("ps_05_operators") { PS05OperatorsConditionsScreen(navController) }
                    composable("ps_06_loops") { PS06LoopsScreen(navController) }
                    composable("ps_07_functions") { PS07FunctionsScreen(navController) }
                    composable("ps_08_modules") { PS08ModulesScreen(navController) }
                    composable("ps_09_scope") { PS09ScopeScreen(navController) }
                    composable("ps_10_errors") { PS10ErrorHandlingScreen(navController) }
                    composable("ps_11_scriptblocks") { PS11ScriptBlocksScreen(navController) }
                    composable("ps_12_files") { PS12FilesScreen(navController) }
                    composable("ps_13_registry") { PS13RegistryScreen(navController) }
                    composable("ps_14_processes") { PS14ProcessesServicesScreen(navController) }
                    composable("ps_15_networking") { PS15NetworkingScreen(navController) }
                    composable("ps_16_objects") { PS16ObjectPipelineScreen(navController) }
                    composable("ps_17_oop") { PS17OopScreen(navController) }
                    composable("ps_18_classes") { PS18ClassesEnumsScreen(navController) }
                    composable("ps_19_regex") { PS19RegexScreen(navController) }
                    composable("ps_20_com") { PS20ComScreen(navController) }
                    composable("ps_21_wmi_cim") { PS21WmiCimScreen(navController) }
                    composable("ps_22_dotnet") { PS22DotNetScreen(navController) }
                    composable("ps_23_reflection") { PS23ReflectionScreen(navController) }
                    composable("ps_24_adv_functions") { PS24AdvancedFunctionsScreen(navController) }
                    composable("ps_25_security") { PS25SecurityScreen(navController) }
                    composable("ps_26_project") { PS26ProjectScreen(navController) }
                    composable("kernel_data_structures") { InternalDataStructuresScreen(navController) }
                    composable("kernel_driver_object") { DriverObjectScreen(navController) }
                    composable("kernel_device_object") { DeviceObjectScreen(navController) }
                    composable("kernel_irp") { IrpScreen(navController) }
                    composable("kernel_mdl") { MdlScreen(navController) }
                    composable("kernel_nbl") { NetBufferListScreen(navController) }
                    composable("kernel_ioctl") { IoctlScreen(navController) }
                    composable("advanced_system_services") { SystemServicesScreen(navController) }
                    composable("kernel_processes_threads") { ProcessesAndThreadsScreen(navController) }
                    composable("kernel_nt_zw") { NtZwScreen(navController) }
                    composable("kernel_debugging") { KernelDebuggingScreen(navController) }
                    composable("kernel_simple_driver") { SimpleDriverScreen(navController) }
                    composable("advanced_rpc_wmi") { RpcWmiScreen(navController) }
                    composable("kernel_pnp") { PlugAndPlayScreen(navController) }
                    composable("user_writing_dll") { WritingADllScreen(navController) }
                    composable("advanced_pe_file") { PeFileScreen(navController) }
                    composable("kernel_callbacks") { RegisteringForCallbacksScreen(navController) }
                    composable("irql") { IrqlScreen(navController) }
                    composable("user_com") { ComScreen(navController) }
                    composable("how_a_debugger_works") { HowADebuggerWorksScreen(navController) }
                    composable("user_communicating_drivers") { CommunicatingWithDeviceDriversScreen(navController) }
                    composable("kernel_filter_drivers") { FilterDriversScreen(navController) }
                    composable("kernel_symbolic_links") { SymbolicLinksScreen(navController) }
                    composable("kernel_objects_overview") { ObjectsOverviewScreen(navController) }
                    composable("kernel_threads") { ThreadsScreen(navController) }
                    composable("kernel_synchronization") { SynchronizationScreen(navController) }
                    composable("kernel_interrupt_handling") { InterruptHandlingScreen(navController) }
                    composable("kernel_wfp") { WFPHubScreen(navController) }
                    composable("kernel_wfp_overview") { WFPOverviewScreen(navController) }
                    composable("kernel_wfp_sublayers") { WFPSublayersScreen(navController) }
                    composable("kernel_wfp_classify_notify") { WFPClassifyAndNotifyScreen(navController) }
                    composable("kernel_wfp_flows") { WFPFlowsScreen(navController) }
                    composable("kernel_wfp_ale_layers") { WFPALELayersScreen(navController) }
                    composable("kernel_fs_minifilters") { FileSystemMinifiltersScreen(navController) }
                    composable("user_ipc") { IPCScreen(navController) }
                    composable("user_threading_sync") { UserThreadingAndSyncScreen(navController) }
                    composable("user_winsock") { WinSockScreen(navController) }
                    composable("user_writing_service") { WritingAServiceScreen(navController) }
                    composable("advanced_access_tokens") { AccessTokensAndImpersonationScreen(navController) }
                    composable("kernel_apc") { APCScreen(navController) }
                    composable("kernel_memory_allocation") { MemoryAllocationScreen(navController) }
                    composable("kernel_bugchecks") { BugChecksAndDriverVerifierScreen(navController) }
                    composable("advanced_memory_paging") { MemoryAndPagingScreen(navController) }
                    composable("advanced_dlls") { DLLsScreen(navController) }
                    composable("user_io_completion_port") { IOCompletionPortScreen(navController) }
                    composable("user_sync_async_io") { SyncAsyncIoScreen(navController) }
                    composable("user_ui_programming") { UIProgrammingScreen(navController) }
                    composable("user_memory_allocation") { UserMemoryAllocationScreen(navController) }
                    composable("kernel_fsmf_history") { FSMFHistoryScreen(navController) }
                    composable("kernel_fsmf_altitude") { FSMFAltitudeScreen(navController) }
                    composable("kernel_fsmf_basic") { FSMFBasicScreen(navController) }
                    composable("kernel_fsmf_pre_post") { FSMFPrePostScreen(navController) }
                    composable("kernel_fsmf_raw_disk") { FSMFRawDiskScreen(navController) }
                    composable("kernel_fsmf_named_pipes") { FSMFNamedPipesScreen(navController) }
                    composable("kernel_fsmf_mup") { FSMFMupScreen(navController) }
                    composable("kernel_fsmf_reparse_point") { FSMFReparsePointScreen(navController) }
                    composable("kernel_wfp_raw_sockets") { WFPRawSocketsScreen(navController) }
                    composable("user_calling_conventions") { CallingConventionsScreen(navController) }
                    composable("advanced_oplocks") { OpportunisticLocksScreen(navController) }
                    composable("kernel_ndis_lwf") { NdisLightweightFilterScreen(navController) }
                    composable("advanced_registry") { RegistryScreen(navController) }
                    composable("advanced_paging_io") { PagingIOScreen(navController) }
                    composable("advanced_lsass") { LsassScreen(navController) }
                    composable("advanced_werfault") { WerFaultScreen(navController) }
                    composable("kernel_wsk") { WinSockKernelScreen(navController) }
                    composable("kernel_seh") { KernelSehScreen(navController) }
                    composable("kernel_networking") { NetworkingHubScreen(navController) }
                    composable("kernel_ndis_miniport") { NdisMiniportScreen(navController) }
                    composable("advanced_startup") { StartupScreen(navController) }
                    composable("advanced_elam") { ElamScreen(navController) }
                    composable("advanced_protected_ppl") { ProtectedPplScreen(navController) }
                    composable("advanced_dacl_sddl") { DaclSddlScreen(navController) }
                    composable("kernel_driver_ds") { KernelDataStructuresScreen(navController) }
                    composable("kernel_creating_irps") { CreatingIrpsScreen(navController) }
                    composable("advanced_waiting_thread") { WaitingThreadScreen(navController) }
                    composable("user_mfc") { MfcScreen(navController) }
                    composable("user_atl") { AtlScreen(navController) }
                    composable("advanced_beware_registry") { BewareRegistryScreen(navController) }
                    composable("advanced_certificate_store") { CertificateStoreScreen(navController) }
                    composable("advanced_tracing_debugging") { TracingAndDebuggingScreen(navController) }
                    composable("advanced_dll_exploits") { DllExploitsScreen(navController) }
                    composable("kernel_net_adapter_cx") { NetAdapterCxScreen(navController) }
                    composable("kernel_wdf_kmdf") { WdfKmdfScreen(navController) }
                    composable("user_wdf_umdf") { UmdfScreen(navController) }
                    composable("kernel_drivers_objects") { DriversAndObjectsScreen(navController) }
                    composable("kernel_code_examples") { KernelCodeExamplesScreen(navController) }
                    composable("advanced_fork_snapshots") { ForkSnapshotsScreen(navController) }
                    composable("advanced_screen_capture") { ScreenCaptureScreen(navController) }
                    composable("advanced_explorer_mods") { ExplorerModificationsScreen(navController) }
                    composable("kernel_fsmf_pending") { FSMFPendingScreen(navController) }
                    composable("kernel_irp_pend_cancel") { IrpPendCancelScreen(navController) }
                    composable("kernel_ex_loader") { KernelExLoaderScreen(navController) }
                    composable("kernel_ex_signing") { KernelExSigningScreen(navController) }
                    composable("kernel_ex_wdm_device") { KernelExWdmDeviceScreen(navController) }
                    composable("kernel_ex_minifilter") { KernelExMinifilterScreen(navController) }
                    composable("kernel_ex_wfp") { KernelExWfpScreen(navController) }
                    composable("kernel_ex_monitor") { KernelExMonitorScreen(navController) }
                }
            }
        }
    }
}

@Composable
fun SplashScreen(navController: NavController) {
    LaunchedEffect(Unit) {
        delay(2000)
        navController.navigate("home") {
            popUpTo("splash") { inclusive = true }
        }
    }
    Box(modifier = Modifier.fillMaxSize().background(Color.Black)) {
        Image(
            painter = painterResource(R.drawable.title),
            contentDescription = null,
            contentScale = ContentScale.Fit,
            modifier = Modifier.fillMaxSize()
        )
    }
}

@Composable
fun HubBackground(content: @Composable () -> Unit) {
    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(R.drawable.hub_background),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        content()
    }
}
