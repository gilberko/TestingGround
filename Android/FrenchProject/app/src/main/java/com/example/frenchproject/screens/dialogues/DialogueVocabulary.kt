package com.example.frenchproject.screens.dialogues

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.frenchproject.screens.learning.PhraseEntry
import com.example.frenchproject.screens.learning.PhraseSection
import com.example.frenchproject.screens.learning.phraseSections
import com.example.frenchproject.ui.theme.FrenchBlue

/**
 * A word used in a dialogue. [kind] is one of [vocabularyKinds]; [forms] are the forms found in the French text,
 * each with an explanation (always given for verbs, empty when there is nothing to explain).
 */
internal data class DialogueWord(
    val kind: Char,
    val french: String,
    val english: String,
    val forms: List<Pair<String, String>>
)

/** The word lists shown after a dialogue, in display order. */
internal val vocabularyKinds = listOf(
    'N' to "Nouns",
    'D' to "Adverbs",
    'A' to "Adjectives",
    'C' to "Conjunctions",
    'P' to "Prepositions",
    'V' to "Verbs"
)

/** Parses lines of kind|French|English|form: explanation; form: explanation (explanations are optional). */
internal fun parseDialogueVocabulary(text: String): List<DialogueWord> =
    text.lines().map { it.trim() }.filter { it.isNotEmpty() }.map { line ->
        val parts = line.split("|")
        require(parts.size == 4) { "Expected 4 fields: $line" }
        require(vocabularyKinds.any { (kind, _) -> parts[0] == kind.toString() }) { "Unknown kind: $line" }
        val forms = parts[3].split(";").map { form ->
            form.substringBefore(":").trim() to form.substringAfter(":", "").trim()
        }
        DialogueWord(parts[0].single(), parts[1], parts[2], forms)
    }

internal fun vocabularySections(words: List<DialogueWord>): List<PhraseSection> =
    vocabularyKinds.map { (kind, title) ->
        val entries = words.filter { it.kind == kind }.map { word ->
            val note = word.forms.filter { it.second.isNotEmpty() }.joinToString("; ") { "${it.first}: ${it.second}" }
            PhraseEntry(word.french, word.english, note = note)
        }
        PhraseSection(title, entries, intro = if (entries.isEmpty()) "None in this dialogue." else "")
    }

/** The vocabulary of a dialogue, added at the end of its list. */
internal fun LazyListScope.dialogueVocabulary(words: List<DialogueWord>) {
    item {
        Text(
            "Vocabulary",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = FrenchBlue,
            modifier = Modifier.padding(top = 24.dp)
        )
    }
    phraseSections(vocabularySections(words))
}
