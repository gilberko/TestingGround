package com.example.czechappredo

import kotlin.random.Random

// Data and logic for "Random Sentences With Explanations". No Android classes here,
// so everything can be unit-tested on the JVM.

internal data class RandomSentence(
    val level: String,
    val czech: String,
    val english: String,
    val verbs: List<String>,
    val nouns: List<String>,
    val adjectives: List<String>,
    val adverbs: List<String>,
    val prepositions: List<String>,
    val conjunctions: List<String>,
    val notes: List<String>
)

/**
 * Parses assets/random_sentences.txt: one block per sentence, blocks separated by blank lines.
 * Tags: L (level), CZ, EN — exactly once; V (verbs), NN (nouns), AJ (adjectives), AV (adverbs),
 * P (prepositions), C (conjunctions), N (notes) — any number of times. Malformed input throws IllegalArgumentException.
 */
internal fun parseRandomSentences(text: String): List<RandomSentence> {
    val result = mutableListOf<RandomSentence>()
    var block = mutableListOf<Pair<String, String>>()

    fun flush() {
        if (block.isEmpty()) return
        val fields = block
        block = mutableListOf()
        fun all(tag: String) = fields.filter { it.first == tag }.map { it.second }
        fun one(tag: String): String {
            val values = all(tag)
            require(values.size == 1) { "Expected one $tag in block $fields" }
            return values.single()
        }
        result += RandomSentence(
            one("L"), one("CZ"), one("EN"), all("V"), all("NN"), all("AJ"), all("AV"),
            all("P"), all("C"), all("N")
        )
    }

    text.lineSequence().forEach { raw ->
        val line = raw.trim()
        if (line.isEmpty()) {
            flush()
        } else {
            val tag = line.substringBefore(':', "")
            val value = line.substringAfter(':', "").trim()
            require(tag in RS_TAGS && value.isNotEmpty()) { "Bad line: $line" }
            block += tag to value
        }
    }
    flush()
    return result
}

private val RS_TAGS = setOf("L", "CZ", "EN", "V", "NN", "AJ", "AV", "P", "C", "N")

private const val HERE = "; here: "

/** "kniha: book; feminine, plural; here: knihách" -> "knihách → singular: kniha (feminine) – book; plural in this sentence". */
internal fun nounLine(value: String): String {
    val entry = value.substringBefore(HERE)
    val base = entry.substringBefore(": ")
    val form = value.substringAfter(HERE, base)
    val meaning = entry.substringAfter(": ").substringBeforeLast("; ")
    val grammar = entry.substringAfterLast("; ")
    val gender = grammar.substringBefore(", ")
    val number = grammar.substringAfter(", ")
    if (number == "plural only") {
        val word = if (form == base) base else "$form → basic form: $base"
        return "$word ($gender) – $meaning; plural only, no singular"
    }
    val note = number.substringAfter(' ', "") // e.g. "(irregular: lidé)"
    val ending = if (note.isEmpty()) "" else " $note"
    return "$form → singular: $base ($gender) – $meaning; ${number.substringBefore(' ')} in this sentence$ending"
}

/** "hezký: nice; neuter singular, nominative; here: hezké" -> "hezké → masculine singular: hezký – nice; here neuter singular, nominative". */
internal fun adjectiveLine(value: String): String {
    val entry = value.substringBeforeLast(HERE)
    val meaningAndGrammar = entry.substringAfter(": ")
    return "${value.substringAfterLast(HERE)} → masculine singular: ${entry.substringBefore(": ")} – " +
        "${meaningAndGrammar.substringBefore("; ")}; here ${meaningAndGrammar.substringAfter("; ")}"
}

/** "česky: in Czech; from český" -> "česky – in Czech; from český". */
internal fun adverbLine(value: String): String = value.replaceFirst(": ", " – ")

/** Positions of the sentences whose level is one of [levels]. */
internal fun indicesForLevels(sentences: List<RandomSentence>, levels: Set<String>): List<Int> =
    sentences.indices.filter { sentences[it].level in levels }

/** A shuffled deck of indices: every sentence is shown once before any is shown again. */
internal class SentenceDeck(val order: List<Int>, val position: Int) {
    val current: Int get() = order[position]

    fun next(random: Random = Random.Default): SentenceDeck {
        if (position + 1 < order.size) return SentenceDeck(order, position + 1)
        val reshuffled = order.shuffled(random).toMutableList()
        // Do not show the same sentence twice in a row across a reshuffle.
        if (reshuffled.size > 1 && reshuffled.first() == current) {
            reshuffled.add(reshuffled.removeAt(0))
        }
        return SentenceDeck(reshuffled, 0)
    }

    companion object {
        fun create(indices: List<Int>, random: Random = Random.Default) =
            SentenceDeck(indices.shuffled(random), 0)
    }
}
