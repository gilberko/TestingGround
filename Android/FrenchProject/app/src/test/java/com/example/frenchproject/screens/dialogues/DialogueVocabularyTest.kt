package com.example.frenchproject.screens.dialogues

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class DialogueVocabularyTest {
    private val dialogues = mapOf(
        "directions" to (directionsFrench to directionsVocabulary),
        "airport" to (airportFrench to airportVocabulary),
        "garage" to (garageFrench to garageVocabulary),
        "restaurant" to (restaurantFrench to restaurantVocabulary),
        "coffee" to (coffeeFrench to coffeeVocabulary),
        "school" to (schoolFrench to schoolVocabulary),
        "job" to (jobFrench to jobVocabulary),
        "vacation" to (vacationFrench to vacationVocabulary),
        "intro" to (introFrench to introVocabulary),
        "bugs" to (bugFrench to bugsVocabulary)
    )

    @Test
    fun everyFormOccursInItsDialogue() {
        val missing = dialogues.flatMap { (name, dialogue) ->
            val (lines, words) = dialogue
            val text = lines.joinToString("\n")
            words.flatMap { word -> word.forms.flatMap { it.first.split(", ") } }
                .filterNot { form ->
                    Regex("(?<!\\p{L})${Regex.escape(form)}(?!\\p{L})", RegexOption.IGNORE_CASE).containsMatchIn(text)
                }
                .map { "$name: $it" }
        }
        assertEquals(emptyList<String>(), missing)
    }

    @Test
    fun wordsAreCompleteAndNotRepeated() {
        dialogues.forEach { (name, dialogue) ->
            val words = dialogue.second
            assertTrue(name, words.all { it.french.isNotBlank() && it.english.isNotBlank() })
            assertEquals(name, words.size, words.map { it.kind to it.french }.toSet().size)
            assertTrue(name, words.filter { it.kind == 'V' }.all { verb -> verb.forms.all { it.second.isNotEmpty() } })
        }
    }

    @Test
    fun allSixListsAreShownInOrder() {
        dialogues.forEach { (name, dialogue) ->
            assertEquals(
                name,
                listOf("Nouns", "Adverbs", "Adjectives", "Conjunctions", "Prepositions", "Verbs"),
                vocabularySections(dialogue.second).map { it.title }
            )
        }
        assertTrue(vocabularySections(emptyList()).all { it.intro == "None in this dialogue." })
    }
}
