package com.example.frenchproject.screens.learning

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.frenchproject.ui.theme.FrenchBlue
import com.example.frenchproject.ui.theme.FrenchNavy

internal data class PhraseEntry(
    val french: String,
    val english: String,
    val examples: List<Pair<String, String>> = emptyList(),
    val note: String = ""
)

internal data class PhraseSection(val title: String, val entries: List<PhraseEntry>, val intro: String = "")

/** A plain, continuous list: the French and its meaning in bold, examples in normal weight. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun PhraseListScreen(title: String, intro: String, sections: List<PhraseSection>, onBack: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(title, color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = FrenchBlue)
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(innerPadding).padding(horizontal = 16.dp),
            contentPadding = PaddingValues(top = 8.dp, bottom = 24.dp)
        ) {
            item {
                Text(intro, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(vertical = 8.dp))
            }
            sections.forEach { section ->
                item {
                    Column(Modifier.fillMaxWidth().padding(top = 16.dp)) {
                        Text(section.title, fontSize = 19.sp, fontWeight = FontWeight.Bold, color = FrenchBlue)
                        HorizontalDivider(thickness = 2.dp, color = FrenchBlue, modifier = Modifier.padding(top = 4.dp))
                        if (section.intro.isNotEmpty()) {
                            Text(
                                section.intro,
                                fontSize = 14.sp,
                                lineHeight = 20.sp,
                                color = FrenchNavy,
                                modifier = Modifier.padding(top = 8.dp, bottom = 4.dp)
                            )
                        }
                    }
                }
                items(section.entries) { PhraseRow(it) }
            }
        }
    }
}

@Composable
private fun PhraseRow(entry: PhraseEntry) {
    Column(Modifier.fillMaxWidth()) {
        Text(
            buildAnnotatedString {
                withStyle(SpanStyle(color = FrenchBlue)) { append(entry.french) }
                append(" — ${entry.english}")
            },
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp,
            color = FrenchNavy,
            modifier = Modifier.padding(top = 8.dp)
        )
        if (entry.note.isNotEmpty()) {
            Text(entry.note, fontSize = 13.sp, lineHeight = 18.sp, color = Color.DarkGray)
        }
        entry.examples.forEach { (french, english) ->
            Text("$french — $english", fontSize = 14.sp, lineHeight = 20.sp, color = FrenchNavy)
        }
        HorizontalDivider(color = FrenchBlue.copy(alpha = 0.15f), modifier = Modifier.padding(top = 8.dp))
    }
}
