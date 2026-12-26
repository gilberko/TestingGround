package com.example.arabicapp

import com.example.arabicapp.screens.RandomSentence
import com.example.arabicapp.screens.SENTENCE_LEVELS
import com.example.arabicapp.screens.SentenceDeck
import com.example.arabicapp.screens.atLevels
import com.example.arabicapp.screens.hasLevel
import com.example.arabicapp.screens.parseRandomSentences
import com.example.arabicapp.screens.richText
import com.example.arabicapp.screens.toggleLevel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

class RandomSentencesTest {
    private fun load(dialect: String) =
        parseRandomSentences(File("src/main/assets/random_sentences_$dialect.txt").readText())

    private val palestinian by lazy { load("palestinian") }
    private val lebanese by lazy { load("lebanese") }
    private val both by lazy { palestinian + lebanese }

    private fun RandomSentence.items() = verbs + nouns + adverbs + prepositions + conjunctions + notes
    private fun words(s: String) = Regex("[A-Za-z0-9]+").findAll(s).map { it.value }

    @Test fun eachDialectHas800SentencesInAllLevels() {
        val expected = mapOf("A1" to 160, "A2" to 200, "B1" to 200, "B2" to 160, "C1" to 80)
        assertEquals(SENTENCE_LEVELS, expected.keys.toList())
        for (list in listOf(palestinian, lebanese)) assertEquals(expected, list.groupingBy { it.level }.eachCount())
    }

    @Test fun noDuplicateSentencesWithinADialect() {
        for (list in listOf(palestinian, lebanese)) {
            assertEquals(emptySet<String>(), list.groupBy { it.arabic }.filterValues { it.size > 1 }.keys)
            assertEquals(emptySet<String>(), list.groupBy { it.arabizi }.filterValues { it.size > 1 }.keys)
        }
    }

    @Test fun scriptsAreNotMixed() {
        for (s in both) {
            assertTrue(s.arabic, s.arabic.none { it in 'a'..'z' || it in 'A'..'Z' })
            assertTrue(s.arabizi, s.arabizi.none { it in '\u0600'..'\u06FF' })
            assertTrue(s.english, s.english.none { it in '\u0600'..'\u06FF' })
            assertEquals(s.arabic, s.arabic.split(" ").size, s.arabizi.split(" ").size)
        }
    }

    @Test fun everySentenceIsExplained() {
        for (s in both) assertTrue(s.arabic, s.items().isNotEmpty())
    }

    @Test fun wordsWithEndingsListTheOtherEndings() {
        for (s in both) for (i in s.items()) {
            val hasEnding = "Object: **" in i.text || "Ending: **" in i.text || "+ the ending for" in i.text
            if (hasEnding) assertTrue(i.text, i.rows.any { "ther" in it })
        }
    }

    @Test fun markupIsBalanced() {
        for (s in both) for (i in s.items()) for (t in listOf(i.text) + i.rows) {
            assertTrue(t, "**" !in richText(t).text)
            assertTrue(t, "null" !in t && "  " !in t)
        }
    }

    @Test fun dialectsKeepTheirOwnForms() {
        val palestinianOnly = setOf("biddi", "biddo", "3indi", "3indo", "inno", "illi", "i7na", "humme", "halla2", "mish", "haad", "haay", "3ashaan")
        val lebaneseOnly = setOf("baddi", "baddo", "3ande", "3ando", "enno", "elle", "ne7na", "hinne", "hala2", "mesh", "hayda", "hayde", "kermaal")
        for (s in lebanese) assertTrue(s.arabizi, words(s.arabizi).none { it in palestinianOnly })
        for (s in palestinian) assertTrue(s.arabizi, words(s.arabizi).none { it in lebaneseOnly })
    }

    private fun List<RandomSentence>.adverbsOf(arabizi: String) = single { it.arabizi == arabizi }.adverbs.map { it.text }

    @Test fun adverbsAreExplained() {
        for (list in listOf(palestinian, lebanese)) {
            assertTrue(list.count { it.adverbs.isNotEmpty() } > 200)
            for (level in SENTENCE_LEVELS) assertTrue(level, list.any { it.level == level && it.adverbs.isNotEmpty() })
        }
        for (s in both) for (a in s.adverbs) {
            assertTrue(a.text, "dverb" in a.text)
            val arabizi = a.text.split("**")[3]
            assertTrue("$arabizi: ${s.arabizi}", arabizi in s.arabizi.replace(Regex("[?,.!:;\"]"), ""))
            assertTrue(a.text, a.text.split("**")[1].all { it in '\u0600'..'\u06FF' || it == ' ' })
        }
    }

    @Test fun sameWordIsAnAdverbOnlyWhereItActsAsOne() {
        assertTrue(palestinian.adverbsOf("nimti mnii7?").single().contains("mnii7"))
        assertTrue(palestinian.adverbsOf("ana mnii7, shukran").isEmpty())
        assertTrue(palestinian.adverbsOf("jaarna saakin foo2").single().contains("foo2"))
        assertTrue(palestinian.adverbsOf("il-ktaab juwwa ish-shanTa").isEmpty())
        assertTrue(lebanese.adverbsOf("fetet 3al-ma7all ta es2al 3an es-se3er bass").single().contains("only"))
        assertTrue(lebanese.adverbsOf("el-uuDa zghiire bass mrattabe").isEmpty())
    }

    @Test fun onlyChosenLevelsAreShown() {
        assertTrue(palestinian.atLevels(0).isEmpty())
        val levels = toggleLevel(toggleLevel(0, "A1"), "B2")
        assertEquals(listOf("A1", "B2"), SENTENCE_LEVELS.filter { hasLevel(levels, it) })
        for (list in listOf(palestinian, lebanese)) {
            assertEquals(320, list.atLevels(levels).size)
            assertEquals(setOf("A1", "B2"), list.atLevels(levels).map { it.level }.toSet())
            assertEquals(list, list.atLevels(SENTENCE_LEVELS.fold(0, ::toggleLevel)))
        }
        assertEquals(0, toggleLevel(toggleLevel(0, "C1"), "C1"))
    }

    @Test fun badLineIsReportedWithItsNumber() {
        val good = "A1|ا|a|a||||||"
        assertEquals(1, parseRandomSentences(good).size)
        for (bad in listOf("A1|ا|a|a", "A1|ا|a|a|||||", "A9|ا|a|a||||||", "A1|ا||a||||||")) {
            val e = assertThrows(IllegalArgumentException::class.java) { parseRandomSentences("$good\n$bad") }
            assertTrue(e.message!!, e.message!!.startsWith("Line 2:"))
        }
    }

    @Test fun deckShowsEverythingBeforeRepeating() {
        for (seed in 0L..20L) {
            val deck = SentenceDeck(800, seed)
            for (round in 0..2) assertEquals(800, (0 until 800).map { deck.indexAt(round * 800 + it) }.toSet().size)
        }
    }

    @Test fun deckNeverRepeatsImmediately() {
        for (size in 2..5) for (seed in 0L..200L) {
            val deck = SentenceDeck(size, seed)
            val shown = (0 until size * 6).map { deck.indexAt(it) }
            shown.zipWithNext().forEach { (a, b) -> assertNotEquals("size $size seed $seed $shown", a, b) }
        }
    }

    @Test fun deckIsRestoredFromSeedAndPosition() {
        val deck = SentenceDeck(50, 7)
        val shown = (0 until 160).map { deck.indexAt(it) }
        assertEquals(shown[155], SentenceDeck(50, 7).indexAt(155))
    }
}
