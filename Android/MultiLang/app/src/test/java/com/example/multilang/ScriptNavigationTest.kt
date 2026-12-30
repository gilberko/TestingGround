package com.example.multilang

import android.graphics.Bitmap
import android.graphics.Canvas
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

/** The parts of the app that only courses with a romanization have. Pictures go to app/build/screenshots. */
@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = [35], qualifiers = "w411dp-h891dp-xhdpi")
class ScriptNavigationTest {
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

    private fun openLesson(language: String, part: String, lesson: String) {
        click(language)
        click("Mini Course")
        waitFor(part)
        click(part)
        click(lesson)
    }

    private fun pictures(name: String, vararg tabs: String) = tabs.forEach {
        click(it)
        picture("${name}_${it.lowercase().replace(' ', '_')}")
    }

    @Test
    fun korean() {
        openLesson("Korean", "Part 1 – Hangul and Pronunciation", "2. Basic Vowels")
        pictures("ko2", "Introduction", "Rules", "Tables", "Examples", "Dialogue", "Exercises", "Review")

        // Without the romanization, and with it again.
        click("Examples")
        see("eomeoni")
        app.onNodeWithText("Hide abc").performClick()
        app.onNodeWithText("eomeoni").assertDoesNotExist()
        picture("ko2_hidden")
        app.onNodeWithText("Show abc").performClick()
        see("eomeoni")

        back()
        picture("ko_part")
        click("Part 1 Review")
        picture("ko_part_review")
        back()
        see("Part 1 – Hangul and Pronunciation")
    }

    @Test
    fun japanese() {
        openLesson("Japanese", "Part 1 – Kana and Pronunciation", "2. Hiragana – Basic Sounds")
        pictures("ja2", "Introduction", "Rules", "Tables", "Examples", "Exercises")
        app.onNodeWithText("nu").assertDoesNotExist()
        click("ぬ")
        see("✓ nu")
        back()
        click("9. Introduction to Kanji (Optional)")
        pictures("ja9", "Rules", "Examples")
        back()
        click("Part 1 Review")
        picture("ja_part_review")
    }

    @Test
    fun laterLessons() {
        openLesson("Japanese", "Part 3 – Verbs, Adjectives and Everyday Speech", "29. The Te-form")
        pictures("ja29", "Rules", "Tables", "Transformations", "Common Mistakes")
    }

    @Test
    fun laterKoreanLessons() {
        openLesson("Korean", "Part 3 – Numbers, Present Tense and Everyday Speech", "27. Speech Levels")
        pictures("ko27", "Rules", "Tables", "Dialogue", "Common Mistakes")
    }
}
