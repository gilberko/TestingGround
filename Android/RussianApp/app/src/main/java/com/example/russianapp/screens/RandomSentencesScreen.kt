package com.example.russianapp.screens

import android.content.Context
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.russianapp.R
import com.example.russianapp.data.DeckPosition
import com.example.russianapp.data.RandomSentence
import com.example.russianapp.data.RandomSentencesFile
import com.example.russianapp.data.SENTENCE_LEVELS
import com.example.russianapp.data.withLevels
import com.google.gson.Gson
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlin.random.Random

private fun loadSentences(context: Context): List<RandomSentence> =
    context.resources.openRawResource(R.raw.random_sentences)
        .bufferedReader(Charsets.UTF_8)
        .use { Gson().fromJson(it, RandomSentencesFile::class.java).sentences }

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RandomSentencesScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    val sentences by produceState<List<RandomSentence>?>(initialValue = null) {
        value = withContext(Dispatchers.IO) { loadSentences(context) }
    }

    var seed by rememberSaveable { mutableLongStateOf(Random.nextLong()) }
    var position by rememberSaveable { mutableIntStateOf(0) }
    var showExplanation by rememberSaveable { mutableStateOf(false) }
    var selectedLevels by rememberSaveable { mutableStateOf(emptyList<String>()) }
    var choosingLevels by rememberSaveable { mutableStateOf(true) }

    // From a sentence, every kind of Back returns to the level selection.
    val goBack = { if (choosingLevels) onBack() else choosingLevels = true }
    BackHandler(enabled = !choosingLevels) { choosingLevels = true }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Random Sentences") },
                navigationIcon = {
                    IconButton(onClick = goBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            val all = sentences
            if (all == null) {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            } else if (choosingLevels) {
                LevelSelection(
                    counts = remember(all) { all.groupingBy { it.level }.eachCount() },
                    selected = selectedLevels,
                    onToggle = { level ->
                        selectedLevels =
                            if (level in selectedLevels) selectedLevels - level else selectedLevels + level
                    },
                    onContinue = {
                        seed = Random.nextLong()
                        position = 0
                        showExplanation = false
                        choosingLevels = false
                    },
                    onBack = onBack
                )
            } else {
                val loaded = remember(all, selectedLevels) { all.withLevels(selectedLevels) }
                val deck = DeckPosition(seed, position)
                val sentence = remember(loaded, deck) { loaded[deck.currentIndex(loaded.size)] }
                val scrollState = rememberScrollState()
                LaunchedEffect(sentence.id) { scrollState.scrollTo(0) }

                Column(modifier = Modifier.fillMaxSize()) {
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth()
                            .verticalScroll(scrollState)
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Text(
                            text = "Level ${sentence.level}",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.fillMaxWidth()
                        )
                        SelectionContainer {
                            Text(
                                text = sentence.russian,
                                style = MaterialTheme.typography.headlineSmall,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 24.dp)
                            )
                        }
                        if (showExplanation) {
                            SentenceExplanation(sentence)
                        }
                    }
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 8.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        // Pressing this again while the explanation is visible changes nothing.
                        Button(
                            onClick = { showExplanation = true },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Show Explanation")
                        }
                        Button(
                            onClick = {
                                val next = deck.next(loaded.size)
                                showExplanation = false
                                seed = next.seed
                                position = next.position
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Another Sentence")
                        }
                        OutlinedButton(onClick = goBack, modifier = Modifier.fillMaxWidth()) {
                            Text("Back")
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun LevelSelection(
    counts: Map<String, Int>,
    selected: List<String>,
    onToggle: (String) -> Unit,
    onContinue: () -> Unit,
    onBack: () -> Unit
) {
    Column(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = "Choose the levels",
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Select at least one level. Sentences will come only from the levels you select.",
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            SENTENCE_LEVELS.forEach { level ->
                val checked = level in selected
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .toggleable(
                            value = checked,
                            role = Role.Checkbox,
                            onValueChange = { onToggle(level) }
                        )
                        .padding(vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // The whole row handles the tap.
                    Checkbox(checked = checked, onCheckedChange = null)
                    Text(
                        text = level,
                        style = MaterialTheme.typography.titleLarge,
                        modifier = Modifier.weight(1f)
                    )
                    Text(
                        text = "${counts[level] ?: 0} sentences",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Button(
                onClick = onContinue,
                enabled = selected.isNotEmpty(),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Continue")
            }
            OutlinedButton(onClick = onBack, modifier = Modifier.fillMaxWidth()) {
                Text("Back")
            }
        }
    }
}

@Composable
private fun SentenceExplanation(sentence: RandomSentence) {
    Card(modifier = Modifier.fillMaxWidth()) {
        SelectionContainer {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                ExplanationSection("Meaning", listOf(sentence.english))
                ExplanationSection("Verbs and tenses", sentence.verbs)
                ExplanationSection("Nouns", sentence.nouns.ifEmpty { listOf("None in this sentence.") })
                ExplanationSection("Adjectives", sentence.adjectives.ifEmpty { listOf("None in this sentence.") })
                ExplanationSection("Adverbs", sentence.adverbs.ifEmpty { listOf("None in this sentence.") })
                ExplanationSection("Prepositions", sentence.prepositions.ifEmpty { listOf("None in this sentence.") })
                ExplanationSection("Conjunctions", sentence.conjunctions.ifEmpty { listOf("None in this sentence.") })
                if (sentence.note.isNotBlank()) {
                    ExplanationSection("Good to know", listOf(sentence.note))
                }
            }
        }
    }
}

@Composable
private fun ExplanationSection(title: String, lines: List<String>) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Bold
        )
        lines.forEach { line ->
            Text(text = line, style = MaterialTheme.typography.bodyLarge)
        }
    }
}
