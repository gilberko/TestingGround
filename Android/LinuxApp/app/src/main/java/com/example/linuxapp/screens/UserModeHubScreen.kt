package com.example.linuxapp.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import com.example.linuxapp.R
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserModeHubScreen(
    onBack: () -> Unit,
    onProcesses: () -> Unit,
    onForkClone: () -> Unit,
    onSync: () -> Unit,
    onNetworking: () -> Unit,
    onThreads: () -> Unit,
    onFiles: () -> Unit,
    onSignals: () -> Unit,
    onIpc: () -> Unit,
    onDebugging: () -> Unit,
    onSharedObjects: () -> Unit,
    onAsyncOperations: () -> Unit,
    onGraphicalInterface: () -> Unit,
    onInlineAssembly: () -> Unit,
    onFanotify: () -> Unit,
    onCommunicatingWithKernel: () -> Unit,
    onMemAlloc: () -> Unit,
    onMemAlloc2: () -> Unit,
    onGlibc: () -> Unit,
    onCodeExamples: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {},
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Black)
            )
        },
        containerColor = Color.Transparent
    ) { innerPadding ->
        Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(id = R.drawable.linux_hub_background),
            contentDescription = null,
            contentScale = ContentScale.FillWidth,
            modifier = Modifier.fillMaxSize()
        )
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                UserModeButton(label = "Processes", modifier = Modifier.weight(1f), onClick = onProcesses)
                UserModeButton(label = "Threads", modifier = Modifier.weight(1f), onClick = onThreads)
            }
            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                UserModeButton(label = "fork() and\nclone()", modifier = Modifier.weight(1f), onClick = onForkClone)
                UserModeButton(label = "Files", modifier = Modifier.weight(1f), onClick = onFiles)
            }
            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                UserModeButton(label = "Synchronization", modifier = Modifier.weight(1f), onClick = onSync)
                UserModeButton(label = "Networking", modifier = Modifier.weight(1f), onClick = onNetworking)
            }
            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                UserModeButton(label = "Signal Handlers", modifier = Modifier.weight(1f), onClick = onSignals)
                UserModeButton(label = "IPC", modifier = Modifier.weight(1f), onClick = onIpc)
            }
            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                UserModeButton(label = "Debugging", modifier = Modifier.weight(1f), onClick = onDebugging)
                UserModeButton(label = "Shared Objects", modifier = Modifier.weight(1f), onClick = onSharedObjects)
            }
            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                UserModeButton(label = "Async Operations", modifier = Modifier.weight(1f), onClick = onAsyncOperations)
                UserModeButton(label = "Graphical\nInterface", modifier = Modifier.weight(1f), onClick = onGraphicalInterface)
            }
            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                UserModeButton(label = "Inline\nAssembly", modifier = Modifier.weight(1f), onClick = onInlineAssembly)
                UserModeButton(label = "fanotify /\ninotify", modifier = Modifier.weight(1f), onClick = onFanotify)
            }
            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                UserModeButton(label = "Communicating\nWith Kernel", modifier = Modifier.weight(1f), onClick = onCommunicatingWithKernel)
                UserModeButton(label = "Memory\nAllocation", modifier = Modifier.weight(1f), onClick = onMemAlloc)
            }
            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                UserModeButton(label = "Memory\nAllocation 2", modifier = Modifier.weight(1f), onClick = onMemAlloc2)
                UserModeButton(label = "glibc", modifier = Modifier.weight(1f), onClick = onGlibc)
            }
            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                UserModeButton(label = "Code\nExamples", modifier = Modifier.weight(1f), onClick = onCodeExamples)
            }
            Spacer(modifier = Modifier.height(16.dp))
        }
        }
    }
}

@Composable
private fun UserModeButton(label: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier.heightIn(min = 52.dp),
        border = BorderStroke(1.dp, Color(0xFF00FF41)),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = Color.Black,
            contentColor = Color.White
        )
    ) {
        Text(
            text = label,
            fontFamily = FontFamily.Monospace,
            fontWeight = FontWeight.Medium,
            textAlign = TextAlign.Center
        )
    }
}
