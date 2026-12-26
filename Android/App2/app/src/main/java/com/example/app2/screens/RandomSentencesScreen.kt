package com.example.app2.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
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
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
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
import com.example.app2.quiz.SentenceDeck

@Composable
fun RandomSentencesScreen(
    onBack: () -> Unit,
    viewModel: RandomSentenceViewModel = viewModel()
) {
    val deck by viewModel.deck.collectAsState()
    BackHandler(enabled = deck != null) { viewModel.chooseLevels() }

    val shownDeck = deck
    if (shownDeck == null) {
        LevelSelection(viewModel, onBack)
    } else {
        SentenceView(shownDeck, viewModel, onBack = viewModel::chooseLevels)
    }
}

private val levelNames = mapOf(
    "A1" to "Beginner",
    "A2" to "Elementary",
    "B1" to "Intermediate",
    "B2" to "Upper intermediate",
    "C1" to "Advanced"
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun LevelSelection(viewModel: RandomSentenceViewModel, onBack: () -> Unit) {
    val levels by viewModel.levels.collectAsState()
    val sentences by viewModel.sentences.collectAsState()
    val counts = remember(sentences) { sentences.groupingBy { it.level }.eachCount() }

    Scaffold(
        topBar = { SentencesTopBar(onBack) },
        bottomBar = {
            BottomButtons {
                SentenceButton(
                    "Start",
                    levels.isNotEmpty() && sentences.isNotEmpty(),
                    viewModel::start,
                    Modifier.weight(1f)
                )
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text("Choose your levels", style = MaterialTheme.typography.headlineSmall)
            Text(
                text = "Select at least one. The sentences come only from the levels you select.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            ElevatedCard(modifier = Modifier.fillMaxWidth()) {
                SentenceDeck.LEVELS.forEach { level ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .toggleable(
                                value = level in levels,
                                role = Role.Checkbox,
                                onValueChange = { viewModel.toggleLevel(level) }
                            )
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Checkbox(checked = level in levels, onCheckedChange = null)
                        Text(
                            text = "$level: ${levelNames.getValue(level)}",
                            style = MaterialTheme.typography.bodyLarge,
                            modifier = Modifier.weight(1f)
                        )
                        counts[level]?.let {
                            Text(
                                text = "$it sentences",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SentencesTopBar(onBack: () -> Unit) {
    TopAppBar(
        title = { Text("Random Sentences") },
        navigationIcon = {
            IconButton(onClick = onBack) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
            }
        }
    )
}

@Composable
private fun BottomButtons(buttons: @Composable RowScope.() -> Unit) {
    Surface {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            content = buttons
        )
    }
}

@Composable
private fun SentenceView(deck: SentenceDeck, viewModel: RandomSentenceViewModel, onBack: () -> Unit) {
    val sentence = deck.current
    val scrollState = rememberScrollState()
    LaunchedEffect(sentence) { scrollState.scrollTo(0) }

    Scaffold(
        topBar = { SentencesTopBar(onBack) },
        bottomBar = {
            BottomButtons {
                SentenceButton("Another\nSentence", sentence != null, viewModel::another, Modifier.weight(1f))
                SentenceButton("Show\nExplanation", sentence != null, viewModel::showExplanation, Modifier.weight(1f))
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
                if (deck.explanationShown) SentenceExplanation(sentence)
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

/** What each adverb type in sentences.json does in the sentence. */
internal val adverbExplanations = mapOf(
    "time" to "Adverb of time: says when.",
    "frequency" to "Adverb of frequency: says how often.",
    "place" to "Adverb of place: says where.",
    "manner" to "Adverb of manner: says how.",
    "degree" to "Adverb of degree: says how much or to what extent.",
    "order" to "Adverb of order: says in what position.",
    "negation" to "Adverb of negation: makes the sentence negative.",
    "affirmation" to "Adverb of affirmation: confirms.",
    "doubt" to "Adverb of doubt: shows that the speaker is not certain.",
    "question" to "Question adverb: asks for information.",
    "focus" to "Focus adverb: draws attention to one part of the sentence.",
    "emphasis" to "Used for emphasis.",
    "attitude" to "Shows the speaker's attitude or expectation.",
    "linking" to "Linking expression: connects two parts of what is said.",
    "wish" to "Exclamation that expresses a wish. It is followed by the subjunctive.",
    "politeness" to "Polite expression used with requests."
)

/** What each conjunction type in sentences.json does in the sentence. */
internal val conjunctionTypes = mapOf(
    "addition" to "Addition: joins words or sentences",
    "alternative" to "Alternative: gives options",
    "contrast" to "Contrast: sets two ideas against each other",
    "result" to "Result: introduces a consequence",
    "reason" to "Reason: says why",
    "time" to "Time: says when",
    "condition" to "Condition: says what it depends on",
    "concession" to "Concession: although, even if, no matter",
    "purpose" to "Purpose: says what for",
    "manner" to "Manner: says how or in what role",
    "comparison" to "Comparison: compares two things",
    "proportion" to "Proportion: one thing changes with another",
    "content" to "Introduces a that-clause: what is said, thought or wanted",
    "question" to "Introduces an indirect question",
    "order" to "Introduces an order or a wish",
    "emphasis" to "Emphasis: highlights part of the sentence",
    "negative" to "Negative word: here it works like an adverb",
    "fixed" to "Part of a fixed phrase"
)

@Composable
private fun SentenceExplanation(sentence: ExplainedSentence) {
    DictCardShell(title = "Meaning") {
        Text(sentence.en, style = MaterialTheme.typography.bodyLarge)
    }
    if (sentence.verbs.isNotEmpty()) {
        DictCardShell(title = "Verbs and Tenses") {
            sentence.verbs.forEach {
                ExplanationRow(it.form, " (${it.infinitive} = ${it.meaning})", it.why, it.tense)
            }
        }
    }
    if (sentence.nouns.isNotEmpty()) {
        DictCardShell(title = "Nouns") {
            sentence.nouns.forEach {
                ExplanationRow(it.form, " = ${it.meaning}", "Singular: ${it.singular} (${it.gender})")
            }
        }
    }
    if (sentence.adjectives.isNotEmpty()) {
        DictCardShell(title = "Adjectives") {
            sentence.adjectives.forEach {
                ExplanationRow(it.form, " = ${it.meaning}", it.why, "Masculine singular: ${it.masculine}")
            }
        }
    }
    if (sentence.adverbs.isNotEmpty()) {
        DictCardShell(title = "Adverbs") {
            sentence.adverbs.forEach {
                ExplanationRow(it.form, " = ${it.meaning}", adverbExplanations.getValue(it.type))
            }
        }
    }
    ExplainedWordsCard("Prepositions", sentence.prepositions)
    if (sentence.conjunctions.isNotEmpty()) {
        DictCardShell(title = "Conjunctions") {
            sentence.conjunctions.forEach {
                ExplanationRow(it.form, " = ${it.meaning}", it.why, conjunctionTypes.getValue(it.type))
            }
        }
    }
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
