package com.example.app2.quiz

import com.example.app2.data.model.ExplainedSentence
import com.example.app2.screens.adverbExplanations
import com.example.app2.screens.conjunctionTypes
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
                s.verbs.map { it.form to it.meaning } +
                s.nouns.map { it.form to it.meaning } +
                s.adjectives.map { it.form to it.meaning } +
                s.adverbs.map { it.form to it.meaning } +
                s.prepositions.map { it.form to it.why } +
                s.conjunctions.map { it.form to it.why } +
                s.conjunctions.map { it.form to it.meaning }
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
    fun nounsAdjectivesAdverbsAndConjunctionsAreComplete() {
        for (s in sentences) {
            s.nouns.forEach { assertTrue("${s.pt}: ${it.form}", it.singular.isNotBlank() && it.gender.isNotBlank()) }
            s.adjectives.forEach { assertTrue("${s.pt}: ${it.form}", it.masculine.isNotBlank() && it.why.isNotBlank()) }
            s.conjunctions.forEach { assertTrue("${s.pt}: ${it.form} ${it.type}", it.type in conjunctionTypes) }
            s.adverbs.forEach { assertTrue("${s.pt}: ${it.form} ${it.type}", it.type in adverbExplanations) }
        }
    }

    @Test
    fun deckHasOnlyTheSelectedLevels() {
        assertEquals(sentences.map { it.level }.toSet(), SentenceDeck.LEVELS.toSet())
        val deck = SentenceDeck.ofLevels(sentences, setOf("A1", "C1"), Random(1))
        assertEquals(240, deck.cards.size)
        assertEquals(setOf("A1", "C1"), deck.cards.map { it.level }.toSet())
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
