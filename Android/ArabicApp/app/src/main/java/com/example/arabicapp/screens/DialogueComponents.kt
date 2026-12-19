package com.example.arabicapp.screens

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

// ── Speaker colors ─────────────────────────────────────────────────────────────
// Fixed palette (ignores the wallpaper-based dynamic colors, which made the
// speakers' cards look almost the same). 0 blue, 1 peach, 2 green, 3 lavender.

private val LightSpeakerColors = listOf(
    Color(0xFFD6E4FF), Color(0xFFFFDDBE), Color(0xFFD3F0D3), Color(0xFFE9DCFF)
)
private val DarkSpeakerColors = listOf(
    Color(0xFF1E3A5F), Color(0xFF5C3A17), Color(0xFF1F4A2A), Color(0xFF3E2A5C)
)

/** Container color + content color for speaker number [index]. */
@Composable
internal fun dialogueSpeakerColors(index: Int): Pair<Color, Color> {
    val dark = isSystemInDarkTheme()
    val palette = if (dark) DarkSpeakerColors else LightSpeakerColors
    val content = if (dark) Color(0xFFEDEDED) else Color(0xFF1B1B1F)
    return palette[index.mod(palette.size)] to content
}

// ── Words From The Dialogue ────────────────────────────────────────────────────

internal enum class WordKind(val title: String) {
    NOUN("Nouns"), VERB("Verbs"), ADJECTIVE("Adjectives"), PREPOSITION("Prepositions"), CONJUNCTION("Conjunctions")
}

/**
 * One word from a dialogue. [dual] and [plural] are "عربي arabizi" strings.
 * For verbs, [ar]/[arabizi] = the "he did" past form and [present] = the "he does" form.
 * For adjectives, [feminine] = "عربي arabizi" of the feminine singular.
 */
internal data class DialogueWord(
    val kind: WordKind,
    val ar: String,
    val arabizi: String,
    val en: String,
    val gender: String? = null,
    val dual: String? = null,
    val plural: String? = null,
    val present: String? = null,
    val feminine: String? = null,
    val note: String? = null
)

internal fun dNoun(
    ar: String, arabizi: String, en: String, gender: String,
    dual: String?, plural: String?, note: String? = null
) = DialogueWord(WordKind.NOUN, ar, arabizi, en, gender = gender, dual = dual, plural = plural, note = note)

internal fun dVerb(ar: String, arabizi: String, present: String, en: String, note: String? = null) =
    DialogueWord(WordKind.VERB, ar, arabizi, en, present = present, note = note)

internal fun dAdj(ar: String, arabizi: String, feminine: String, en: String, note: String? = null) =
    DialogueWord(WordKind.ADJECTIVE, ar, arabizi, en, feminine = feminine, note = note)

internal fun dPrep(ar: String, arabizi: String, en: String, note: String? = null) =
    DialogueWord(WordKind.PREPOSITION, ar, arabizi, en, note = note)

internal fun dConj(ar: String, arabizi: String, en: String, note: String? = null) =
    DialogueWord(WordKind.CONJUNCTION, ar, arabizi, en, note = note)

private fun genderName(g: String) = when (g) {
    "m" -> "masculine"
    "f" -> "feminine"
    else -> g
}

private fun headLine(w: DialogueWord): String = when (w.kind) {
    WordKind.VERB -> "**${w.ar} — ${w.arabizi}** (present: **${w.present}**) — ${w.en}"
    WordKind.ADJECTIVE -> "**${w.ar} — ${w.arabizi}** (f: **${w.feminine}**) — ${w.en}"
    else -> "**${w.ar} — ${w.arabizi}** — ${w.en}"
}

private fun formsLine(w: DialogueWord): String? {
    if (w.kind != WordKind.NOUN) return null
    val parts = mutableListOf<String>()
    w.gender?.let { parts += genderName(it) }
    parts += "singular: **${w.ar} ${w.arabizi}**"
    w.dual?.let { parts += "two: **$it**" }
    w.plural?.let { parts += "plural: **$it**" }
    return parts.joinToString(" · ")
}

@Composable
private fun DialogueWordsHeader(title: String) {
    Spacer(modifier = Modifier.height(16.dp))
    Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
    Spacer(modifier = Modifier.height(4.dp))
    HorizontalDivider()
    Spacer(modifier = Modifier.height(8.dp))
}

@Composable
private fun DialogueWordItem(w: DialogueWord) {
    Text(
        text = richText(headLine(w)),
        style = MaterialTheme.typography.bodyMedium,
        modifier = Modifier.padding(top = 6.dp)
    )
    formsLine(w)?.let {
        Text(
            text = richText("    $it"),
            style = MaterialTheme.typography.bodySmall,
            modifier = Modifier.padding(top = 1.dp)
        )
    }
    w.note?.let {
        Text(
            text = richText("    $it"),
            style = MaterialTheme.typography.bodySmall,
            fontStyle = FontStyle.Italic,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(top = 1.dp)
        )
    }
}

/** Adds the "Words From The Dialogue" section (grouped by part of speech) to a LazyColumn. */
internal fun LazyListScope.dialogueWordsSection(words: List<DialogueWord>) {
    item { DialogueWordsHeader("Words From The Dialogue") }
    WordKind.values().forEach { kind ->
        val group = words.filter { it.kind == kind }
        if (group.isEmpty()) return@forEach
        item {
            Text(
                text = kind.title,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(top = 12.dp, bottom = 2.dp)
            )
            val intro = when (kind) {
                WordKind.NOUN -> "Each noun: gender, then singular · two (dual) · plural."
                WordKind.VERB -> "Arabic verbs are listed in the 'he did' (past) form — the basic dictionary form — with the 'he does' present next to it."
                WordKind.ADJECTIVE -> "Masculine singular first, feminine (f) in brackets."
                WordKind.PREPOSITION -> "Little words for place, time and relation. Many take pronoun endings: ma3i (with me), 3aleik (on you), minno (from him). The note shows how the dialogue uses each one."
                WordKind.CONJUNCTION -> "Words that join words and sentences."
            }
            Text(
                text = intro,
                style = MaterialTheme.typography.bodySmall,
                fontStyle = FontStyle.Italic,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        items(group) { DialogueWordItem(it) }
    }
}
