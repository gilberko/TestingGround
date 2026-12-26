package com.example.app2.quiz

import com.example.app2.data.model.ExplainedSentence
import kotlin.random.Random

/** A shuffled deck: nothing repeats until every sentence has been shown. */
data class SentenceDeck(
    val cards: List<ExplainedSentence>,
    val position: Int = 0,
    val explanationShown: Boolean = false
) {
    val current: ExplainedSentence? get() = cards.getOrNull(position)

    fun showExplanation(): SentenceDeck = copy(explanationShown = true)

    fun another(random: Random = Random.Default): SentenceDeck {
        if (position < cards.lastIndex) return copy(position = position + 1, explanationShown = false)
        val last = current
        val reshuffled = cards.shuffled(random)
        // Do not open the new round with the sentence that is on the screen now
        val next = if (reshuffled.size > 1 && reshuffled.first() == last) {
            reshuffled.drop(1) + reshuffled.first()
        } else {
            reshuffled
        }
        return SentenceDeck(next)
    }

    companion object {
        val LEVELS = listOf("A1", "A2", "B1", "B2", "C1")

        fun ofLevels(sentences: List<ExplainedSentence>, levels: Set<String>, random: Random = Random.Default) =
            of(sentences.filter { it.level in levels }, random)

        fun of(sentences: List<ExplainedSentence>, random: Random = Random.Default) =
            SentenceDeck(sentences.shuffled(random))
    }
}
