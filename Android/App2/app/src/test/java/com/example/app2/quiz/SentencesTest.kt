package com.example.app2.quiz

import com.example.app2.data.model.ExplainedSentence
import kotlinx.serialization.json.Json
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File
import kotlin.random.Random

class SentencesTest {
    private val sentences: List<ExplainedSentence> =
        Json.decodeFromString(File("src/main/assets/sentences.json").readText())

    @Test
    fun has800UniqueSentencesAcrossTheLevels() {
        assertEquals(800, sentences.size)
        assertEquals(800, sentences.map { it.pt }.toSet().size)
        assertEquals(800, sentences.map { it.id }.toSet().size)
        assertEquals(
            mapOf("A1" to 160, "A2" to 200, "B1" to 200, "B2" to 160, "C1" to 80),
            sentences.groupingBy { it.level }.eachCount()
        )
    }

    @Test
    fun everythingIsExplainedAndAppearsInItsSentence() {
        for (s in sentences) {
            assertTrue(s.pt, s.en.isNotBlank() && s.verbs.isNotEmpty())
            val explained = s.verbs.map { it.form to it.why } +
                (s.prepositions + s.conjunctions).map { it.form to it.why }
            for ((form, why) in explained) {
                assertTrue("${s.pt}: $form", why.isNotBlank())
                var from = 0
                for (part in form.split(" ... ")) {
                    val at = s.pt.indexOf(part, from, ignoreCase = true)
                    assertTrue("${s.pt}: $form", at >= 0)
                    from = at + part.length
                }
            }
        }
    }

    @Test
    fun deckShowsEverySentenceBeforeRepeating() {
        var deck = SentenceDeck.of(sentences, Random(1))
        val seen = mutableSetOf<Int>()
        repeat(sentences.size) {
            seen += deck.current!!.id
            deck = deck.another(Random(it))
        }
        assertEquals(sentences.size, seen.size)
    }

    @Test
    fun reshuffleNeverRepeatsTheSentenceOnTheScreen() {
        repeat(200) { seed ->
            val last = SentenceDeck(sentences.take(3), position = 2)
            assertNotEquals(last.current, last.another(Random(seed)).current)
        }
    }

    @Test
    fun explanationStaysOnUntilAnotherSentence() {
        val hidden = SentenceDeck.of(sentences, Random(1))
        assertFalse(hidden.explanationShown)
        val shown = hidden.showExplanation()
        assertTrue(shown.explanationShown)
        assertEquals(shown, shown.showExplanation())
        assertFalse(shown.another().explanationShown)
    }
}
