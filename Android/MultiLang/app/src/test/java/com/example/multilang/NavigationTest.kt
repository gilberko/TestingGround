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

    @Test
    fun otherLanguagesAreNotAvailable() {
        click("Spanish")
        see("Not Available Yet")
        app.onNodeWithText("Back").performClick()
        see("Italian")
    }
}
