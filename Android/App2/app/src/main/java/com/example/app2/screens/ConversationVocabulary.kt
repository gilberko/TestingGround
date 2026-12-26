package com.example.app2.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

/** Tense codes used in ConversationVocabularyData.kt; [label] is what the learner sees. */
internal enum class VocabTense(val label: String) {
    PRES("Presente do Indicativo"),
    PERF("Pretérito Perfeito"),
    PERFC("Pretérito Perfeito Composto (ter + particípio)"),
    IMPF("Pretérito Imperfeito"),
    MQP("Pretérito Mais-que-Perfeito Composto"),
    MQPS("Pretérito Mais-que-Perfeito Simples (only in this fixed phrase)"),
    FUT("Futuro do Indicativo"),
    IR("Future with ir + Infinitivo"),
    LETS("vamos + Infinitivo (suggestion: let's…)"),
    CONT("Presente Contínuo (estar a + Infinitivo)"),
    ANDAR("andar a + Infinitivo (ongoing, lately)"),
    COND("Condicional"),
    INF("Infinitivo"),
    INFP("Infinitivo Pessoal"),
    GER("Gerúndio"),
    PART("Particípio Passado"),
    PASS("Passive: ser + Particípio Passado"),
    IMP("Imperativo Afirmativo (formal)"),
    IMPTU("Imperativo Afirmativo (tu)"),
    IMPN("Imperativo Negativo (formal)"),
    CPRES("Presente do Conjuntivo"),
    CPASS("Presente do Conjuntivo, passive (ser + Particípio Passado)"),
    CIMPF("Pretérito Imperfeito do Conjuntivo"),
    CMQP("Pretérito Mais-que-Perfeito do Conjuntivo"),
    CFUT("Futuro do Conjuntivo")
}

/** [form] is the verb exactly as the dialogue has it; several persons of one tense are separated by " / ". */
internal data class VocabVerb(
    val form: String,
    val infinitive: String,
    val meaning: String,
    val tense: VocabTense
)

internal data class ConversationVocab(
    val nouns: List<DictWord>,
    val verbs: List<VocabVerb>,
    val adjectives: List<DictWord>,
    val adverbs: List<DictWord>,
    val prepositions: List<DictWord>,
    val conjunctions: List<DictWord>
)

private fun rows(text: String): List<List<String>> =
    text.lines().filter { it.isNotBlank() }.map { line -> line.split("|").map { it.trim() } }

/** One word per line: `Portuguese | English | optional note`. */
internal fun vocabWords(text: String): List<DictWord> =
    rows(text).map { DictWord(it[0], it[1], it.getOrElse(2) { "" }) }

/** One verb per line: `form | infinitive | meaning | tense code`. */
internal fun vocabVerbs(text: String): List<VocabVerb> =
    rows(text).map { VocabVerb(it[0], it[1], it[2], VocabTense.valueOf(it[3])) }

/** The dictionary at the end of a conversation: one card per type of word. */
internal fun LazyListScope.conversationVocabulary(vocab: ConversationVocab) {
    item {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            HorizontalDivider(modifier = Modifier.weight(1f))
            Text(
                text = "Dictionary",
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            HorizontalDivider(modifier = Modifier.weight(1f))
        }
    }
    item { DictCategoryCard("Nouns", vocab.nouns) }
    item {
        DictCategoryCard(
            title = "Verbs",
            entries = vocab.verbs.map { DictWord("${it.form} (${it.infinitive})", it.meaning, it.tense.label) },
            headerNote = "The form used in the conversation, its infinitive, and the tense"
        )
    }
    item { DictCategoryCard("Adjectives", vocab.adjectives) }
    item { DictCategoryCard("Adverbs", vocab.adverbs) }
    item { DictCategoryCard("Prepositions", vocab.prepositions) }
    item { DictCategoryCard("Conjunctions", vocab.conjunctions) }
}
