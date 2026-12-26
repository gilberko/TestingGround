package com.example.czechappredo

import android.content.Context
import android.util.Log
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.listSaver
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.IOException

private sealed interface RSLoad {
    data object Loading : RSLoad
    data object Failed : RSLoad
    data class Ready(val sentences: List<RandomSentence>) : RSLoad
}

private suspend fun rsLoad(context: Context): RSLoad = withContext(Dispatchers.IO) {
    try {
        val text = context.assets.open("random_sentences.txt").bufferedReader(Charsets.UTF_8).use { it.readText() }
        val sentences = parseRandomSentences(text)
        if (sentences.isEmpty()) RSLoad.Failed else RSLoad.Ready(sentences)
    } catch (e: IOException) {
        Log.e("RandomSentences", "Could not read the sentences", e)
        RSLoad.Failed
    } catch (e: IllegalArgumentException) {
        Log.e("RandomSentences", "Could not parse the sentences", e)
        RSLoad.Failed
    }
}

private val rsDeckSaver = listSaver<SentenceDeck, Int>(
    save = { listOf(it.position) + it.order },
    restore = { SentenceDeck(it.drop(1), it.first()) }
)

private val rsLevelsSaver = listSaver<Set<String>, String>(
    save = { it.toList() },
    restore = { it.toSet() }
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RandomSentencesScreen(navController: NavController) {
    val context = LocalContext.current.applicationContext
    val load by produceState<RSLoad>(RSLoad.Loading) { value = rsLoad(context) }
    var levels by rememberSaveable(stateSaver = rsLevelsSaver) { mutableStateOf(emptySet<String>()) }
    var started by rememberSaveable { mutableStateOf(false) }
    // From a sentence, Back returns to the level selection; from there it leaves the screen.
    val goBack: () -> Unit = { if (started) started = false else navController.popBackStack() }
    BackHandler(enabled = started) { started = false }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Random Sentences With Explanations", fontSize = 16.sp, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = goBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        },
        containerColor = Color.White
    ) { innerPadding ->
        Box(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
            when (val state = load) {
                RSLoad.Loading -> CircularProgressIndicator(
                    color = ButtonBlue,
                    modifier = Modifier.align(Alignment.Center)
                )
                RSLoad.Failed -> Text(
                    "The sentences could not be loaded.",
                    fontSize = 16.sp,
                    color = Color.Black,
                    modifier = Modifier.align(Alignment.Center)
                )
                is RSLoad.Ready -> if (started) {
                    RSContent(state.sentences, levels, goBack)
                } else {
                    RSLevelSelection(
                        sentences = state.sentences,
                        selected = levels,
                        onToggle = { level -> levels = if (level in levels) levels - level else levels + level },
                        onContinue = { started = true },
                        onBack = goBack
                    )
                }
            }
        }
    }
}

@Composable
private fun RSLevelSelection(
    sentences: List<RandomSentence>,
    selected: Set<String>,
    onToggle: (String) -> Unit,
    onContinue: () -> Unit,
    onBack: () -> Unit
) {
    val counts = remember(sentences) { sentences.groupingBy { it.level }.eachCount().toSortedMap() }

    Column(modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp)) {
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(vertical = 12.dp)
        ) {
            Text("Choose your levels", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color.Black)
            Text(
                "Select at least one level.",
                fontSize = 15.sp,
                color = Color.DarkGray,
                modifier = Modifier.padding(top = 4.dp)
            )
            counts.forEach { (level, count) ->
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 10.dp)
                        .background(Color(0xFFE3F2FD), RoundedCornerShape(12.dp))
                        .toggleable(
                            value = level in selected,
                            role = Role.Checkbox,
                            onValueChange = { onToggle(level) }
                        )
                        .padding(12.dp)
                ) {
                    Checkbox(
                        checked = level in selected,
                        onCheckedChange = null, // the whole row is the click target
                        colors = CheckboxDefaults.colors(checkedColor = ButtonBlue)
                    )
                    Text(
                        level,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black,
                        modifier = Modifier.padding(start = 12.dp).weight(1f)
                    )
                    Text("$count sentences", fontSize = 14.sp, color = Color.DarkGray)
                }
            }
        }
        Button(
            onClick = onContinue,
            enabled = selected.isNotEmpty(),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = ButtonBlue, contentColor = Color.White),
            modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
        ) {
            Text("Continue", fontSize = 16.sp)
        }
        OutlinedButton(
            onClick = onBack,
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)
        ) {
            Text("Back", fontSize = 16.sp, color = ButtonBlue)
        }
    }
}

@Composable
private fun RSContent(sentences: List<RandomSentence>, levels: Set<String>, onBack: () -> Unit) {
    var deck by rememberSaveable(sentences.size, levels, stateSaver = rsDeckSaver) {
        mutableStateOf(SentenceDeck.create(indicesForLevels(sentences, levels)))
    }
    var showExplanation by rememberSaveable { mutableStateOf(false) }
    val sentence = sentences[deck.current]

    Column(modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp)) {
        key(deck.current) { // a new sentence starts scrolled to the top
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(vertical = 12.dp)
            ) {
                RSSentenceCard(sentence)
                if (showExplanation) RSExplanation(sentence)
            }
        }
        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxWidth().padding(top = 8.dp).height(IntrinsicSize.Min)
        ) {
            DictNavButton("Another Sentence", Modifier.weight(1f).fillMaxHeight()) {
                showExplanation = false
                deck = deck.next()
            }
            DictNavButton("Show Explanation", Modifier.weight(1f).fillMaxHeight()) {
                showExplanation = true
            }
        }
        OutlinedButton(
            onClick = onBack,
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)
        ) {
            Text("Back", fontSize = 16.sp, color = ButtonBlue)
        }
    }
}

@Composable
private fun RSSentenceCard(sentence: RandomSentence) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFE3F2FD), RoundedCornerShape(12.dp))
            .padding(16.dp)
    ) {
        Text("Level ${sentence.level}", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color(0xFF6A1B9A))
        Text(
            sentence.czech,
            fontSize = 22.sp,
            lineHeight = 30.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black,
            textAlign = TextAlign.Start,
            modifier = Modifier.padding(top = 6.dp)
        )
    }
}

@Composable
private fun RSExplanation(sentence: RandomSentence) {
    RSSection("Meaning", listOf(sentence.english), Color(0xFF2E7D32))
    RSSection("Verbs and tenses", sentence.verbs, ButtonBlue)
    RSSection("Nouns", sentence.nouns.map(::nounLine), Color(0xFFE65100))
    RSSection("Adjectives", sentence.adjectives.map(::adjectiveLine), Color(0xFF5D4037))
    RSSection("Adverbs", sentence.adverbs.map(::adverbLine), Color(0xFF283593))
    RSSection("Prepositions", sentence.prepositions, Color(0xFFC2185B))
    RSSection("Conjunctions", sentence.conjunctions, Color(0xFF00838F))
    if (sentence.notes.isNotEmpty()) RSSection("Notes", sentence.notes, Color(0xFF6A1B9A))
}

@Composable
private fun RSSection(title: String, lines: List<String>, color: Color) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 10.dp)
            .background(Color(0xFFF7F7F7), RoundedCornerShape(10.dp))
            .padding(12.dp)
    ) {
        Text(title, fontSize = 15.sp, fontWeight = FontWeight.Bold, color = color)
        lines.ifEmpty { listOf("None in this sentence") }.forEach { line ->
            Text(line, fontSize = 15.sp, color = Color.Black, modifier = Modifier.padding(top = 4.dp))
        }
    }
}
