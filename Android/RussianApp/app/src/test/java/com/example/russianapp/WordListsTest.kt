package com.example.russianapp

import com.example.russianapp.screens.confusingConjunctionPairs
import com.example.russianapp.screens.conjunctionSections
import com.example.russianapp.screens.houseNounLists
import com.example.russianapp.screens.houseActionLists
import com.example.russianapp.screens.mindSections
import com.example.russianapp.screens.mindTypes
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class WordListsTest {

    private val mixedAlphabets = Regex("[A-Za-z][\\u0400-\\u04FF]|[\\u0400-\\u04FF][A-Za-z]")
    private val latin = Regex("[A-Za-z]")
    private val mindEntries = mindSections.flatMap { it.second }
    private val allConjunctionSections = conjunctionSections + confusingConjunctionPairs

    @Test
    fun conjunctions_requestedOnesArePresent() {
        val words = conjunctionSections.flatMap { it.entries }.map { it.prep }
        listOf(
            "если", "хотя", "несмотря на то что", "несмотря на", "однако", "кроме того", "более того",
            "поэтому", "тем не менее", "из-за этого", "из-за", "благодаря", "в связи с"
        ).forEach { assertTrue(it, it in words) }
    }

    @Test
    fun conjunctions_areWellFormed() {
        allConjunctionSections.forEach { section ->
            assertEquals(section.title, section.entries.size, section.entries.map { it.prep }.toSet().size)
            section.entries.forEach { e ->
                listOf(e.prep, e.case, e.english, e.russian).forEach { assertTrue(e.toString(), it.isNotBlank()) }
                assertFalse(e.prep, latin.containsMatchIn(e.prep))
                e.russian.lines().forEach { assertTrue(it, " — " in it) }
                assertFalse(e.toString(), mixedAlphabets.containsMatchIn(e.toString()))
            }
            assertFalse(section.title, mixedAlphabets.containsMatchIn(section.note.orEmpty()))
        }
    }

    @Test
    fun mind_requestedTermsArePresent() {
        val english = mindEntries.map { it.english.lowercase() }
        listOf(
            "psychologist", "psychiatrist", "patient (male)", "patient (female)", "therapist",
            "mentor (male)", "mentor (female)", "insane", "sane", "normal", "disorder", "ocd", "adhd",
            "anxiety", "thoughts", "beliefs", "habits", "reaction", "fear", "happiness", "depression",
            "sad", "sadness", "happy", "confused", "confusion", "obsession", "mental", "perception",
            "memory", "to remember", "to forget", "therapy", "therapy session", "treatment",
            "prescription", "pills", "courage", "issue", "to resolve", "to solve", "unresolved",
            "to function", "behavior", "to behave", "acceptance", "to accept", "to disagree", "choice",
            "to choose", "catatonic", "breathing", "focus", "meditation", "hypnosis", "to hypnotise",
            "hypnotherapy"
        ).forEach { term ->
            val found = english.any { e -> e.split(" / ").any { it == term || it.startsWith("$term (") } }
            assertTrue("missing: $term", found)
        }
    }

    @Test
    fun house_requestedTermsArePresent() {
        val english = (houseNounLists.flatten() + houseActionLists).map { it.english }
        listOf(
            "to buy", "to rent", "to sell", "real estate", "real estate agent", "floor", "roof", "ceiling",
            "ground floor", "first floor", "second floor", "third floor", "living room", "bedroom",
            "wardrobe", "cabinet", "attic", "cupboard", "lamp", "rug", "mortgage", "chimney", "basement",
            "bed linen", "pillow", "blanket", "duvet", "wall", "corridor"
        ).forEach { term ->
            val found = english.any { e -> e.split(" / ").any { it == term || it.startsWith("$term (") } }
            assertTrue("missing: $term", found)
        }
    }

    @Test
    fun house_isWellFormed() {
        houseNounLists.flatten().forEach { assertTrue(it.toString(), it.gender in setOf("m", "f", "n", "pl")) }
        houseActionLists.forEach {
            assertEquals(it.toString(), "verb", it.gender)
            assertTrue(it.toString(), it.note.startsWith("pf: "))
        }
        (houseNounLists.flatten() + houseActionLists).forEach { e ->
            assertTrue(e.toString(), e.english.isNotBlank() && e.russian.isNotBlank())
            assertFalse(e.toString(), latin.containsMatchIn(e.russian))
            assertFalse(e.toString(), mixedAlphabets.containsMatchIn(e.toString()))
        }
    }

    @Test
    fun mind_isWellFormed() {
        mindSections.forEach { (title, entries) ->
            assertEquals(title, entries.size, entries.map { it.english }.toSet().size)
            assertEquals(title, entries.size, entries.map { it.russian }.toSet().size)
        }
        mindEntries.forEach { e ->
            assertTrue(e.toString(), e.english.isNotBlank() && e.russian.isNotBlank())
            assertTrue(e.toString(), e.type in mindTypes)
            assertFalse(e.toString(), latin.containsMatchIn(e.russian))
            assertFalse(e.toString(), mixedAlphabets.containsMatchIn(e.toString()))
            if (e.type == "adj") assertTrue(e.toString(), " / " in e.russian)
        }
    }
}
