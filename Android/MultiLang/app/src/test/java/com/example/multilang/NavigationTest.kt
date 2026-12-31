package com.example.multilang

import android.graphics.Bitmap
import android.graphics.Canvas
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode
import java.io.File

/** Clicks through the real app. Pictures of the screens go to app/build/screenshots. */
@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = [35], qualifiers = "w411dp-h891dp-xhdpi")
class NavigationTest {
    @get:Rule
    val app = createAndroidComposeRule<MainActivity>()

    private fun click(text: String) = app.onNodeWithText(text).performScrollTo().performClick()

    private fun see(text: String) = app.onNodeWithText(text).assertExists()

    private fun waitFor(text: String) = app.waitUntil(10_000) {
        app.onAllNodesWithText(text).fetchSemanticsNodes().isNotEmpty()
    }

    private fun back() {
        app.activityRule.scenario.onActivity { it.onBackPressedDispatcher.onBackPressed() }
        app.waitForIdle()
    }

    private fun picture(name: String) {
        app.waitForIdle()
        val file = File("build/screenshots/$name.png").apply { parentFile!!.mkdirs() }
        app.runOnUiThread {
            val window = app.activity.window.decorView
            val bitmap = Bitmap.createBitmap(window.width, window.height, Bitmap.Config.ARGB_8888)
            window.draw(Canvas(bitmap))
            file.outputStream().use { bitmap.compress(Bitmap.CompressFormat.PNG, 100, it) }
        }
    }

    private fun openPart(title: String) {
        click("Italian")
        click("Mini Course")
        waitFor(title)
        click(title)
    }

    @Test
    fun browsesTheCourse() {
        picture("1_home")
        click("Italian")
        picture("2_italian")
        click("Mini Course")
        waitFor("Part 8 – Advanced Sentence Construction")
        picture("3_course")
        click("Part 1 – Italian Fundamentals")
        picture("4_part")
        click("1. Alphabet and Pronunciation")
        app.onNodeWithText("Previous Lesson").assertIsNotEnabled()
        picture("5_introduction")
        listOf("Rules", "Tables", "Examples", "Transformations", "Common Mistakes", "Exercises", "Summary")
            .forEachIndexed { i, tab ->
                click(tab)
                picture("${i + 6}_${tab.lowercase().replace(' ', '_')}")
            }
        app.onNodeWithText("Next Lesson").performClick()
        see("2. Greetings and Basic Expressions")

        // Back goes up one level at a time.
        back()
        see("Part 1 – Italian Fundamentals")
        back()
        see("Italian Mini Course")
        back()
        see("Mini Course")
        back()
        see("Korean")
        see("European Portuguese")
    }

    @Test
    fun reviewsInEveryLanguage() {
        click("Spanish")
        click("Mini Course")
        waitFor("Part 1 – Alphabet, Nouns and Simple Sentences")
        click("Part 1 – Alphabet, Nouns and Simple Sentences")
        click("4. Basic Sentence Structure")
        click("Rules")
        picture("es_slots")
        click("Exercises")
        picture("es_exercises")
        click("Review")
        picture("es_review")
        back()
        click("Part 1 Review")
        picture("es_part_review")
    }

    private fun openLesson(language: String, part: String, lesson: String) {
        click(language)
        click("Mini Course")
        waitFor(part)
        click(part)
        click(lesson)
    }

    @Test
    fun coloursGermanCases() {
        openLesson("German", "Part 2 – Basic Cases and Present Tense", "16. Dative Case")
        click("Rules")
        picture("de_rules")
        click("Tables")
        picture("de_tables")
        click("Examples")
        picture("de_examples")
    }

    @Test
    fun showsFrench() {
        openLesson("French", "Part 1 – Alphabet, Pronunciation and Fundamentals", "5. Greetings and Basic Expressions")
        click("Dialogue")
        picture("fr_dialogue")
        click("Exercises")
        picture("fr_exercises")
    }

    @Test
    fun showsPortuguese() {
        openLesson("European Portuguese", "Part 5 – Objects, Pronouns and Reflexive Verbs", "51. Combined Object Pronouns")
        click("Rules")
        picture("pt_rules")
        click("Tables")
        picture("pt_tables")
        click("Common Mistakes")
        picture("pt_mistakes")
    }

    @Test
    fun showsRussian() {
        openLesson("Russian", "Part 4 – Past, Future, Aspect and Motion", "42. Motion Verbs – Walking")
        click("Rules")
        picture("ru_rules")
        click("Tables")
        picture("ru_tables")
        click("Examples")
        picture("ru_examples")
        click("Exercises")
        picture("ru_exercises")
    }

    @Test
    fun showsBulgarian() {
        openLesson("Bulgarian", "Part 5 – Object Pronouns, Reflexives and Clitics", "67. Clitic Placement")
        click("Rules")
        picture("bg_rules")
        click("Tables")
        picture("bg_tables")
        click("Examples")
        picture("bg_examples")
        click("Exercises")
        picture("bg_exercises")
    }

    @Test
    fun showsCzech() {
        openLesson("Czech", "Part 2 – Present Tense and Seven Cases", "15. Present Tense – Regular Verbs")
        click("Rules")
        picture("cs_rules")
        click("Tables")
        picture("cs_tables")
    }

    @Test
    fun showsPolish() {
        openLesson("Polish", "Part 2 – Present Tense, Cases and Everyday Grammar", "20. Genitive Case")
        click("Rules")
        picture("pl_rules")
        click("Tables")
        picture("pl_tables")
    }

    @Test
    fun showsRomanian() {
        openLesson("Romanian", "Part 2 – Present Tense, Cases and Everyday Grammar", "23. Demonstratives")
        click("Rules")
        picture("ro_rules")
    }

    @Test
    fun showsDanish() {
        openLesson("Danish", "Part 4 – Word Order, Prepositions and Clause Linking", "42. Subordinate Word Order")
        click("Rules")
        picture("da_rules")
    }

    @Test
    fun showsSwedish() {
        openLesson("Swedish", "Part 4 – Word Order, Prepositions and Connections", "42. Subordinate Clauses (BIFF)")
        click("Rules")
        picture("sv_rules")
    }

    @Test
    fun showsFinnish() {
        openLesson("Finnish", "Part 2 – Noun Cases and Present Tense", "19. Negation")
        click("Rules")
        picture("fi_rules")
    }

    @Test
    fun showsHungarian() {
        openLesson("Hungarian", "Part 2 – Noun Suffixes, Present and Everyday Grammar", "18. Present – Definite Conjugation")
        click("Rules")
        picture("hu_rules")
    }

    @Test
    fun showsMaltese() {
        openLesson("Maltese", "Part 5 – Objects, Reflexives and Verb Derivation", "61. Combined Object Suffixes")
        click("Rules")
        picture("mt_rules")
    }

    @Test
    fun showsYiddish() {
        openLesson("Yiddish", "Part 2 – Basic Sentences and Nouns", "10. Greetings and Introductions")
        click("Rules")
        picture("yi_rules")
        click("Tables")
        picture("yi_tables")
        click("Dialogue")
        picture("yi_dialogue")
        click("Common Mistakes")
        picture("yi_mistakes")
        click("Exercises")
        picture("yi_exercises")
    }

    @Test
    fun showsGreek() {
        openLesson("Greek", "Part 1 – Alphabet, Pronunciation and Fundamentals", "3. Vowel and Consonant Combinations")
        click("Rules")
        picture("el_rules")
        click("Dialogue")
        picture("el_dialogue")
        click("Exercises")
        picture("el_exercises")
    }

    @Test
    fun showsChinese() {
        openLesson("Chinese", "Part 4 – Modifiers, Particles and Connecting Sentences", "41. Potential Complements")
        listOf("Rules", "Tables", "Examples", "Exercises").forEach {
            click(it)
            picture("zh_" + it.lowercase())
        }
    }

    @Test
    fun showsPalestinianArabic() {
        openLesson("Palestinian Arabic", "Part 6 – Objects, Reflexive and Derived Verbs", "61. Combined Objects")
        listOf("Rules", "Tables", "Examples", "Common Mistakes", "Exercises").forEach {
            click(it)
            picture("ar_" + it.lowercase().replace(' ', '_'))
        }
    }

    @Test
    fun answersExercises() {
        openPart("Part 1 – Italian Fundamentals")
        click("1. Alphabet and Pronunciation")
        click("Exercises")
        click("cena")
        app.onNodeWithText("✗ cena").assertExists()
        app.onNodeWithText("✓ chiesa").assertExists()
        app.onAllNodesWithText("Show Answer")[0].performScrollTo().performClick()
        see("Hide Answer")
        picture("13_answers")

        // The answers are still there after looking at another tab.
        click("Rules")
        click("Exercises")
        see("✗ cena")
        see("Hide Answer")
    }

    @Test
    fun nextLessonCrossesParts() {
        openPart("Part 1 – Italian Fundamentals")
        click("10. Numbers and Ordinals")
        click("Tables")
        picture("14_wide_table")
        app.onNodeWithText("Next Lesson").performClick()
        see("11. To Have – Avere")
        back()
        see("Part 2 – Basic Grammar and Present Tense")
    }

    @Test
    fun lastLessonHasNoNext() {
        openPart("Part 8 – Advanced Sentence Construction")
        click("64. Putting Everything Together")
        app.onNodeWithText("Next Lesson").assertIsNotEnabled()
    }
}
