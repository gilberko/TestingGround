package com.example.linuxapp.screens.kernel

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.PrimaryScrollableTabRow
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SectionCard(title: String, content: @Composable ColumnScope.() -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1A1A1A)),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = title,
                color = Color(0xFF00FF41),
                fontFamily = FontFamily.Monospace,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp
            )
            HorizontalDivider(
                modifier = Modifier.padding(vertical = 8.dp),
                color = Color(0xFF00FF41).copy(alpha = 0.4f)
            )
            content()
        }
    }
}

@Composable
fun BodyText(text: String) {
    Text(
        text = text,
        color = Color(0xFFE0E0E0),
        fontFamily = FontFamily.SansSerif,
        fontSize = 13.sp,
        lineHeight = 20.sp
    )
}

@Composable
fun CodeBlock(code: String) {
    Spacer(modifier = Modifier.height(6.dp))
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFF0D0D0D), shape = RoundedCornerShape(4.dp))
            .padding(10.dp)
    ) {
        Text(
            text = code,
            color = Color(0xFF00FF41),
            fontFamily = FontFamily.Monospace,
            fontSize = 11.sp,
            lineHeight = 17.sp
        )
    }
    Spacer(modifier = Modifier.height(6.dp))
}

/** A button that opens another screen of the app. */
@Composable
fun RelatedScreenButton(label: String, onClick: () -> Unit) {
    OutlinedButton(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        border = BorderStroke(1.dp, Color(0xFF00FF41)),
        colors = ButtonDefaults.outlinedButtonColors(containerColor = Color.Black, contentColor = Color.White)
    ) {
        Text(label, fontFamily = FontFamily.Monospace, textAlign = TextAlign.Center)
    }
}

/** A card with buttons to related screens: each link is a label and what it opens. */
@Composable
fun RelatedScreensCard(vararg links: Pair<String, () -> Unit>) {
    SectionCard(title = "Related Screens") {
        links.forEach { (label, onClick) -> RelatedScreenButton(label, onClick) }
    }
}

/** One tab of a [TabbedSectionScreen]. */
class SectionTab(val title: String, val content: LazyListScope.() -> Unit)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SectionTabRow(titles: List<String>, selected: Int, onSelect: (Int) -> Unit) {
    PrimaryScrollableTabRow(
        selectedTabIndex = selected,
        containerColor = Color.Black,
        contentColor = Color(0xFF00FF41),
        edgePadding = 8.dp
    ) {
        titles.forEachIndexed { index, title ->
            Tab(
                selected = index == selected,
                onClick = { onSelect(index) },
                selectedContentColor = Color(0xFF00FF41),
                unselectedContentColor = Color(0xFFB0B0B0),
                text = {
                    Text(
                        text = title,
                        fontFamily = FontFamily.Monospace,
                        fontWeight = if (index == selected) FontWeight.Bold else FontWeight.Normal,
                        fontSize = 13.sp,
                        maxLines = 1
                    )
                }
            )
        }
    }
}

/** A long screen split into tabs. Each tab shows only its own cards and opens at the top. [initialTab] is shown first. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TabbedSectionScreen(title: String, onBack: () -> Unit, tabs: List<SectionTab>, initialTab: Int = 0) {
    var selected by rememberSaveable { mutableIntStateOf(initialTab.coerceIn(tabs.indices)) }
    val listState = rememberSaveable(selected, saver = LazyListState.Saver) { LazyListState() }
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        title,
                        color = Color(0xFF00FF41),
                        fontFamily = FontFamily.Monospace,
                        fontSize = 16.sp
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Black)
            )
        },
        containerColor = Color.Black
    ) { innerPadding ->
        Column(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
            SectionTabRow(titles = tabs.map { it.title }, selected = selected, onSelect = { selected = it })
            LazyColumn(
                state = listState,
                modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp),
                contentPadding = PaddingValues(top = 8.dp, bottom = 32.dp),
                content = tabs[selected].content
            )
        }
    }
}
