package com.example.russianapp

import com.example.russianapp.data.DeckPosition
import com.example.russianapp.data.RandomSentencesFile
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
            val lines = s.verbs + s.prepositions + s.conjunctions + s.note
            assertTrue(s.russian, lines.none { "?)" in it || it.endsWith("— ?") })
        }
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
