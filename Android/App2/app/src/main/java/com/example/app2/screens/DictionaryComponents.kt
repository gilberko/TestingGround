package com.example.app2.screens

import androidx.compose.foundation.interaction.collectIsDraggedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.PrimaryScrollableTabRow
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

/**
 * Shared Simple Dictionary look (the Clothes / Sports design):
 * one ElevatedCard per category, bold title + divider, Portuguese italic on the left,
 * English on the right, an optional tertiary note under the row.
 */
data class DictWord(
    val pt: String,
    val en: String,
    val note: String = "",
    val gender: String = ""
)

data class DictCategory(
    val title: String,
    val entries: List<DictWord>,
    val headerNote: String = "",
    val stacked: Boolean = false
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DictScreenScaffold(
    title: String,
    onBack: () -> Unit,
    content: LazyListScope.() -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(title) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            content = content
        )
    }
}

/** One tab of [TabbedDictScaffold]; [content] is laid out as a single spaced section. */
class DictTab(val label: String, val content: @Composable () -> Unit)

/** One long scrolling page with a pinned tab row: tapping a tab jumps to its section, scrolling updates the tab. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TabbedDictScaffold(title: String, onBack: () -> Unit, tabs: List<DictTab>) {
    val listState = rememberLazyListState()
    val scope = rememberCoroutineScope()
    val dragged by listState.interactionSource.collectIsDraggedAsState()
    // A short section near the end cannot reach the top, so a tapped tab stays selected until the next drag
    var tapped by rememberSaveable { mutableStateOf<Int?>(null) }
    LaunchedEffect(dragged) { if (dragged) tapped = null }
    val scrolledTo by remember(tabs.size) {
        derivedStateOf {
            val atEnd = listState.canScrollBackward && !listState.canScrollForward
            if (atEnd) tabs.lastIndex else listState.firstVisibleItemIndex
        }
    }
    val selected = tapped ?: scrolledTo

    Scaffold(
        topBar = {
            Column {
                TopAppBar(
                    title = { Text(title) },
                    navigationIcon = {
                        IconButton(onClick = onBack) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                        }
                    }
                )
                PrimaryScrollableTabRow(selectedTabIndex = selected, edgePadding = 8.dp) {
                    tabs.forEachIndexed { index, tab ->
                        Tab(
                            selected = index == selected,
                            onClick = {
                                tapped = index
                                scope.launch { listState.animateScrollToItem(index) }
                            },
                            text = { Text(tab.label) }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            itemsIndexed(tabs) { _, tab ->
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) { tab.content() }
            }
        }
    }
}

@Composable
fun DictCardShell(
    title: String,
    headerNote: String = "",
    content: @Composable () -> Unit
) {
    ElevatedCard(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            if (headerNote.isNotEmpty()) {
                Text(
                    text = headerNote,
                    style = MaterialTheme.typography.bodySmall,
                    fontStyle = FontStyle.Italic,
                    color = MaterialTheme.colorScheme.tertiary
                )
            }
            HorizontalDivider(modifier = Modifier.padding(bottom = 4.dp))
            content()
        }
    }
}

@Composable
fun DictCategoryCard(
    title: String,
    entries: List<DictWord>,
    headerNote: String = "",
    stacked: Boolean = false
) {
    DictCardShell(title = title, headerNote = headerNote) {
        entries.forEach { DictWordRow(it, stacked) }
    }
}

@Composable
fun DictCategoryCard(category: DictCategory) {
    DictCategoryCard(category.title, category.entries, category.headerNote, category.stacked)
}

@Composable
fun DictWordRow(entry: DictWord, stacked: Boolean = false) {
    val ptText = if (entry.gender.isNotEmpty()) "${entry.pt} ${entry.gender}" else entry.pt
    Column(modifier = Modifier.fillMaxWidth()) {
        if (stacked) {
            Text(
                text = ptText,
                style = MaterialTheme.typography.bodyMedium,
                fontStyle = FontStyle.Italic,
                modifier = Modifier.fillMaxWidth()
            )
            Text(
                text = entry.en,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.fillMaxWidth()
            )
        } else {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = ptText,
                    style = MaterialTheme.typography.bodyMedium,
                    fontStyle = FontStyle.Italic,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    text = entry.en,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.weight(1f)
                )
            }
        }
        if (entry.note.isNotEmpty()) {
            Text(
                text = entry.note,
                style = MaterialTheme.typography.bodySmall,
                fontStyle = FontStyle.Italic,
                color = MaterialTheme.colorScheme.tertiary
            )
        }
    }
}

/** A Portuguese example sentence (italic) with its English translation underneath. */
@Composable
fun DictExample(pt: String, en: String) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = "• $pt",
            style = MaterialTheme.typography.bodySmall,
            fontStyle = FontStyle.Italic
        )
        Text(
            text = "   $en",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
