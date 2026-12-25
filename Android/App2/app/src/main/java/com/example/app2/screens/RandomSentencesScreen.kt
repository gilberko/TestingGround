package com.example.app2.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.app2.data.model.ExplainedSentence
import com.example.app2.data.model.ExplainedWord
import com.example.app2.quiz.RandomSentenceViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RandomSentencesScreen(
    onBack: () -> Unit,
    viewModel: RandomSentenceViewModel = viewModel()
) {
    val deck by viewModel.deck.collectAsState()
    val sentence = deck?.current
    val scrollState = rememberScrollState()
    LaunchedEffect(sentence) { scrollState.scrollTo(0) }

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
        },
        bottomBar = {
            Surface {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    SentenceButton("Another\nSentence", sentence != null, viewModel::another, Modifier.weight(1f))
                    SentenceButton("Show\nExplanation", sentence != null, viewModel::showExplanation, Modifier.weight(1f))
                }
            }
        }
    ) { innerPadding ->
        if (sentence != null) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .verticalScroll(scrollState)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                ElevatedCard(modifier = Modifier.fillMaxWidth()) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = "Level ${sentence.level}",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.tertiary
                        )
                        Text(
                            text = sentence.pt,
                            style = MaterialTheme.typography.headlineSmall,
                            textAlign = TextAlign.Center
                        )
                    }
                }
                if (deck?.explanationShown == true) SentenceExplanation(sentence)
            }
        }
    }
}

@Composable
private fun SentenceButton(label: String, enabled: Boolean, onClick: () -> Unit, modifier: Modifier) {
    Button(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier,
        colors = ButtonDefaults.buttonColors(containerColor = Color.Black, contentColor = Color.White)
    ) {
        Text(label, textAlign = TextAlign.Center)
    }
}

@Composable
private fun SentenceExplanation(sentence: ExplainedSentence) {
    DictCardShell(title = "Meaning") {
        Text(sentence.en, style = MaterialTheme.typography.bodyLarge)
    }
    if (sentence.verbs.isNotEmpty()) {
        DictCardShell(title = "Verbs and Tenses") {
            sentence.verbs.forEach {
                ExplanationRow(it.form, " (${it.infinitive})", it.why, it.tense)
            }
        }
    }
    ExplainedWordsCard("Prepositions", sentence.prepositions)
    ExplainedWordsCard("Conjunctions", sentence.conjunctions)
    if (sentence.note.isNotEmpty()) {
        DictCardShell(title = "Note") {
            Text(sentence.note, style = MaterialTheme.typography.bodyMedium)
        }
    }
}

@Composable
private fun ExplainedWordsCard(title: String, words: List<ExplainedWord>) {
    if (words.isEmpty()) return
    DictCardShell(title = title) {
        words.forEach {
            ExplanationRow(it.form, if (it.from.isEmpty()) "" else " = ${it.from}", it.why)
        }
    }
}

@Composable
private fun ExplanationRow(form: String, detail: String, why: String, tense: String = "") {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = buildAnnotatedString {
                withStyle(SpanStyle(fontWeight = FontWeight.Bold)) { append(form) }
                append(detail)
            },
            style = MaterialTheme.typography.bodyLarge
        )
        if (tense.isNotEmpty()) {
            Text(
                text = tense,
                style = MaterialTheme.typography.bodyMedium,
                fontStyle = FontStyle.Italic,
                color = MaterialTheme.colorScheme.tertiary
            )
        }
        Text(
            text = why,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
