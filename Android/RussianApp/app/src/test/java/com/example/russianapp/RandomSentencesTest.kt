package com.example.russianapp

import com.example.russianapp.data.DeckPosition
import com.example.russianapp.data.RandomSentencesFile
import com.example.russianapp.data.SENTENCE_LEVELS
import com.example.russianapp.data.withLevels
import com.google.gson.Gson
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

class RandomSentencesTest {

    private val sentences = Gson().fromJson(
        File("src/main/res/raw/random_sentences.json").readText(Charsets.UTF_8),
        RandomSentencesFile::class.java
    ).sentences

    @Test
    fun dataIsCompleteAndUnique() {
        assertEquals(800, sentences.size)
        assertEquals(800, sentences.map { it.id }.toSet().size)
        assertEquals(800, sentences.map { it.russian }.toSet().size)
        assertEquals(setOf("A1", "A2", "B1", "B2", "C1"), sentences.map { it.level }.toSet())
        sentences.forEach { s ->
            assertTrue(s.russian, s.russian.isNotBlank() && s.english.isNotBlank() && s.verbs.isNotEmpty())
            val lines = s.verbs + s.nouns + s.adjectives + s.adverbs + s.prepositions + s.conjunctions + s.note
            assertTrue(s.russian, lines.none { "?)" in it || it.endsWith("— ?") })
        }
    }

    @Test
    fun nounLinesNameAFormFromTheSentenceItsGenderAndMeaning() {
        val line = Regex("""^([А-Яа-яЁё]+) — ([А-Яа-яЁё]+, )?(masculine|feminine|neuter|plural only)[^:]*: .+$""")
        sentences.forEach { s ->
            val words = Regex("[а-яё]+").findAll(s.russian.lowercase()).map { it.value }.toSet()
            s.nouns.forEach { noun ->
                val match = line.find(noun)
                assertTrue("${s.id}: $noun", match != null)
                assertTrue("${s.id}: $noun", match!!.groupValues[1].lowercase() in words)
            }
            assertEquals("${s.id}", s.nouns.size, s.nouns.toSet().size)
        }
        assertTrue(sentences.count { it.nouns.isNotEmpty() } > 500)
    }

    @Test
    fun adjectiveAndAdverbLinesNameWordsFromTheSentenceAndTheirMeaning() {
        val adjective = Regex(
            """^([а-яё -]+) — ([а-яё]+, )?((masculine|feminine|neuter|plural)( short form)?|comparative|superlative): .+$"""
        )
        val adverb = Regex("""^([а-яё -]+) — .+$""")
        sentences.forEach { s ->
            val text = " " + Regex("[а-яё-]+").findAll(s.russian.lowercase()).joinToString(" ") { it.value } + " "
            fun check(line: String, pattern: Regex) {
                val match = pattern.find(line)
                assertTrue("${s.id}: $line", match != null)
                assertTrue("${s.id}: $line", " ${match!!.groupValues[1]} " in text)
            }
            s.adjectives.forEach { check(it, adjective) }
            s.adverbs.forEach { check(it, adverb) }
        }
        assertTrue(sentences.count { it.adjectives.isNotEmpty() } > 100)
        assertTrue(sentences.count { it.adverbs.isNotEmpty() } > 200)
    }

    @Test
    fun onlyChosenLevelsAreUsed() {
        SENTENCE_LEVELS.forEach { level ->
            assertEquals(setOf(level), sentences.withLevels(listOf(level)).map { it.level }.toSet())
        }
        assertEquals(setOf("A1", "C1"), sentences.withLevels(listOf("C1", "A1")).map { it.level }.toSet())
        assertEquals(sentences, sentences.withLevels(SENTENCE_LEVELS))
        assertTrue(sentences.withLevels(emptyList()).isEmpty())
    }

    @Test
    fun deckOnChosenLevelsShowsEachOfTheirSentencesOnce() {
        val chosen = sentences.withLevels(listOf("A2", "C1"))
        var deck = DeckPosition(seed = 7)
        val shown = List(chosen.size) { chosen[deck.currentIndex(chosen.size)].also { deck = deck.next(chosen.size) } }
        assertEquals(chosen.toSet(), shown.toSet())
    }

    @Test
    fun deckShowsEverySentenceBeforeRepeating() {
        var deck = DeckPosition(seed = 42)
        val shown = List(800) { deck.currentIndex(800).also { deck = deck.next(800) } }
        assertEquals(800, shown.toSet().size)
    }

    @Test
    fun deckNeverRepeatsTheSameSentenceTwiceInARow() {
        for (seed in 0L until 50L) {
            var deck = DeckPosition(seed)
            repeat(12) {
                val next = deck.next(3)
                assertNotEquals(deck.currentIndex(3), next.currentIndex(3))
                deck = next
            }
        }
    }
}
