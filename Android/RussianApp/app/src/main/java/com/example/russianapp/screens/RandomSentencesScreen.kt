package com.example.russianapp.screens

import android.content.Context
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Card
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.russianapp.R
import com.example.russianapp.data.DeckPosition
import com.example.russianapp.data.RandomSentence
import com.example.russianapp.data.RandomSentencesFile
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

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Random Sentences") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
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
            val loaded = sentences
            if (loaded == null) {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            } else {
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
                        OutlinedButton(onClick = onBack, modifier = Modifier.fillMaxWidth()) {
                            Text("Back")
                        }
                    }
                }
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
                ExplanationSection("Prepositions", sentence.prepositions.ifEmpty { listOf("None in this sentence.") })
                ExplanationSection("Conjunctions", sentence.conjunctions.ifEmpty { listOf("None in this sentence.") })
                if (sentence.note.isNotBlank()) {
                    ExplanationSection("Good to know", listOf(sentence.note))
                }
                ExplanationSection("Level", listOf(sentence.level))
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
