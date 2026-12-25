package com.example.czechappredo

import java.io.File
import java.nio.ByteBuffer
import java.nio.charset.CodingErrorAction
import kotlin.random.Random
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Test

class RandomSentencesTest {
    // Strict decoder: invalid UTF-8 fails instead of becoming replacement characters.
    private val text = Charsets.UTF_8.newDecoder()
        .onMalformedInput(CodingErrorAction.REPORT)
        .decode(ByteBuffer.wrap(File("src/main/assets/random_sentences.txt").readBytes()))
        .toString()
    private val sentences = parseRandomSentences(text)

    @Test
    fun levelCounts() {
        assertEquals(
            mapOf("A1" to 160, "A2" to 200, "B1" to 200, "B2" to 160, "C1" to 80),
            sentences.groupingBy { it.level }.eachCount()
        )
        assertEquals(800, sentences.size)
    }

    @Test
    fun sentencesAreUnique() {
        val duplicates = sentences.groupBy { s -> s.czech.lowercase().filter { it.isLetterOrDigit() } }
            .filterValues { it.size > 1 }.values.map { it.first().czech }
        assertEquals(emptyList<String>(), duplicates)
    }

    @Test
    fun everySentenceHasAVerbAndEndPunctuation() {
        assertEquals(emptyList<String>(), sentences.filter { it.verbs.isEmpty() }.map { it.czech })
        assertEquals(emptyList<String>(), sentences.filter { it.czech.last() !in ".?!“" }.map { it.czech })
    }

    @Test
    fun noReplacementCharacters() = assertTrue('\uFFFD' !in text)

    @Test
    fun parserRejectsBadInput() {
        assertThrows(IllegalArgumentException::class.java) { parseRandomSentences("L: A1\nCZ: Ahoj.\nX: what") }
        assertThrows(IllegalArgumentException::class.java) { parseRandomSentences("L: A1\nCZ: Ahoj.") }
    }

    @Test
    fun deckShowsEverythingBeforeRepeatingAndNeverRepeatsBackToBack() {
        repeat(200) { seed ->
            val random = Random(seed)
            var deck = SentenceDeck.create(5, random)
            repeat(4) {
                val seen = mutableListOf(deck.current)
                repeat(4) { deck = deck.next(random); seen += deck.current }
                assertEquals(setOf(0, 1, 2, 3, 4), seen.toSet())
                val last = deck.current
                deck = deck.next(random)
                assertNotEquals(last, deck.current)
            }
        }
    }
}
