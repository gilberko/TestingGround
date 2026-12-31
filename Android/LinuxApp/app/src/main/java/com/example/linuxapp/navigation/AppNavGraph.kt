package com.example.linuxapp.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.linuxapp.screens.EbpfHubScreen
import com.example.linuxapp.screens.HomeScreen
import com.example.linuxapp.screens.SplashScreen
import com.example.linuxapp.screens.KernelHubScreen
import com.example.linuxapp.screens.LinuxHistoryScreen
import com.example.linuxapp.screens.LinuxUsageScreen
import com.example.linuxapp.screens.ShellScriptingScreen
import com.example.linuxapp.screens.UserModeHubScreen
import com.example.linuxapp.screens.ebpf.EbpfHistoryScreen
import com.example.linuxapp.screens.ebpf.EbpfProgramTypesScreen
import com.example.linuxapp.screens.ebpf.WhatIsEbpfScreen
import com.example.linuxapp.screens.kernel.CharDeviceScreen
import com.example.linuxapp.screens.kernel.DeferredWorkScreen
import com.example.linuxapp.screens.kernel.KernelDebuggingScreen
import com.example.linuxapp.screens.kernel.LoadableKernelModuleScreen
import com.example.linuxapp.screens.kernel.LowLevelPrinciplesScreen
import com.example.linuxapp.screens.kernel.LowLevelPrinciplesPart2Screen
import com.example.linuxapp.screens.kernel.OS_STRUCTS_SKB_TAB
import com.example.linuxapp.screens.kernel.OsStructsScreen
import com.example.linuxapp.screens.usermode.UserModeFilesScreen
import com.example.linuxapp.screens.usermode.UserModeNetworkingScreen
import com.example.linuxapp.screens.usermode.UserModeProcessesScreen
import com.example.linuxapp.screens.usermode.UserModeSyncScreen
import com.example.linuxapp.screens.usermode.UserModeThreadsScreen
import com.example.linuxapp.screens.usermode.UserModeIpcScreen
import com.example.linuxapp.screens.usermode.UserModeSignalsScreen
import com.example.linuxapp.screens.usermode.UserModeTunScreen
import com.example.linuxapp.screens.kernel.KernelDataStructuresScreen
import com.example.linuxapp.screens.kernel.DriverMmapScreen
import com.example.linuxapp.screens.kernel.ModuleNetfilterScreen
import com.example.linuxapp.screens.kernel.ModulePerCpuScreen
import com.example.linuxapp.screens.kernel.ModulePnpScreen
import com.example.linuxapp.screens.kernel.ModuleTimersScreen
import com.example.linuxapp.screens.kernel.KernelVfsScreen
import com.example.linuxapp.screens.kernel.BlockDeviceScreen
import com.example.linuxapp.screens.kernel.NetDeviceScreen
import com.example.linuxapp.screens.usermode.UserModeDebuggingScreen
import com.example.linuxapp.screens.usermode.UserModeSharedObjectsScreen
import com.example.linuxapp.screens.usermode.UserModeAsyncScreen
import com.example.linuxapp.screens.kernel.FileAccessWholeScreen
import com.example.linuxapp.screens.kernel.MemoryAccessWholeScreen
import com.example.linuxapp.screens.kernel.LsmScreen
import com.example.linuxapp.screens.PermissionsHubScreen
import com.example.linuxapp.screens.permissions.FilePermissionsScreen
import com.example.linuxapp.screens.permissions.CgroupsScreen
import com.example.linuxapp.screens.permissions.BootProcessScreen
import com.example.linuxapp.screens.permissions.AffinityScreen
import com.example.linuxapp.screens.permissions.ProcessSchedulingScreen
import com.example.linuxapp.screens.usermode.UserModeGraphicalScreen
import com.example.linuxapp.screens.usermode.UserModeInlineAssemblyScreen
import com.example.linuxapp.screens.usermode.UserModeFanotifyScreen
import com.example.linuxapp.screens.permissions.CallingConventionsScreen
import com.example.linuxapp.screens.permissions.MakefileCMakeScreen
import com.example.linuxapp.screens.permissions.IptablesNetfilterScreen
import com.example.linuxapp.screens.permissions.DeviceTreesScreen
import com.example.linuxapp.screens.permissions.PlugAndPlayScreen
import com.example.linuxapp.screens.permissions.StackFramesScreen
import com.example.linuxapp.screens.permissions.KernelVmDebuggingScreen
import com.example.linuxapp.screens.ebpf.EbpfSharingDataScreen
import com.example.linuxapp.screens.kernel.KernelPendOperationsScreen
import com.example.linuxapp.screens.kernel.KernelMemoryScreen
import com.example.linuxapp.screens.TheWholePictureHubScreen
import com.example.linuxapp.screens.ebpf.EbpfSimpleExampleScreen
import com.example.linuxapp.screens.ebpf.BtfScreen
import com.example.linuxapp.screens.ebpf.EbpfAdvancedScreen
import com.example.linuxapp.screens.ebpf.EbpfSecurityScreen
import com.example.linuxapp.screens.ebpf.EbpfKptrsScreen
import com.example.linuxapp.screens.ebpf.EbpfHelpersKfuncsScreen
import com.example.linuxapp.screens.ebpf.EbpfSleepableScreen
import com.example.linuxapp.screens.LinuxUsage2Screen
import com.example.linuxapp.screens.LinuxUsage3Screen
import com.example.linuxapp.screens.kernel.DeviceTypesHubScreen
import com.example.linuxapp.screens.kernel.KernelMemoryAccessScreen
import com.example.linuxapp.screens.kernel.KernelThreadingScreen
import com.example.linuxapp.screens.kernel.KernelProcessSchedulingScreen
import com.example.linuxapp.screens.kernel.ForkCloneScreen
import com.example.linuxapp.screens.kernel.DkmsScreen
import com.example.linuxapp.screens.NamespacesHubScreen
import com.example.linuxapp.screens.permissions.namespaces.AboutNamespacesScreen
import com.example.linuxapp.screens.permissions.namespaces.PidNamespaceScreen
import com.example.linuxapp.screens.permissions.namespaces.NetNamespaceScreen
import com.example.linuxapp.screens.permissions.namespaces.MountNamespaceScreen
import com.example.linuxapp.screens.permissions.namespaces.UtsNamespaceScreen
import com.example.linuxapp.screens.permissions.namespaces.IpcNamespaceScreen
import com.example.linuxapp.screens.permissions.namespaces.UserNamespaceScreen
import com.example.linuxapp.screens.permissions.namespaces.TimeNamespaceScreen
import com.example.linuxapp.screens.permissions.namespaces.CgroupNamespaceScreen
import com.example.linuxapp.screens.permissions.namespaces.AccessingNamespacesScreen
import com.example.linuxapp.screens.permissions.ProcessStartScreen
import com.example.linuxapp.screens.kernel.WritingKernelModulesHubScreen
import com.example.linuxapp.screens.kernel.SysCallsScreen
import com.example.linuxapp.screens.kernel.KallsymsScreen
import com.example.linuxapp.screens.kernel.KernelAddingFilesScreen
import com.example.linuxapp.screens.kernel.SecurityFeaturesScreen
import com.example.linuxapp.screens.kernel.NetlinkScreen
import com.example.linuxapp.screens.usermode.UserModeCommunicatingWithKernelScreen
import com.example.linuxapp.screens.kernel.KernelNetworkingScreen
import com.example.linuxapp.screens.kernel.KernelFileAccessScreen
import com.example.linuxapp.screens.kernel.LinuxDeviceModelScreen
import com.example.linuxapp.screens.kernel.ExportingKernelModuleApiScreen
import com.example.linuxapp.screens.kernel.AlternativeModuleCommScreen
import com.example.linuxapp.screens.kernel.NotifierChainsScreen
import com.example.linuxapp.screens.kernel.ErrorInjectionScreen
import com.example.linuxapp.screens.kernel.KprobesScreen
import com.example.linuxapp.screens.kernel.KernelModuleExamplesHubScreen
import com.example.linuxapp.screens.kernel.ExampleCharDeviceRustScreen
import com.example.linuxapp.screens.kernel.ExampleCharDeviceRustAltScreen
import com.example.linuxapp.screens.kernel.ExampleCharDeviceCScreen
import com.example.linuxapp.screens.kernel.ExampleCharDeviceCAltScreen
import com.example.linuxapp.screens.kernel.ExampleRamDriveScreen
import com.example.linuxapp.screens.kernel.ExampleNetfilterMonitorScreen
import com.example.linuxapp.screens.kernel.ExampleKthreadIoctlScreen
import com.example.linuxapp.screens.kernel.ExampleTracepointScreen
import com.example.linuxapp.screens.kernel.ExampleKiocbScreen
import com.example.linuxapp.screens.kernel.ArchitecturesScreen
import com.example.linuxapp.screens.kernel.SourceTreeScreen
import com.example.linuxapp.screens.kernel.TracepointsScreen
import com.example.linuxapp.screens.kernel.SymbolsTracingDebuggingHubScreen
import com.example.linuxapp.screens.kernel.RcuGracePeriodScreen
import com.example.linuxapp.screens.kernel.PreemptionScreen
import com.example.linuxapp.screens.kernel.ExecutionContextScreen
import com.example.linuxapp.screens.kernel.ExecutionContextUserMemoryScreen
import com.example.linuxapp.screens.kernel.InterruptTriggeringScreen
import com.example.linuxapp.screens.kernel.UserModeDebuggingFlowScreen
import com.example.linuxapp.screens.LinuxCommandsHubScreen
import com.example.linuxapp.screens.ebpf.EbpfModifyReturnScreen
import com.example.linuxapp.screens.permissions.ElfFileFormatScreen
import com.example.linuxapp.screens.permissions.IoUringScreen
import com.example.linuxapp.screens.permissions.DaemonsScreen
import com.example.linuxapp.screens.permissions.NatVpnScreen
import com.example.linuxapp.screens.permissions.LinuxSubsystemsScreen
import com.example.linuxapp.screens.permissions.PreemptRtScreen
import com.example.linuxapp.screens.permissions.OsKernelTypesScreen
import com.example.linuxapp.screens.ebpf.AboutEbpfHubScreen
import com.example.linuxapp.screens.ebpf.WritingEbpfHubScreen
import com.example.linuxapp.screens.ebpf.EbpfBasicCSyntaxScreen
import com.example.linuxapp.screens.ebpf.EbpfCompilingScreen
import com.example.linuxapp.screens.ebpf.EbpfPythonBccScreen
import com.example.linuxapp.screens.ebpf.BpftraceScreen
import com.example.linuxapp.screens.ebpf.BpftraceScriptSyntaxScreen
import com.example.linuxapp.screens.ebpf.EbpfPersistencyScreen
import com.example.linuxapp.screens.ebpf.EbpfLsmScreen
import com.example.linuxapp.screens.ebpf.EbpfSampleProgramsScreen
import com.example.linuxapp.screens.ebpf.EbpfManagingScreen
import com.example.linuxapp.screens.ebpf.AboutCiliumScreen
import com.example.linuxapp.screens.LicensingScreen
import com.example.linuxapp.screens.usermode.UserModeMemAllocScreen
import com.example.linuxapp.screens.usermode.UserModeMemAlloc2Screen
import com.example.linuxapp.screens.usermode.UserModeGlibcScreen
import com.example.linuxapp.screens.usermode.UserModeCodeExamplesHubScreen
import com.example.linuxapp.screens.usermode.MinimalVpnHubScreen
import com.example.linuxapp.screens.usermode.ExampleVpnClientScreen
import com.example.linuxapp.screens.usermode.ExampleVpnServerScreen
import com.example.linuxapp.screens.kernel.BuildingLoadingTracingScreen
import com.example.linuxapp.screens.usermode.ExampleHttpServerScreen
import com.example.linuxapp.screens.usermode.ExampleHttpClientScreen
import com.example.linuxapp.screens.usermode.ExampleFanotifyMonitorScreen
import com.example.linuxapp.screens.usermode.ExampleSignalHandlerScreen
import com.example.linuxapp.screens.usermode.ExampleForkExecveScreen
import com.example.linuxapp.screens.LinuxIdesScreen
import com.example.linuxapp.screens.LinuxPackageManagersScreen
import com.example.linuxapp.screens.LinuxDistributionsScreen
import com.example.linuxapp.screens.LinuxOnOtherOsScreen
import com.example.linuxapp.screens.kernel.KernelPatchingScreen

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Home : Screen("home")
    object Placeholder : Screen("placeholder/{title}") {
        fun withTitle(t: String) = "placeholder/$t"
    }
    object KernelHub         : Screen("kernel_hub")
    object KernelLkm         : Screen("kernel_lkm")
    object KernelCharDevice  : Screen("kernel_char_device")
    object KernelLowLevel    : Screen("kernel_low_level")
    object KernelLowLevel2   : Screen("kernel_low_level_2")
    object KernelOsStructs   : Screen("kernel_os_structs?tab={tab}") {
        fun createRoute(tab: Int = 0) = "kernel_os_structs?tab=$tab"
    }
    object KernelDebugging   : Screen("kernel_debugging")
    object LinuxUsage        : Screen("linux_usage")
    object UserModeHub       : Screen("user_mode_hub")
    object UserModeProcesses : Screen("user_mode_processes")
    object UserModeSync      : Screen("user_mode_sync")
    object UserModeNetworking: Screen("user_mode_networking")
    object UserModeThreads   : Screen("user_mode_threads")
    object UserModeFiles     : Screen("user_mode_files")
    object UserModeTun       : Screen("user_mode_tun")
    object KernelDeferredWork: Screen("kernel_deferred_work")
    object UserModeSignals   : Screen("user_mode_signals")
    object UserModeIpc       : Screen("user_mode_ipc")
    object ShellScripting         : Screen("shell_scripting")
    object KernelDataStructures   : Screen("kernel_data_structures")
    object KernelVfs              : Screen("kernel_vfs")
    object KernelBlockDevice      : Screen("kernel_block_device")
    object KernelNetDevice        : Screen("kernel_net_device")
    object UserModeDebugging      : Screen("user_mode_debugging")
    object UserModeSharedObjects  : Screen("user_mode_shared_objects")
    object LinuxHistory           : Screen("linux_history")
    object EbpfHub                : Screen("ebpf_hub")
    object EbpfHistory            : Screen("ebpf_history")
    object EbpfWhatIs             : Screen("ebpf_what_is")
    object EbpfProgramTypes       : Screen("ebpf_program_types")
    object UserModeAsync          : Screen("user_mode_async")
    object KernelFileAccessWhole  : Screen("kernel_file_access_whole")
    object KernelMemoryAccessWhole: Screen("kernel_memory_access_whole")
    object KernelLsm              : Screen("kernel_lsm")
    object PermissionsHub         : Screen("permissions_hub")
    object FilePermissions        : Screen("file_permissions")
    object Cgroups                : Screen("cgroups")
    object EbpfSimpleExample      : Screen("ebpf_simple_example")
    object EbpfBtf                : Screen("ebpf_btf")
    object EbpfAdvanced           : Screen("ebpf_advanced")
    object EbpfSecurity           : Screen("ebpf_security")
    object AdvancedBootProcess       : Screen("advanced_boot_process")
    object UserModeGraphical         : Screen("user_mode_graphical")
    object AdvancedAffinity          : Screen("advanced_affinity")
    object AdvancedProcessScheduling : Screen("advanced_process_scheduling")
    object UserModeInlineAssembly    : Screen("user_mode_inline_assembly")
    object UserModeFanotify          : Screen("user_mode_fanotify")
    object CallingConventions        : Screen("calling_conventions")
    object KernelPendOperations      : Screen("kernel_pend_operations")
    object TheWholePictureHub        : Screen("the_whole_picture_hub")
    object KernelMemoryManagement    : Screen("kernel_memory_management")
    object AdvancedMakefileCmake      : Screen("advanced_makefile_cmake")
    object AdvancedIptablesNetfilter  : Screen("advanced_iptables_netfilter")
    object AdvancedDeviceTrees       : Screen("advanced_device_trees")
    object AdvancedPlugAndPlay       : Screen("advanced_plug_and_play")
    object AdvancedStackFrames       : Screen("advanced_stack_frames")
    object AdvancedKernelVmDebugging : Screen("advanced_kernel_vm_debugging")
    object EbpfSharingData           : Screen("ebpf_sharing_data")
    object EbpfKptrs                 : Screen("ebpf_kptrs")
    object EbpfHelpersKfuncs         : Screen("ebpf_helpers_kfuncs")
    object DeviceTypesHub            : Screen("device_types_hub")
    object KernelMemoryAccess        : Screen("kernel_memory_access")
    object KernelDriverMmap          : Screen("kernel_driver_mmap")
    object ModulePnp                 : Screen("module_pnp")
    object ModuleNetfilter           : Screen("module_netfilter")
    object ModuleTimers              : Screen("module_timers")
    object ModulePerCpu              : Screen("module_per_cpu")
    object KernelThreading           : Screen("kernel_threading")
    object LinuxUsage2               : Screen("linux_usage_2")
    object LinuxUsage3               : Screen("linux_usage_3")
    object UserModeForkClone               : Screen("user_mode_fork_clone")
    object KernelDkms                      : Screen("kernel_dkms")
    object KernelProcessSchedulingWhole    : Screen("kernel_process_scheduling_whole")
    object EbpfSleepable                  : Screen("ebpf_sleepable")
    object NamespacesHub          : Screen("namespaces_hub")
    object AboutNamespaces        : Screen("about_namespaces")
    object PidNamespace           : Screen("pid_namespace")
    object NetNamespace           : Screen("net_namespace")
    object MountNamespace         : Screen("mount_namespace")
    object UtsNamespace           : Screen("uts_namespace")
    object IpcNamespace           : Screen("ipc_namespace")
    object UserNamespace          : Screen("user_namespace")
    object TimeNamespace          : Screen("time_namespace")
    object CgroupNamespace        : Screen("cgroup_namespace")
    object AccessingNamespaces    : Screen("accessing_namespaces")
    object AdvancedProcessStart       : Screen("advanced_process_start")
    object WritingKernelModulesHub    : Screen("writing_kernel_modules_hub")
    object SysCalls                   : Screen("kernel_sys_calls")
    object Kallsyms                   : Screen("kernel_kallsyms")
    object KernelAddingFiles          : Screen("kernel_adding_files")
    object KernelSecurityFeatures     : Screen("kernel_security_features")
    object KernelNetlink               : Screen("kernel_netlink")
    object UsermodeCommunicatingWithKernel : Screen("usermode_communicating_with_kernel")
    object KernelNetworking            : Screen("kernel_networking")
    object KernelFileAccess            : Screen("kernel_file_access")
    object LinuxDeviceModel            : Screen("linux_device_model")
    object ExportingKernelModuleApi    : Screen("exporting_kernel_module_api")
    object AlternativeModuleComm       : Screen("alternative_module_comm")
    object NotifierChains              : Screen("notifier_chains")
    object KernelErrorInjection        : Screen("kernel_error_injection")
    object KernelKprobes               : Screen("kernel_kprobes")
    object KernelModuleExamplesHub     : Screen("kernel_module_examples_hub")
    object ExampleCharDeviceRust       : Screen("example_char_device_rust")
    object ExampleCharDeviceRustAlt   : Screen("example_char_device_rust_alt")
    object ExampleCharDeviceC          : Screen("example_char_device_c")
    object ExampleCharDeviceCAlt      : Screen("example_char_device_c_alt")
    object ExampleRamDrive             : Screen("example_ram_drive")
    object ExampleNetfilterMonitor : Screen("example_netfilter_monitor")
    object ExampleKthreadIoctl : Screen("example_kthread_ioctl")
    object ExampleTracepoint : Screen("example_tracepoint")
    object ExampleKiocb : Screen("example_kiocb")
    object KernelArchitectures : Screen("kernel_architectures")
    object KernelSourceTree : Screen("kernel_source_tree")
    object KernelTracepoints           : Screen("kernel_tracepoints")
    object EbpfModifyReturn            : Screen("ebpf_modify_return")
    object AdvancedElfFileFormat       : Screen("advanced_elf_file_format")
    object AdvancedIoUring             : Screen("advanced_io_uring")
    object AdvancedDaemons             : Screen("advanced_daemons")
    object AdvancedNatVpn              : Screen("advanced_nat_vpn")
    object AdvancedLinuxSubsystems     : Screen("advanced_linux_subsystems")
    object AdvancedPreemptRt           : Screen("advanced_preempt_rt")
    object AdvancedOsKernelTypes       : Screen("advanced_os_kernel_types")
    object ExecutionContext            : Screen("execution_context")
    object ExecutionContextUserMemory  : Screen("execution_context_user_memory")
    object EbpfBpftrace                : Screen("ebpf_bpftrace")
    object EbpfPersistency             : Screen("ebpf_persistency")
    object EbpfLsm                     : Screen("ebpf_lsm")
    object EbpfSamplePrograms          : Screen("ebpf_sample_programs")
    object EbpfManaging                : Screen("ebpf_managing")
    object EbpfAboutCilium             : Screen("ebpf_about_cilium")
    object EbpfBpftraceScriptSyntax    : Screen("ebpf_bpftrace_script_syntax")
    object AboutEbpfHub                : Screen("about_ebpf_hub")
    object WritingEbpfHub              : Screen("writing_ebpf_hub")
    object EbpfBasicCSyntax            : Screen("ebpf_basic_c_syntax")
    object EbpfCompiling               : Screen("ebpf_compiling")
    object EbpfPythonBcc               : Screen("ebpf_python_bcc")
    object Licensing                   : Screen("licensing")
    object UserModeMemAlloc            : Screen("user_mode_mem_alloc")
    object UserModeMemAlloc2           : Screen("user_mode_mem_alloc_2")
    object UserModeGlibc               : Screen("user_mode_glibc")
    object UserModeCodeExamplesHub : Screen("user_mode_code_examples_hub")
    object ExampleHttpServer : Screen("example_http_server")
    object ExampleHttpClient : Screen("example_http_client")
    object ExampleFanotifyMonitor : Screen("example_fanotify_monitor")
    object ExampleSignalHandler : Screen("example_signal_handler")
    object ExampleForkExecve : Screen("example_fork_execve")
    object MinimalVpnHub : Screen("minimal_vpn_hub")
    object ExampleVpnClient : Screen("example_vpn_client")
    object ExampleVpnServer : Screen("example_vpn_server")
    object BuildingLoadingTracing : Screen("building_loading_tracing")
    object LinuxIdes                   : Screen("linux_ides")
    object LinuxPackageManagers        : Screen("linux_package_managers")
    object LinuxDistributions          : Screen("linux_distributions")
    object LinuxOnOtherOs              : Screen("linux_on_other_os")
    object KernelPatching              : Screen("kernel_patching")
    object LinuxCommandsHub            : Screen("linux_commands_hub")
    object SymbolsTracingDebuggingHub  : Screen("symbols_tracing_debugging_hub")
    object FlowsRcuGracePeriod         : Screen("flows_rcu_grace_period")
    object FlowsPreemption             : Screen("flows_preemption")
    object FlowsInterruptTriggering    : Screen("flows_interrupt_triggering")
    object FlowsUserModeDebugging      : Screen("flows_user_mode_debugging")
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNavGraph(navController: NavHostController) {
    NavHost(navController = navController, startDestination = Screen.Splash.route) {

        composable(Screen.Splash.route) {
            SplashScreen(onFinished = {
                navController.navigate(Screen.Home.route) {
                    popUpTo(Screen.Splash.route) { inclusive = true }
                }
            })
        }

        composable(Screen.Home.route) {
            HomeScreen(
                onCommandsAndScripting = { navController.navigate(Screen.LinuxCommandsHub.route) },
                onFlowsUnderTheHood = { navController.navigate(Screen.TheWholePictureHub.route) },
                onLinuxHistory = { navController.navigate(Screen.LinuxHistory.route) },
                onIdes = { navController.navigate(Screen.LinuxIdes.route) },
                onPackageManagers = { navController.navigate(Screen.LinuxPackageManagers.route) },
                onUserMode = { navController.navigate(Screen.UserModeHub.route) },
                onKernelMode = { navController.navigate(Screen.KernelHub.route) },
                onEbpf = { navController.navigate(Screen.EbpfHub.route) },
                onPermissions = { navController.navigate(Screen.PermissionsHub.route) },
                onLinuxDistributions = { navController.navigate(Screen.LinuxDistributions.route) },
                onLinuxOnOtherOs = { navController.navigate(Screen.LinuxOnOtherOs.route) },
                onLicensing = { navController.navigate(Screen.Licensing.route) }
            )
        }

        composable(
            route = Screen.Placeholder.route,
            arguments = listOf(navArgument("title") { type = NavType.StringType })
        ) { backStack ->
            val title = backStack.arguments?.getString("title") ?: ""
            Scaffold(
                topBar = {
                    TopAppBar(
                        title = {},
                        navigationIcon = {
                            IconButton(onClick = { navController.popBackStack() }) {
                                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
                            }
                        },
                        colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Black)
                    )
                }
            ) { innerPadding ->
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.Black)
                        .padding(innerPadding),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = "$title\n\nComing Soon", color = Color.White, textAlign = TextAlign.Center)
                }
            }
        }

        composable(Screen.KernelHub.route) {
            KernelHubScreen(
                onBack = { navController.popBackStack() },
                onWritingKernelModules = { navController.navigate(Screen.WritingKernelModulesHub.route) },
                onSymbolsTracingDebugging = { navController.navigate(Screen.SymbolsTracingDebuggingHub.route) },
                onLowLevel = { navController.navigate(Screen.KernelLowLevel.route) },
                onOsStructs = { navController.navigate(Screen.KernelOsStructs.createRoute()) },
                onLowLevel2 = { navController.navigate(Screen.KernelLowLevel2.route) },
                onDataStructures = { navController.navigate(Screen.KernelDataStructures.route) },
                onVfs = { navController.navigate(Screen.KernelVfs.route) },
                onMemoryManagement = { navController.navigate(Screen.KernelMemoryManagement.route) },
                onDkms = { navController.navigate(Screen.KernelDkms.route) },
                onSysCalls = { navController.navigate(Screen.SysCalls.route) },
                onAddingFiles = { navController.navigate(Screen.KernelAddingFiles.route) },
                onSecurityFeatures = { navController.navigate(Screen.KernelSecurityFeatures.route) },
                onPatching = { navController.navigate(Screen.KernelPatching.route) },
                onExecutionContext = { navController.navigate(Screen.ExecutionContext.route) },
                onExecutionContextUserMemory = { navController.navigate(Screen.ExecutionContextUserMemory.route) },
                onArchitectures = { navController.navigate(Screen.KernelArchitectures.route) },
                onSourceTree = { navController.navigate(Screen.KernelSourceTree.route) }
            )
        }

        composable(Screen.LinuxCommandsHub.route) {
            LinuxCommandsHubScreen(
                onBack = { navController.popBackStack() },
                onLinuxCommands = { navController.navigate(Screen.LinuxUsage.route) },
                onMoreLinuxCommands = { navController.navigate(Screen.LinuxUsage2.route) },
                onYetMoreLinuxCommands = { navController.navigate(Screen.LinuxUsage3.route) },
                onShellScripting = { navController.navigate(Screen.ShellScripting.route) }
            )
        }
        composable(Screen.SymbolsTracingDebuggingHub.route) {
            SymbolsTracingDebuggingHubScreen(
                onBack = { navController.popBackStack() },
                onKallsyms = { navController.navigate(Screen.Kallsyms.route) },
                onKernelDebugging = { navController.navigate(Screen.KernelDebugging.route) },
                onTracepoints = { navController.navigate(Screen.KernelTracepoints.route) }
            )
        }
        composable(Screen.FlowsRcuGracePeriod.route) {
            RcuGracePeriodScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.FlowsPreemption.route) {
            PreemptionScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.FlowsInterruptTriggering.route) {
            InterruptTriggeringScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.FlowsUserModeDebugging.route) {
            UserModeDebuggingFlowScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.LinuxDistributions.route) {
            LinuxDistributionsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.LinuxOnOtherOs.route) {
            LinuxOnOtherOsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.KernelPatching.route) {
            KernelPatchingScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.KernelLkm.route) {
            LoadableKernelModuleScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.KernelCharDevice.route) {
            CharDeviceScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.KernelLowLevel.route) {
            LowLevelPrinciplesScreen(
                onBack = { navController.popBackStack() },
                onTimers = { navController.navigate(Screen.ModuleTimers.route) }
            )
        }
        composable(Screen.KernelLowLevel2.route) {
            LowLevelPrinciplesPart2Screen(onBack = { navController.popBackStack() })
        }
        composable(
            route = Screen.KernelOsStructs.route,
            arguments = listOf(navArgument("tab") { type = NavType.IntType; defaultValue = 0 })
        ) { entry ->
            OsStructsScreen(
                onBack = { navController.popBackStack() },
                onNetfilter = { navController.navigate(Screen.ModuleNetfilter.route) },
                initialTab = entry.arguments?.getInt("tab") ?: 0
            )
        }
        composable(Screen.KernelDebugging.route) {
            KernelDebuggingScreen(onBack = { navController.popBackStack() })
        }

        composable(Screen.LinuxUsage.route) {
            LinuxUsageScreen(onBack = { navController.popBackStack() })
        }

        composable(Screen.UserModeHub.route) {
            UserModeHubScreen(
                onBack = { navController.popBackStack() },
                onProcesses = { navController.navigate(Screen.UserModeProcesses.route) },
                onForkClone = { navController.navigate(Screen.UserModeForkClone.route) },
                onSync = { navController.navigate(Screen.UserModeSync.route) },
                onNetworking = { navController.navigate(Screen.UserModeNetworking.route) },
                onThreads = { navController.navigate(Screen.UserModeThreads.route) },
                onFiles = { navController.navigate(Screen.UserModeFiles.route) },
                onSignals = { navController.navigate(Screen.UserModeSignals.route) },
                onIpc = { navController.navigate(Screen.UserModeIpc.route) },
                onDebugging = { navController.navigate(Screen.UserModeDebugging.route) },
                onSharedObjects = { navController.navigate(Screen.UserModeSharedObjects.route) },
                onAsyncOperations = { navController.navigate(Screen.UserModeAsync.route) },
                onGraphicalInterface = { navController.navigate(Screen.UserModeGraphical.route) },
                onInlineAssembly = { navController.navigate(Screen.UserModeInlineAssembly.route) },
                onFanotify = { navController.navigate(Screen.UserModeFanotify.route) },
                onCommunicatingWithKernel = { navController.navigate(Screen.UsermodeCommunicatingWithKernel.route) },
                onMemAlloc = { navController.navigate(Screen.UserModeMemAlloc.route) },
                onMemAlloc2 = { navController.navigate(Screen.UserModeMemAlloc2.route) },
                onGlibc = { navController.navigate(Screen.UserModeGlibc.route) },
                onCodeExamples = { navController.navigate(Screen.UserModeCodeExamplesHub.route) }
            )
        }
        composable(Screen.UserModeSync.route) {
            UserModeSyncScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.UserModeNetworking.route) {
            UserModeNetworkingScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.UserModeThreads.route) {
            UserModeThreadsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.UserModeFiles.route) {
            UserModeFilesScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.UserModeProcesses.route) {
            UserModeProcessesScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.UserModeTun.route) {
            UserModeTunScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.KernelDeferredWork.route) {
            DeferredWorkScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.UserModeSignals.route) {
            UserModeSignalsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.UserModeIpc.route) {
            UserModeIpcScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.ShellScripting.route) {
            ShellScriptingScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.KernelDataStructures.route) {
            KernelDataStructuresScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.KernelVfs.route) {
            KernelVfsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.KernelBlockDevice.route) {
            BlockDeviceScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.KernelNetDevice.route) {
            NetDeviceScreen(
                onBack = { navController.popBackStack() },
                onPnpDriver = { navController.navigate(Screen.ModulePnp.route) }
            )
        }
        composable(Screen.UserModeDebugging.route) {
            UserModeDebuggingScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.UserModeSharedObjects.route) {
            UserModeSharedObjectsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.LinuxHistory.route) {
            LinuxHistoryScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.LinuxIdes.route) {
            LinuxIdesScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.LinuxPackageManagers.route) {
            LinuxPackageManagersScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.EbpfHub.route) {
            EbpfHubScreen(
                onBack = { navController.popBackStack() },
                onAboutEbpf = { navController.navigate(Screen.AboutEbpfHub.route) },
                onEbpfProgramTypes = { navController.navigate(Screen.EbpfProgramTypes.route) },
                onBtf = { navController.navigate(Screen.EbpfBtf.route) },
                onEbpfSecurity = { navController.navigate(Screen.EbpfSecurity.route) },
                onEbpfHelpersKfuncs = { navController.navigate(Screen.EbpfHelpersKfuncs.route) },
                onEbpfSleepable = { navController.navigate(Screen.EbpfSleepable.route) },
                onAboutCilium = { navController.navigate(Screen.EbpfAboutCilium.route) },
                onEbpfPersistency = { navController.navigate(Screen.EbpfPersistency.route) },
                onEbpfLsm = { navController.navigate(Screen.EbpfLsm.route) },
                onEbpfManaging = { navController.navigate(Screen.EbpfManaging.route) },
                onWritingEbpf = { navController.navigate(Screen.WritingEbpfHub.route) }
            )
        }
        composable(Screen.AboutEbpfHub.route) {
            AboutEbpfHubScreen(
                onBack = { navController.popBackStack() },
                onEbpfHistory = { navController.navigate(Screen.EbpfHistory.route) },
                onWhatIsEbpf = { navController.navigate(Screen.EbpfWhatIs.route) }
            )
        }
        composable(Screen.WritingEbpfHub.route) {
            WritingEbpfHubScreen(
                onBack = { navController.popBackStack() },
                onEbpfBasicCSyntax = { navController.navigate(Screen.EbpfBasicCSyntax.route) },
                onEbpfCompiling = { navController.navigate(Screen.EbpfCompiling.route) },
                onEbpfPythonBcc = { navController.navigate(Screen.EbpfPythonBcc.route) },
                onEbpfSimpleExample = { navController.navigate(Screen.EbpfSimpleExample.route) },
                onEbpfAdvanced = { navController.navigate(Screen.EbpfAdvanced.route) },
                onEbpfSharingData = { navController.navigate(Screen.EbpfSharingData.route) },
                onEbpfKptrs = { navController.navigate(Screen.EbpfKptrs.route) },
                onEbpfModifyReturn = { navController.navigate(Screen.EbpfModifyReturn.route) },
                onEbpfSamplePrograms = { navController.navigate(Screen.EbpfSamplePrograms.route) },
                onBpftrace = { navController.navigate(Screen.EbpfBpftrace.route) },
                onBpftraceScriptSyntax = { navController.navigate(Screen.EbpfBpftraceScriptSyntax.route) }
            )
        }
        composable(Screen.EbpfBasicCSyntax.route) {
            EbpfBasicCSyntaxScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.EbpfCompiling.route) {
            EbpfCompilingScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.EbpfPythonBcc.route) {
            EbpfPythonBccScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.EbpfHistory.route) {
            EbpfHistoryScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.EbpfWhatIs.route) {
            WhatIsEbpfScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.EbpfProgramTypes.route) {
            EbpfProgramTypesScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.UserModeAsync.route) {
            UserModeAsyncScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.KernelFileAccessWhole.route) {
            FileAccessWholeScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.KernelMemoryAccessWhole.route) {
            MemoryAccessWholeScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.KernelLsm.route) {
            LsmScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.PermissionsHub.route) {
            PermissionsHubScreen(
                onBack = { navController.popBackStack() },
                onFilePermissions = { navController.navigate(Screen.FilePermissions.route) },
                onCgroups = { navController.navigate(Screen.Cgroups.route) },
                onTun = { navController.navigate(Screen.UserModeTun.route) },
                onBootProcess = { navController.navigate(Screen.AdvancedBootProcess.route) },
                onAffinity = { navController.navigate(Screen.AdvancedAffinity.route) },
                onProcessScheduling = { navController.navigate(Screen.AdvancedProcessScheduling.route) },
                onCallingConventions = { navController.navigate(Screen.CallingConventions.route) },
                onLsm = { navController.navigate(Screen.KernelLsm.route) },
                onMakefileCmake = { navController.navigate(Screen.AdvancedMakefileCmake.route) },
                onIptablesNetfilter = { navController.navigate(Screen.AdvancedIptablesNetfilter.route) },
                onDeviceTrees = { navController.navigate(Screen.AdvancedDeviceTrees.route) },
                onPlugAndPlay = { navController.navigate(Screen.AdvancedPlugAndPlay.route) },
                onStackFrames = { navController.navigate(Screen.AdvancedStackFrames.route) },
                onKernelVmDebugging = { navController.navigate(Screen.AdvancedKernelVmDebugging.route) },
                onNamespaces = { navController.navigate(Screen.NamespacesHub.route) },
                onProcessStart = { navController.navigate(Screen.AdvancedProcessStart.route) },
                onElfFileFormat = { navController.navigate(Screen.AdvancedElfFileFormat.route) },
                onIoUring = { navController.navigate(Screen.AdvancedIoUring.route) },
                onDaemons = { navController.navigate(Screen.AdvancedDaemons.route) },
                onNatVpn = { navController.navigate(Screen.AdvancedNatVpn.route) },
                onLinuxSubsystems = { navController.navigate(Screen.AdvancedLinuxSubsystems.route) },
                onPreemptRt = { navController.navigate(Screen.AdvancedPreemptRt.route) },
                onOsKernelTypes = { navController.navigate(Screen.AdvancedOsKernelTypes.route) }
            )
        }
        composable(Screen.NamespacesHub.route) {
            NamespacesHubScreen(
                onBack = { navController.popBackStack() },
                onAboutNamespaces = { navController.navigate(Screen.AboutNamespaces.route) },
                onPidNamespace = { navController.navigate(Screen.PidNamespace.route) },
                onNetNamespace = { navController.navigate(Screen.NetNamespace.route) },
                onMountNamespace = { navController.navigate(Screen.MountNamespace.route) },
                onUtsNamespace = { navController.navigate(Screen.UtsNamespace.route) },
                onIpcNamespace = { navController.navigate(Screen.IpcNamespace.route) },
                onUserNamespace = { navController.navigate(Screen.UserNamespace.route) },
                onTimeNamespace = { navController.navigate(Screen.TimeNamespace.route) },
                onCgroupNamespace = { navController.navigate(Screen.CgroupNamespace.route) },
                onAccessingNamespaces = { navController.navigate(Screen.AccessingNamespaces.route) }
            )
        }
        composable(Screen.AboutNamespaces.route) {
            AboutNamespacesScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.PidNamespace.route) {
            PidNamespaceScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.NetNamespace.route) {
            NetNamespaceScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.MountNamespace.route) {
            MountNamespaceScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.UtsNamespace.route) {
            UtsNamespaceScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.IpcNamespace.route) {
            IpcNamespaceScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.UserNamespace.route) {
            UserNamespaceScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.TimeNamespace.route) {
            TimeNamespaceScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.CgroupNamespace.route) {
            CgroupNamespaceScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.AccessingNamespaces.route) {
            AccessingNamespacesScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.FilePermissions.route) {
            FilePermissionsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.Cgroups.route) {
            CgroupsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.EbpfSimpleExample.route) {
            EbpfSimpleExampleScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.EbpfBtf.route) {
            BtfScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.EbpfAdvanced.route) {
            EbpfAdvancedScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.EbpfSecurity.route) {
            EbpfSecurityScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.AdvancedBootProcess.route) {
            BootProcessScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.UserModeGraphical.route) {
            UserModeGraphicalScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.AdvancedAffinity.route) {
            AffinityScreen(
                onBack = { navController.popBackStack() },
                onPerCpu = { navController.navigate(Screen.ModulePerCpu.route) }
            )
        }
        composable(Screen.AdvancedProcessScheduling.route) {
            ProcessSchedulingScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.UserModeInlineAssembly.route) {
            UserModeInlineAssemblyScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.UserModeFanotify.route) {
            UserModeFanotifyScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.UserModeMemAlloc.route) {
            UserModeMemAllocScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.UserModeMemAlloc2.route) {
            UserModeMemAlloc2Screen(onBack = { navController.popBackStack() })
        }
        composable(Screen.UserModeCodeExamplesHub.route) {
            UserModeCodeExamplesHubScreen(
                onBack = { navController.popBackStack() },
                onHttpServer = { navController.navigate(Screen.ExampleHttpServer.route) },
                onHttpClient = { navController.navigate(Screen.ExampleHttpClient.route) },
                onFanotifyMonitor = { navController.navigate(Screen.ExampleFanotifyMonitor.route) },
                onSignalHandler = { navController.navigate(Screen.ExampleSignalHandler.route) },
                onForkExecve = { navController.navigate(Screen.ExampleForkExecve.route) },
                onMinimalVpn = { navController.navigate(Screen.MinimalVpnHub.route) }
            )
        }
        composable(Screen.MinimalVpnHub.route) {
            MinimalVpnHubScreen(
                onBack = { navController.popBackStack() },
                onVpnClient = { navController.navigate(Screen.ExampleVpnClient.route) },
                onVpnServer = { navController.navigate(Screen.ExampleVpnServer.route) }
            )
        }
        composable(Screen.ExampleVpnClient.route) {
            ExampleVpnClientScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.ExampleVpnServer.route) {
            ExampleVpnServerScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.BuildingLoadingTracing.route) {
            BuildingLoadingTracingScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.ExampleHttpServer.route) {
            ExampleHttpServerScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.ExampleHttpClient.route) {
            ExampleHttpClientScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.ExampleFanotifyMonitor.route) {
            ExampleFanotifyMonitorScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.ExampleSignalHandler.route) {
            ExampleSignalHandlerScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.UserModeGlibc.route) {
            UserModeGlibcScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.CallingConventions.route) {
            CallingConventionsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.KernelPendOperations.route) {
            KernelPendOperationsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.TheWholePictureHub.route) {
            TheWholePictureHubScreen(
                onBack = { navController.popBackStack() },
                onFileAccessWhole = { navController.navigate(Screen.KernelFileAccessWhole.route) },
                onMemoryAccessWhole = { navController.navigate(Screen.KernelMemoryAccessWhole.route) },
                onProcessScheduling = { navController.navigate(Screen.KernelProcessSchedulingWhole.route) },
                onRcuGracePeriod = { navController.navigate(Screen.FlowsRcuGracePeriod.route) },
                onPreemption = { navController.navigate(Screen.FlowsPreemption.route) },
                onInterruptTriggering = { navController.navigate(Screen.FlowsInterruptTriggering.route) },
                onUserModeDebugging = { navController.navigate(Screen.FlowsUserModeDebugging.route) }
            )
        }
        composable(Screen.KernelProcessSchedulingWhole.route) {
            KernelProcessSchedulingScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.KernelMemoryManagement.route) {
            KernelMemoryScreen(
                onBack = { navController.popBackStack() },
                onDriverMmap = { navController.navigate(Screen.KernelDriverMmap.route) }
            )
        }
        composable(Screen.ModulePnp.route) {
            ModulePnpScreen(
                onBack = { navController.popBackStack() },
                onPlugAndPlay = { navController.navigate(Screen.AdvancedPlugAndPlay.route) },
                onNetDevice = { navController.navigate(Screen.KernelNetDevice.route) },
                onSkBuff = { navController.navigate(Screen.KernelOsStructs.createRoute(OS_STRUCTS_SKB_TAB)) }
            )
        }
        composable(Screen.ModuleNetfilter.route) {
            ModuleNetfilterScreen(
                onBack = { navController.popBackStack() },
                onIptables = { navController.navigate(Screen.AdvancedIptablesNetfilter.route) },
                onMonitorExample = { navController.navigate(Screen.ExampleNetfilterMonitor.route) },
                onSkBuff = { navController.navigate(Screen.KernelOsStructs.createRoute(OS_STRUCTS_SKB_TAB)) },
                onPerCpu = { navController.navigate(Screen.ModulePerCpu.route) },
                onExecutionContext = { navController.navigate(Screen.ExecutionContext.route) }
            )
        }
        composable(Screen.ModuleTimers.route) {
            ModuleTimersScreen(
                onBack = { navController.popBackStack() },
                onLowLevel = { navController.navigate(Screen.KernelLowLevel.route) },
                onDeferredWork = { navController.navigate(Screen.KernelDeferredWork.route) },
                onExecutionContext = { navController.navigate(Screen.ExecutionContext.route) }
            )
        }
        composable(Screen.ModulePerCpu.route) {
            ModulePerCpuScreen(
                onBack = { navController.popBackStack() },
                onAffinity = { navController.navigate(Screen.AdvancedAffinity.route) },
                onTimers = { navController.navigate(Screen.ModuleTimers.route) }
            )
        }
        composable(Screen.KernelDriverMmap.route) {
            DriverMmapScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.AdvancedMakefileCmake.route) {
            MakefileCMakeScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.AdvancedIptablesNetfilter.route) {
            IptablesNetfilterScreen(
                onBack = { navController.popBackStack() },
                onNetfilterModule = { navController.navigate(Screen.ModuleNetfilter.route) }
            )
        }
        composable(Screen.AdvancedDeviceTrees.route) {
            DeviceTreesScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.AdvancedPlugAndPlay.route) {
            PlugAndPlayScreen(
                onBack = { navController.popBackStack() },
                onPnpDriver = { navController.navigate(Screen.ModulePnp.route) }
            )
        }
        composable(Screen.AdvancedStackFrames.route) {
            StackFramesScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.AdvancedKernelVmDebugging.route) {
            KernelVmDebuggingScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.AdvancedProcessStart.route) {
            ProcessStartScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.AdvancedElfFileFormat.route) {
            ElfFileFormatScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.AdvancedIoUring.route) {
            IoUringScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.AdvancedDaemons.route) {
            DaemonsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.AdvancedNatVpn.route) {
            NatVpnScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.AdvancedLinuxSubsystems.route) {
            LinuxSubsystemsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.AdvancedPreemptRt.route) {
            PreemptRtScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.AdvancedOsKernelTypes.route) {
            OsKernelTypesScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.ExecutionContext.route) {
            ExecutionContextScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.ExecutionContextUserMemory.route) {
            ExecutionContextUserMemoryScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.EbpfSharingData.route) {
            EbpfSharingDataScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.EbpfKptrs.route) {
            EbpfKptrsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.EbpfHelpersKfuncs.route) {
            EbpfHelpersKfuncsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.EbpfSleepable.route) {
            EbpfSleepableScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.DeviceTypesHub.route) {
            DeviceTypesHubScreen(
                onBack = { navController.popBackStack() },
                onCharDevice = { navController.navigate(Screen.KernelCharDevice.route) },
                onBlockDevice = { navController.navigate(Screen.KernelBlockDevice.route) },
                onNetDevice = { navController.navigate(Screen.KernelNetDevice.route) }
            )
        }
        composable(Screen.KernelMemoryAccess.route) {
            KernelMemoryAccessScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.KernelThreading.route) {
            KernelThreadingScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.LinuxUsage2.route) {
            LinuxUsage2Screen(onBack = { navController.popBackStack() })
        }
        composable(Screen.LinuxUsage3.route) {
            LinuxUsage3Screen(onBack = { navController.popBackStack() })
        }
        composable(Screen.UserModeForkClone.route) {
            ForkCloneScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.KernelDkms.route) {
            DkmsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.WritingKernelModulesHub.route) {
            WritingKernelModulesHubScreen(
                onBack               = { navController.popBackStack() },
                onLkm                = { navController.navigate(Screen.KernelLkm.route) },
                onBuildingLoadingTracing = { navController.navigate(Screen.BuildingLoadingTracing.route) },
                onDeviceTypes        = { navController.navigate(Screen.DeviceTypesHub.route) },
                onKernelMemoryAccess = { navController.navigate(Screen.KernelMemoryAccess.route) },
                onDriverMmap         = { navController.navigate(Screen.KernelDriverMmap.route) },
                onKernelThreading    = { navController.navigate(Screen.KernelThreading.route) },
                onPendOperations     = { navController.navigate(Screen.KernelPendOperations.route) },
                onDeferredWork       = { navController.navigate(Screen.KernelDeferredWork.route) },
                onNetlink            = { navController.navigate(Screen.KernelNetlink.route) },
                onNetworking         = { navController.navigate(Screen.KernelNetworking.route) },
                onFileAccess         = { navController.navigate(Screen.KernelFileAccess.route) },
                onLinuxDeviceModel   = { navController.navigate(Screen.LinuxDeviceModel.route) },
                onExportingApi       = { navController.navigate(Screen.ExportingKernelModuleApi.route) },
                onAltModuleComm      = { navController.navigate(Screen.AlternativeModuleComm.route) },
                onNotifierChains     = { navController.navigate(Screen.NotifierChains.route) },
                onErrorInjection     = { navController.navigate(Screen.KernelErrorInjection.route) },
                onKprobes            = { navController.navigate(Screen.KernelKprobes.route) },
                onTracepoints        = { navController.navigate(Screen.KernelTracepoints.route) },
                onPnp               = { navController.navigate(Screen.ModulePnp.route) },
                onNetfilter         = { navController.navigate(Screen.ModuleNetfilter.route) },
                onTimers            = { navController.navigate(Screen.ModuleTimers.route) },
                onPerCpu            = { navController.navigate(Screen.ModulePerCpu.route) },
                onModuleExamples     = { navController.navigate(Screen.KernelModuleExamplesHub.route) }
            )
        }
        composable(Screen.SysCalls.route) {
            SysCallsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.Kallsyms.route) {
            KallsymsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.KernelAddingFiles.route) {
            KernelAddingFilesScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.KernelSecurityFeatures.route) {
            SecurityFeaturesScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.KernelNetlink.route) {
            NetlinkScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.UsermodeCommunicatingWithKernel.route) {
            UserModeCommunicatingWithKernelScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.KernelNetworking.route) {
            KernelNetworkingScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.KernelFileAccess.route) {
            KernelFileAccessScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.LinuxDeviceModel.route) {
            LinuxDeviceModelScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.ExportingKernelModuleApi.route) {
            ExportingKernelModuleApiScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.AlternativeModuleComm.route) {
            AlternativeModuleCommScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.NotifierChains.route) {
            NotifierChainsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.KernelErrorInjection.route) {
            ErrorInjectionScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.KernelKprobes.route) {
            KprobesScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.KernelModuleExamplesHub.route) {
            KernelModuleExamplesHubScreen(
                onBack           = { navController.popBackStack() },
                onCharDeviceRust = { navController.navigate(Screen.ExampleCharDeviceRust.route) },
                onCharDeviceRustAlt = { navController.navigate(Screen.ExampleCharDeviceRustAlt.route) },
                onCharDeviceC    = { navController.navigate(Screen.ExampleCharDeviceC.route) },
                onCharDeviceCAlt = { navController.navigate(Screen.ExampleCharDeviceCAlt.route) },
                onRamDrive       = { navController.navigate(Screen.ExampleRamDrive.route) },
                onNetfilterMonitor = { navController.navigate(Screen.ExampleNetfilterMonitor.route) },
                onKthreadIoctl = { navController.navigate(Screen.ExampleKthreadIoctl.route) },
                onTracepoint = { navController.navigate(Screen.ExampleTracepoint.route) },
                onKiocb = { navController.navigate(Screen.ExampleKiocb.route) }
            )
        }
        composable(Screen.ExampleCharDeviceRust.route) {
            ExampleCharDeviceRustScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.ExampleCharDeviceRustAlt.route) {
            ExampleCharDeviceRustAltScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.ExampleCharDeviceC.route) {
            ExampleCharDeviceCScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.ExampleCharDeviceCAlt.route) {
            ExampleCharDeviceCAltScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.ExampleNetfilterMonitor.route) {
            ExampleNetfilterMonitorScreen(
                onBack = { navController.popBackStack() },
                onNetfilterModule = { navController.navigate(Screen.ModuleNetfilter.route) }
            )
        }
        composable(Screen.ExampleTracepoint.route) {
            ExampleTracepointScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.ExampleKiocb.route) {
            ExampleKiocbScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.KernelArchitectures.route) {
            ArchitecturesScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.KernelSourceTree.route) {
            SourceTreeScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.ExampleForkExecve.route) {
            ExampleForkExecveScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.ExampleKthreadIoctl.route) {
            ExampleKthreadIoctlScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.ExampleRamDrive.route) {
            ExampleRamDriveScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.KernelTracepoints.route) {
            TracepointsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.EbpfModifyReturn.route) {
            EbpfModifyReturnScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.EbpfBpftrace.route) {
            BpftraceScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.EbpfPersistency.route) {
            EbpfPersistencyScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.EbpfLsm.route) {
            EbpfLsmScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.EbpfSamplePrograms.route) {
            EbpfSampleProgramsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.EbpfManaging.route) {
            EbpfManagingScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.EbpfAboutCilium.route) {
            AboutCiliumScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.EbpfBpftraceScriptSyntax.route) {
            BpftraceScriptSyntaxScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.Licensing.route) {
            LicensingScreen(onBack = { navController.popBackStack() })
        }
    }
}
