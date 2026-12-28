package com.example.developmentapp.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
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
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StlHubScreen(
    onBack: () -> Unit,
    onStlContainers: () -> Unit,
    onAsyncPromiseFuture: () -> Unit,
    onLambdasThreading: () -> Unit,
    onAtomicMemoryBarriers: () -> Unit,
    onChrono: () -> Unit,
    onFilesystem: () -> Unit,
    onMemoryStrings: () -> Unit,
    onAlgorithms: () -> Unit,
    onOptional: () -> Unit,
    onBinding: () -> Unit,
    onConcepts: () -> Unit,
    onAsserts: () -> Unit,
    onAceBoost: () -> Unit
) {
    HubBackground {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text       = "Advanced Features",
                        color      = Color(0xFF00FF41),
                        fontFamily = FontFamily.Monospace,
                        fontSize   = 16.sp
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector        = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint               = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Black)
            )
        },
        containerColor = Color.Transparent
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(24.dp))
            StlButtonRow("STL Containers", onStlContainers, "Async, Promise and Future", onAsyncPromiseFuture)
            Spacer(Modifier.height(12.dp))
            StlButtonRow("Lambdas & STL Threading", onLambdasThreading, "Atomic and Memory Barriers", onAtomicMemoryBarriers)
            Spacer(Modifier.height(12.dp))
            StlButtonRow("STL Chrono", onChrono, "STL Filesystem", onFilesystem)
            Spacer(Modifier.height(12.dp))
            StlButtonRow("Memory and Strings", onMemoryStrings, "Algorithms", onAlgorithms)
            Spacer(Modifier.height(12.dp))
            StlButtonRow("STL Optional", onOptional, "Binding", onBinding)
            Spacer(Modifier.height(12.dp))
            StlButtonRow("Concepts", onConcepts, "Asserts and Static Asserts", onAsserts)
            Spacer(Modifier.height(12.dp))
            StlSingleButton("ACE and Boost", onAceBoost)
            Spacer(Modifier.height(24.dp))
        }
    }
    }
}

@Composable
private fun StlButtonRow(
    label1: String, onClick1: () -> Unit,
    label2: String, onClick2: () -> Unit
) {
    Row(
        modifier              = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        StlHubButton(label1, onClick1, Modifier.weight(1f))
        StlHubButton(label2, onClick2, Modifier.weight(1f))
    }
}

@Composable
private fun StlSingleButton(label: String, onClick: () -> Unit) {
    StlHubButton(label, onClick, Modifier.fillMaxWidth())
}

@Composable
private fun StlHubButton(label: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    OutlinedButton(
        onClick  = onClick,
        modifier = modifier.height(52.dp),
        border = BorderStroke(1.dp, Color(0xFF00FF41)),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = Color.Black,
            contentColor   = Color(0xFF00FF41)
        )
    ) {
        Text(
            text       = label,
            fontFamily = FontFamily.Monospace,
            fontWeight = FontWeight.Medium,
            color      = Color(0xFF00FF41),
            textAlign  = TextAlign.Center,
            fontSize   = 11.sp
        )
    }
}
