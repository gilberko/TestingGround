package com.example.russianapp.data

import kotlin.random.Random

data class RandomSentence(
    val id: Int,
    val level: String,
    val russian: String,
    val english: String,
    val verbs: List<String>,
    val nouns: List<String>,
    val adjectives: List<String>,
    val adverbs: List<String>,
    val prepositions: List<String>,
    val conjunctions: List<String>,
    val note: String
)

data class RandomSentencesFile(val sentences: List<RandomSentence>)

val SENTENCE_LEVELS = listOf("A1", "A2", "B1", "B2", "C1")

/** The sentences whose level is one of [levels], in their original order. */
fun List<RandomSentence>.withLevels(levels: Collection<String>): List<RandomSentence> =
    filter { it.level in levels }

/**
 * A position in an endless shuffled deck: every sentence is shown once before any repeats.
 * The order is fully determined by [seed], so only two numbers have to survive a rotation.
 */
data class DeckPosition(val seed: Long, val position: Int = 0) {

    private fun order(size: Int): List<Int> = (0 until size).shuffled(Random(seed))

    /** Index of the current sentence in a list of [size] sentences. */
    fun currentIndex(size: Int): Int = order(size)[position]

    /** The next position; reshuffles after the last sentence without repeating it immediately. */
    fun next(size: Int): DeckPosition {
        if (position + 1 < size) return copy(position = position + 1)
        val last = currentIndex(size)
        val reshuffled = DeckPosition(seed + 1)
        return if (size > 1 && reshuffled.currentIndex(size) == last) {
            reshuffled.copy(position = 1)
        } else {
            reshuffled
        }
    }
}
