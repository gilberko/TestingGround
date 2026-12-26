package com.example.app2.screens

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.text.Normalizer

class ConversationVocabularyTest {
    private fun text(sections: List<ConversationSection>) = sections.flatMap { it.lines }.joinToString("\n") { it.pt }

    private val conversations = mapOf(
        "directions" to (text(conversationSections) to directionsVocab),
        "restaurant" to (text(restaurantSections) to restaurantVocab),
        "job" to (text(jobApplicationSections) to jobApplicationVocab),
        "airport" to (text(airportSections) to airportVocab),
        "school" to (schoolLines.joinToString("\n") { it.pt } to schoolVocab),
        "work" to (text(workMeetingSections) to workMeetingVocab),
        "casual" to (text(casualMeetingSections) to casualMeetingVocab),
        "realEstate" to (text(realEstateSections) to realEstateVocab),
        "lottery" to (text(lotterySections) to lotteryVocab)
    )

    private fun ConversationVocab.wordLists() = listOf(nouns, adjectives, adverbs, prepositions, conjunctions)

    private fun String.hasWord(word: String) =
        Regex("(?<!\\p{L})" + Regex.escape(word) + "(?!\\p{L})", RegexOption.IGNORE_CASE).containsMatchIn(this)

    private fun String.plain() =
        Normalizer.normalize(lowercase(), Normalizer.Form.NFD).replace(Regex("\\p{M}"), "")

    private fun assertNone(problems: List<String>) = assertTrue(problems.joinToString("\n"), problems.isEmpty())

    @Test
    fun everyTypeOfWordIsPresentWithMeaningsAndNoDuplicates() {
        for ((name, c) in conversations) {
            val vocab = c.second
            assertTrue(name, vocab.verbs.isNotEmpty() && vocab.verbs.all { it.infinitive.isNotBlank() && it.meaning.isNotBlank() })
            assertEquals(name, vocab.verbs.size, vocab.verbs.map { it.form.lowercase() to it.tense }.toSet().size)
            for (list in vocab.wordLists()) {
                assertTrue(name, list.isNotEmpty() && list.all { it.pt.isNotBlank() && it.en.isNotBlank() })
                assertEquals(name, list.size, list.map { it.pt }.toSet().size)
            }
        }
    }

    @Test
    fun verbFormsAreInTheDialogue() = assertNone(
        conversations.flatMap { (name, c) ->
            c.second.verbs.flatMap { it.form.split(" / ") }.filterNot { c.first.hasWord(it) }.map { "$name: $it" }
        }
    )

    @Test
    fun wordsAreInTheDialogue() = assertNone(
        conversations.flatMap { (name, c) ->
            val (dialogue, vocab) = c
            // Nouns and adjectives may be inflected, so compare the start of the word only (mês / meses, azul / azuis)
            val inflected = (vocab.nouns.map { it.pt.substringAfter(' ') } + vocab.adjectives.map { it.pt })
                .filterNot { it.startsWith("bom") }
                .filterNot { Regex("(?<!\\p{L})" + it.plain().take(3)).containsMatchIn(dialogue.plain()) }
            val contracted = setOf("a", "de", "em", "por", "perto de", "antes de", "acima de", "a partir de")
            val fixed = (vocab.adverbs + vocab.prepositions + vocab.conjunctions).map { it.pt }
                .filterNot { it in contracted || dialogue.hasWord(it) }
            (inflected + fixed).map { "$name: $it" }
        }
    )

    @Test
    fun requestedPsychologyTermsArePresent() {
        val english = mindPsychologyCategories.flatMap { it.entries }.joinToString("\n") { it.en + " " + it.note }
        val requested = listOf(
            "mind", "perception", "thought", "feeling", "emotion", "anger", "fear", "anxiety", "anxious", "happy",
            "happiness", "sad", "sadness", "terror", "horror", "obsession", "excitement", "to be excited", "therapy",
            "psychologist", "psychiatrist", "therapist", "therapy session", "issues", "to resolve", "memories", "beliefs",
            "habits", "cognitive", "cognitive dissonance", "to disagree", "confusion", "to function", "catatonic", "sleepy",
            "rational", "irrational", "crazy", "sane", "disorder", "OCD", "ADHD", "prescription", "pills", "meditation",
            "to focus", "breathing", "persuasion", "to persuade", "to confuse", "to convince", "to remember", "to forget",
            "unresolved issues", "patient", "treatment", "aggressive", "to react", "reaction", "to neglect", "behaviour",
            "to behave"
        )
        assertNone(requested.filterNot { english.hasWord(it) })
    }
}
