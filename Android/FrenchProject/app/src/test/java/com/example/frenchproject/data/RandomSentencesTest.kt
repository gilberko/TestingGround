package com.example.frenchproject.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

class RandomSentencesTest {
    private val sentences = parseExplainedSentences(File("src/main/assets/random_sentences.txt").readText())

    @Test
    fun has800UniqueSentencesWithPlannedLevels() {
        assertEquals(800, sentences.size)
        assertEquals(800, sentences.map { it.french }.toSet().size)
        assertEquals(
            mapOf("A1" to 170, "A2" to 180, "B1" to 180, "B2" to 150, "C1" to 120),
            sentences.groupingBy { it.level }.eachCount()
        )
    }

    @Test
    fun everySentenceIsExplained() = sentences.forEach { s ->
        assertTrue(s.french, s.ofKind('V').isNotEmpty())
        s.words.forEach { w -> assertTrue("${s.french}: $w", w.form.isNotBlank() && w.fields.all { it.isNotBlank() }) }
        s.ofKind('N').forEach { w ->
            assertTrue("${s.french}: $w", w.fields[1] in setOf("masculine", "feminine", "masculine or feminine"))
        }
    }

    @Test
    fun everyQuotedFormOccursInItsSentence() = sentences.forEach { s ->
        s.words.forEach { w ->
            var from = 0
            w.form.split(" … ").forEach { part ->
                val at = s.french.indexOf(part, from, ignoreCase = true)
                assertTrue("${s.french}: ${w.form}", at >= 0)
                from = at + part.length
            }
        }
    }

    @Test
    fun deckShowsEachSentenceOnceThenReshuffles() {
        val levels = setOf("A1", "C1")
        val size = 290
        val shown = (0 until size * 2).map { sentenceIndexAt(sentences, levels, 42L, it) }
        assertTrue(shown.all { sentences[it].level in levels })
        assertEquals(size, shown.take(size).toSet().size)
        assertEquals(size, shown.drop(size).toSet().size)
        assertNotEquals(shown.take(size), shown.drop(size))
    }

    @Test
    fun newRoundNeverRepeatsTheLastSentence() {
        val few = sentences.take(3)
        for (seed in 0L until 200L) {
            val shown = (0 until 12).map { sentenceIndexAt(few, setOf("A1"), seed, it) }
            shown.zipWithNext().forEach { (a, b) -> assertNotEquals(a, b) }
        }
    }
}
