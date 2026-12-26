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
    fun everyVerbHasAMeaning() {
        // lze / nelze has no infinitive; its line already explains the meaning.
        val pattern = Regex("""[^:]+: infinitive( [^(),;]+)? \([^()]+\)([,;].*)?|(?:lze|Nelze): .*meaning.*""")
        assertEquals(emptyList<String>(), sentences.flatMap { it.verbs }.filterNot { pattern.matches(it) })
    }

    @Test
    fun nounsAreWellFormedAndOccurInTheSentence() {
        val pattern = Regex(
            """([^:;]+): [^;]+; (?:masculine animate|masculine inanimate|feminine|neuter), """ +
                """(?:singular|plural only|plural(?: \([^()]+\))?)(?:; here: (.+))?"""
        )
        val bad = sentences.flatMap { s ->
            val words = Regex("""[\p{L}\d-]+""").findAll(s.czech.lowercase()).map { it.value }.toSet()
            s.nouns.filterNot { noun ->
                val match = pattern.matchEntire(noun)
                match != null && match.groupValues[2].ifEmpty { match.groupValues[1] }.lowercase() in words
            }
        }
        assertEquals(emptyList<String>(), bad)
        assertTrue(sentences.count { it.nouns.isNotEmpty() } > 600)
    }

    @Test
    fun adjectivesAndAdverbsAreWellFormedAndOccurInTheSentence() {
        val adjective = Regex(
            """[^:;]+: [^;]+; (?:masculine animate|masculine inanimate|feminine|neuter) (?:singular|plural), """ +
                """(?:nominative|genitive|dative|accusative|vocative|locative|instrumental)(?:; .+)?; here: ([^:;]+)"""
        )
        val adverb = Regex("""([^:;]+): [^;]+(?:; .+)?""")
        val bad = sentences.flatMap { s ->
            val words = Regex("""[\p{L}\d-]+""").findAll(s.czech.lowercase()).joinToString(" ", " ", " ") { it.value }
            fun wrong(lines: List<String>, pattern: Regex) = lines.filterNot { line ->
                val match = pattern.matchEntire(line)
                match != null && " ${match.groupValues[1]} " in words
            }
            wrong(s.adjectives, adjective) + wrong(s.adverbs, adverb)
        }
        assertEquals(emptyList<String>(), bad)
        assertEquals(emptyList<String>(), sentences.filter { s ->
            (s.adjectives + s.adverbs).let { it.size != it.toSet().size }
        }.map { it.czech })
        assertTrue(sentences.count { it.adjectives.isNotEmpty() } > 200)
        assertTrue(sentences.count { it.adverbs.isNotEmpty() } > 200)
    }

    @Test
    fun linesAreShownWithTheSingularAndGender() {
        assertEquals(
            "bratry → singular: bratr (masculine animate) – brother; plural in this sentence",
            nounLine("bratr: brother; masculine animate, plural; here: bratry")
        )
        assertEquals(
            "čas → singular: čas (masculine inanimate) – time; singular in this sentence",
            nounLine("čas: time; masculine inanimate, singular")
        )
        assertEquals(
            "dveře (feminine) – door; plural only, no singular",
            nounLine("dveře: door; feminine, plural only")
        )
        assertEquals(
            "brýlí → basic form: brýle (feminine) – glasses; plural only, no singular",
            nounLine("brýle: glasses; feminine, plural only; here: brýlí")
        )
        assertEquals(
            "děti → singular: dítě (neuter) – child; plural in this sentence (děti, feminine in the plural)",
            nounLine("dítě: child; neuter, plural (děti, feminine in the plural); here: děti")
        )
        assertEquals(
            "hezké → masculine singular: hezký – nice; here neuter singular, nominative",
            adjectiveLine("hezký: nice; neuter singular, nominative; here: hezké")
        )
        assertEquals(
            "lepší → masculine singular: lepší – better; here feminine singular, accusative; comparative of dobrý",
            adjectiveLine("lepší: better; feminine singular, accusative; comparative of dobrý; here: lepší")
        )
        assertEquals("česky – in Czech; from český", adverbLine("česky: in Czech; from český"))
        assertEquals("dnes – today", adverbLine("dnes: today"))
    }

    @Test
    fun levelFilterAndDeckUseOnlyTheChosenLevels() {
        val indices = indicesForLevels(sentences, setOf("A1", "B2"))
        assertEquals(320, indices.size)
        assertEquals(setOf("A1", "B2"), indices.map { sentences[it].level }.toSet())
        assertEquals(emptyList<Int>(), indicesForLevels(sentences, emptySet()))

        val random = Random(1)
        var deck = SentenceDeck.create(indices, random)
        repeat(2) {
            val seen = mutableSetOf<Int>()
            repeat(indices.size) { seen += deck.current; deck = deck.next(random) }
            assertEquals(indices.toSet(), seen)
        }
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
            var deck = SentenceDeck.create(listOf(0, 1, 2, 3, 4), random)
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
