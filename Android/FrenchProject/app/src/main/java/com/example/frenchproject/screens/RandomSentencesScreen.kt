package com.example.frenchproject.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.frenchproject.data.ExplainedSentence
import com.example.frenchproject.data.SentenceWord
import com.example.frenchproject.data.parseExplainedSentences
import com.example.frenchproject.data.sentenceIndexAt
import com.example.frenchproject.data.sentenceLevels
import com.example.frenchproject.ui.theme.FrenchBlue
import com.example.frenchproject.ui.theme.FrenchLight
import com.example.frenchproject.ui.theme.FrenchNavy
import kotlin.random.Random

private val levelNames = mapOf(
    "A1" to "Beginner", "A2" to "Elementary", "B1" to "Intermediate",
    "B2" to "Upper intermediate", "C1" to "Advanced"
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RandomSentencesScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    val sentences = remember {
        parseExplainedSentences(
            context.assets.open("random_sentences.txt").bufferedReader().use { it.readText() }
        )
    }
    // Chosen levels as a comma-separated string, so that it survives rotation
    var chosen by rememberSaveable { mutableStateOf("") }
    var started by rememberSaveable { mutableStateOf(false) }
    var seed by rememberSaveable { mutableLongStateOf(0L) }
    var position by rememberSaveable { mutableIntStateOf(0) }
    var explained by rememberSaveable { mutableStateOf(false) }

    val levels = chosen.split(",").filter { it.isNotEmpty() }.toSet()
    val goBack = { if (started) started = false else onBack() }
    BackHandler(enabled = started) { started = false }

    Scaffold(
        containerColor = FrenchLight,
        topBar = {
            TopAppBar(
                title = { Text("Random Sentences", color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = goBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = FrenchBlue)
            )
        }
    ) { innerPadding ->
        val modifier = Modifier.fillMaxSize().padding(innerPadding)
        if (!started) {
            SentenceLevelPicker(
                modifier = modifier,
                sentences = sentences,
                levels = levels,
                onToggle = { level ->
                    chosen = (if (level in levels) levels - level else levels + level).joinToString(",")
                },
                onContinue = {
                    seed = Random.nextLong()
                    position = 0
                    explained = false
                    started = true
                }
            )
        } else {
            val index = remember(chosen, seed, position) { sentenceIndexAt(sentences, levels, seed, position) }
            // A new key per sentence starts each one scrolled to the top
            key(position) {
                SentenceView(
                    modifier = modifier,
                    sentence = sentences[index],
                    explained = explained,
                    onExplain = { explained = true },
                    onNext = { explained = false; position++ }
                )
            }
        }
    }
}

@Composable
private fun SentenceLevelPicker(
    modifier: Modifier,
    sentences: List<ExplainedSentence>,
    levels: Set<String>,
    onToggle: (String) -> Unit,
    onContinue: () -> Unit
) {
    Column(modifier.verticalScroll(rememberScrollState()).padding(horizontal = 20.dp, vertical = 16.dp)) {
        Text("Choose your levels", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = FrenchBlue)
        Text("Select at least one.", fontSize = 14.sp, color = Color.DarkGray)
        Spacer(Modifier.height(8.dp))
        sentenceLevels.forEach { level ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp)
                    .toggleable(value = level in levels, role = Role.Checkbox) { onToggle(level) }
            ) {
                Checkbox(
                    checked = level in levels,
                    onCheckedChange = null,
                    colors = CheckboxDefaults.colors(checkedColor = FrenchBlue),
                    modifier = Modifier.padding(horizontal = 12.dp)
                )
                Text(
                    "$level – ${levelNames[level]} (${sentences.count { it.level == level }} sentences)",
                    fontSize = 16.sp
                )
            }
        }
        Spacer(Modifier.height(16.dp))
        SentenceButton("Continue", enabled = levels.isNotEmpty(), modifier = Modifier.fillMaxWidth(), onClick = onContinue)
        Spacer(Modifier.height(16.dp))
        Text(
            "French has no neuter: every noun is either masculine or feminine.",
            fontSize = 13.sp,
            color = Color.DarkGray
        )
    }
}

@Composable
private fun SentenceView(
    modifier: Modifier,
    sentence: ExplainedSentence,
    explained: Boolean,
    onExplain: () -> Unit,
    onNext: () -> Unit
) {
    Column(modifier) {
        Column(
            Modifier
                .weight(1f)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 16.dp)
        ) {
            Text("Level ${sentence.level}", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color.DarkGray)
            Spacer(Modifier.height(8.dp))
            Text(
                sentence.french,
                fontSize = 24.sp,
                lineHeight = 32.sp,
                fontWeight = FontWeight.Bold,
                color = FrenchBlue
            )
            if (explained) SentenceExplanation(sentence)
        }
        HorizontalDivider()
        Row(
            Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            SentenceButton("Explain", enabled = !explained, modifier = Modifier.weight(1f), onClick = onExplain)
            SentenceButton("Next Sentence", enabled = true, modifier = Modifier.weight(1f), onClick = onNext)
        }
    }
}

@Composable
private fun SentenceExplanation(sentence: ExplainedSentence) {
    ExplanationHeader("Meaning")
    Text(sentence.english, fontSize = 17.sp, color = FrenchNavy)
    WordSection("Nouns", sentence.ofKind('N')) { (singular, gender, meaning) ->
        val base = if (singular == "plural only") "always plural" else "singular: $singular"
        "$meaning\n$base; $gender"
    }
    WordSection("Verbs", sentence.ofKind('V')) { (infinitive, meaning, tense) ->
        "$meaning\ninfinitive: $infinitive; tense: $tense"
    }
    WordSection("Adjectives", sentence.ofKind('A')) { (masculine, agreement, meaning) ->
        "$meaning\nmasculine singular: $masculine; here: $agreement"
    }
    WordSection("Prepositions", sentence.ofKind('P')) { it[0] }
    WordSection("Conjunctions", sentence.ofKind('C')) { it[0] }
    WordSection("Adverbs", sentence.ofKind('D')) { it[0] }
    sentence.note?.let {
        ExplanationHeader("Note")
        Text(it, fontSize = 15.sp, lineHeight = 21.sp, color = FrenchNavy)
    }
}

@Composable
private fun WordSection(title: String, words: List<SentenceWord>, describe: (List<String>) -> String) {
    ExplanationHeader(title)
    if (words.isEmpty()) {
        Text("None in this sentence.", fontSize = 14.sp, color = Color.DarkGray)
    }
    words.forEach { word ->
        Text(
            buildAnnotatedString {
                withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = FrenchBlue)) { append(word.form) }
                append(" – ${describe(word.fields)}")
            },
            fontSize = 15.sp,
            lineHeight = 21.sp,
            color = FrenchNavy,
            modifier = Modifier.padding(bottom = 6.dp)
        )
    }
}

@Composable
private fun ExplanationHeader(title: String) {
    Spacer(Modifier.height(16.dp))
    Text(title, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = FrenchBlue)
    HorizontalDivider(color = FrenchBlue.copy(alpha = 0.35f), modifier = Modifier.padding(top = 2.dp, bottom = 6.dp))
}

@Composable
private fun SentenceButton(label: String, enabled: Boolean, modifier: Modifier, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier.heightIn(min = 52.dp),
        shape = RoundedCornerShape(10.dp),
        colors = ButtonDefaults.buttonColors(containerColor = FrenchBlue, contentColor = Color.White)
    ) {
        Text(label, fontSize = 16.sp)
    }
}
