package com.example.czechappredo

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import kotlinx.coroutines.launch

// ── Data model ──────────────────────────────────────────────────────────────

internal data class UPPronounEx(
    val who: String,        // e.g. "me (já)"
    val czech: String,      // preposition phrase marked with **…**
    val english: String,
    val change: String,     // e.g. "já → mě"
    val note: String
)

internal data class UPNounEx(
    val vzor: String,       // one of the 14 patterns
    val plural: Boolean,
    val czech: String = "",
    val english: String = "",
    val noun: String = "",      // "kamarád → kamaráda"
    val nounNote: String = "",
    val adj: String = "",       // "mladý → mladého"
    val adjNote: String = "",
    val meaning: String = "",
    val unnatural: String = ""  // if set: this card is a "not natural here" note
)

internal data class UPPrep(
    val id: String,
    val prep: String,
    val english: String,
    val case: String,
    val notes: List<String>,
    val pronounSkipNote: String = "",
    val pronouns: List<UPPronounEx>,
    val nouns: List<UPNounEx>
)

internal fun upP(who: String, czech: String, english: String, change: String, note: String) =
    UPPronounEx(who, czech, english, change, note)

internal fun upN(
    vzor: String, plural: Boolean, czech: String, english: String,
    noun: String, nounNote: String, adj: String, adjNote: String, meaning: String = ""
) = UPNounEx(vzor, plural, czech, english, noun, nounNote, adj, adjNote, meaning)

internal fun upSkip(vzor: String, plural: Boolean, why: String) =
    UPNounEx(vzor, plural, unnatural = why)

private val upAllPreps: List<UPPrep> by lazy { upData1 + upData2 + upData3 }

private data class UPGender(val title: String, val vzory: List<String>, val color: Color)

private val upGenders = listOf(
    UPGender("Masculine Animate", listOf("pán", "muž", "předseda", "soudce"), Color(0xFF1565C0)),
    UPGender("Masculine Inanimate", listOf("hrad", "stroj"), Color(0xFF00838F)),
    UPGender("Feminine", listOf("žena", "růže", "píseň", "kost"), Color(0xFFC2185B)),
    UPGender("Neuter", listOf("město", "moře", "kuře", "stavení"), Color(0xFF2E7D32))
)

// ── Hub ─────────────────────────────────────────────────────────────────────

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UsingPrepositionsHubScreen(navController: NavController) {
    HubBackground {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Using Prepositions", fontSize = 18.sp, fontWeight = FontWeight.Bold) },
                    navigationIcon = {
                        IconButton(onClick = { navController.popBackStack() }) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
                )
            },
            containerColor = Color.Transparent
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp, vertical = 24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                upAllPreps.chunked(2).forEach { pair ->
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min)
                    ) {
                        pair.forEach { p ->
                            DictNavButton(
                                label = "${p.prep}\n${p.english}\n${p.case}",
                                modifier = Modifier.weight(1f).fillMaxHeight()
                            ) { navController.navigate("using_prepositions/${p.id}") }
                        }
                        if (pair.size == 1) Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }
}

// ── Detail screen ───────────────────────────────────────────────────────────

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UsingPrepositionScreen(navController: NavController, id: String) {
    val p = upAllPreps.firstOrNull { it.id == id } ?: upAllPreps.first()
    val listState = rememberLazyListState()
    val scope = rememberCoroutineScope()

    // Pre-compute item indices for jump chips: 0 = header, 1 = pronoun section …
    val jumpTargets = mutableListOf<Pair<String, Int>>()
    var idx = 1 // item 0 is the header card
    jumpTargets += "Pronouns" to idx
    idx += 1 + (if (p.pronouns.isEmpty()) 1 else p.pronouns.size)
    jumpTargets += "Nouns" to idx
    idx += 1 // nouns intro
    val genderBlocks = upGenders.map { g ->
        val sg = g.vzory.mapNotNull { v -> p.nouns.firstOrNull { it.vzor == v && !it.plural } }
        val pl = g.vzory.mapNotNull { v -> p.nouns.firstOrNull { it.vzor == v && it.plural } }
        Triple(g, sg, pl)
    }
    genderBlocks.forEach { (g, sg, pl) ->
        jumpTargets += "${g.title} · Sg" to idx
        idx += 1 + sg.size
        jumpTargets += "${g.title} · Pl" to idx
        idx += 1 + pl.size
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("${p.prep} — ${p.english} — ${p.case}", fontSize = 15.sp, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        },
        containerColor = Color.White
    ) { innerPadding ->
        Column(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
            // Jump chips (always visible)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
                    .padding(horizontal = 8.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                jumpTargets.forEach { (label, target) ->
                    val color = upGenders.firstOrNull { label.startsWith(it.title) }?.color ?: ButtonBlue
                    AssistChip(
                        onClick = { scope.launch { listState.animateScrollToItem(target) } },
                        label = { Text(label, fontSize = 12.sp, color = color, fontWeight = FontWeight.Bold) }
                    )
                }
            }
            HorizontalDivider()
            LazyColumn(
                state = listState,
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
            ) {
                item { UPHeader(p) }
                // Pronouns
                item { UPSection("1. Pronouns — me, you, him, her, us, you (pl.), them", ButtonBlue) }
                if (p.pronouns.isEmpty()) {
                    item { UPNote(p.pronounSkipNote) }
                } else {
                    p.pronouns.forEach { ex -> item { UPPronounCard(ex) } }
                }
                // Nouns
                item {
                    UPSection("2. Nouns + Adjectives — all 14 patterns", ButtonBlue)
                    UPNote("Each card shows the noun and adjective in the dictionary form (Nominative; plural cards start from the Nominative plural) → the form after \"${p.prep}\". Hard adjectives (-ý/-á/-é) change visibly; soft adjectives (-í) keep the -í and often look unchanged.")
                }
                genderBlocks.forEach { (g, sg, pl) ->
                    item { UPSubSection("${g.title} — Singular", g.color) }
                    sg.forEach { ex -> item { UPNounCard(ex, g.color) } }
                    item { UPSubSection("${g.title} — Plural", g.color) }
                    pl.forEach { ex -> item { UPNounCard(ex, g.color) } }
                }
                item { Spacer(modifier = Modifier.height(32.dp)) }
            }
        }
    }
}

// ── Composables ─────────────────────────────────────────────────────────────

private fun upBold(text: String, color: Color = Color.Black): AnnotatedString = buildAnnotatedString {
    text.split("**").forEachIndexed { i, part ->
        if (i % 2 == 1) withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = color)) { append(part) }
        else append(part)
    }
}

@Composable
private fun UPHeader(p: UPPrep) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .background(Color(0xFFE3F2FD), RoundedCornerShape(12.dp))
            .padding(14.dp)
    ) {
        Text(p.prep, fontSize = 28.sp, fontWeight = FontWeight.Bold, color = ButtonBlue)
        Text(p.english, fontSize = 17.sp, color = Color.Black)
        Text("+ ${p.case}", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color(0xFF6A1B9A))
        p.notes.forEach { n ->
            Text("• $n", fontSize = 13.sp, color = Color.DarkGray, modifier = Modifier.padding(top = 4.dp))
        }
    }
}

@Composable
private fun UPSection(text: String, color: Color) {
    Spacer(modifier = Modifier.height(16.dp))
    Text(text = text, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = color)
    Spacer(modifier = Modifier.height(4.dp))
    HorizontalDivider(modifier = Modifier.padding(bottom = 4.dp))
}

@Composable
private fun UPSubSection(text: String, color: Color) {
    Spacer(modifier = Modifier.height(14.dp))
    Text(
        text = text,
        fontSize = 16.sp,
        fontWeight = FontWeight.Bold,
        color = Color.White,
        modifier = Modifier
            .fillMaxWidth()
            .background(color, RoundedCornerShape(8.dp))
            .padding(horizontal = 10.dp, vertical = 6.dp)
    )
    Spacer(modifier = Modifier.height(4.dp))
}

@Composable
private fun UPNote(text: String) {
    Text(text = text, fontSize = 13.sp, color = Color.DarkGray, modifier = Modifier.padding(vertical = 4.dp))
}

@Composable
private fun UPLabeled(label: String, value: String, note: String, color: Color) {
    Text(
        buildAnnotatedString {
            withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = color)) { append("$label: ") }
            withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = Color.Black)) { append(value) }
            if (note.isNotEmpty()) {
                withStyle(SpanStyle(color = Color.DarkGray)) {
                    append(if (value.isEmpty()) note else "  ($note)")
                }
            }
        },
        fontSize = 13.sp,
        modifier = Modifier.padding(top = 2.dp)
    )
}

@Composable
private fun UPCardFrame(content: @Composable ColumnScope.() -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .background(Color(0xFFF7F7F7), RoundedCornerShape(10.dp))
            .padding(10.dp),
        content = content
    )
}

@Composable
private fun UPPronounCard(ex: UPPronounEx) {
    UPCardFrame {
        Text(ex.who, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = ButtonBlue)
        Text(upBold(ex.czech, ButtonBlue), fontSize = 16.sp, color = Color.Black, modifier = Modifier.padding(top = 2.dp))
        Text(ex.english, fontSize = 13.sp, fontStyle = FontStyle.Italic, color = Color.Gray)
        UPLabeled("Pronoun", ex.change, "", ButtonBlue)
        if (ex.note.isNotEmpty()) UPLabeled("Meaning", "", ex.note, Color(0xFF6A1B9A))
    }
}

@Composable
private fun UPNounCard(ex: UPNounEx, color: Color) {
    UPCardFrame {
        Text(
            "${ex.vzor} type · ${if (ex.plural) "plural" else "singular"}",
            fontSize = 12.sp, fontWeight = FontWeight.Bold, color = color
        )
        if (ex.unnatural.isNotEmpty()) {
            Text(ex.unnatural, fontSize = 13.sp, fontStyle = FontStyle.Italic, color = Color.DarkGray, modifier = Modifier.padding(top = 2.dp))
            return@UPCardFrame
        }
        Text(upBold(ex.czech, color), fontSize = 16.sp, color = Color.Black, modifier = Modifier.padding(top = 2.dp))
        Text(ex.english, fontSize = 13.sp, fontStyle = FontStyle.Italic, color = Color.Gray)
        UPLabeled("Noun", ex.noun, ex.nounNote, color)
        if (ex.adj.isNotEmpty()) UPLabeled("Adjective", ex.adj, ex.adjNote, color)
        UPLabeled("Meaning", "", ex.meaning.ifEmpty { ex.english }, Color(0xFF6A1B9A))
    }
}
