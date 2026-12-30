package com.example.developmentapp.graphics

import android.graphics.Bitmap
import android.graphics.Canvas
import androidx.activity.ComponentActivity
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.unit.Density
import androidx.navigation.compose.rememberNavController
import com.example.developmentapp.navigation.AppNavGraph
import com.example.developmentapp.screens.graphics.GRAPHICS_LESSONS
import com.example.developmentapp.screens.graphics.GraphicsCourseScreen
import com.example.developmentapp.screens.graphics.LessonScreen
import java.io.File
import java.io.FileOutputStream
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

/** Small phone with text enlarged by 1.5. The pictures are for looking at; the test fails if a tab cannot be shown. */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35], qualifiers = "w360dp-h2400dp-mdpi")
class LargeTextTest {
    @get:Rule val rule = createAndroidComposeRule<ComponentActivity>()

    @Test fun allLessons() {
        var n by mutableIntStateOf(1)
        rule.setContent { Big(1.5f) { key(n) { LessonScreen(GRAPHICS_LESSONS[n - 1], {}, {}) } } }
        for (l in GRAPHICS_LESSONS) {
            n = l.number; rule.waitForIdle()
            l.tabs.forEachIndexed { i, t ->
                rule.onNode(SemanticsMatcher.expectValue(SemanticsProperties.Role, Role.Tab) and hasText(t.title)).performScrollTo().performClick(); rule.waitForIdle()
                if (i == l.number % 4) save("B%02d".format(l.number))
            }
        }
    }

    @Test fun courseScreenLarge() { rule.setContent { Big(1.5f) { GraphicsCourseScreen({}, {}) } }; save("B_course") }
    @Test @Config(qualifiers = "w400dp-h1100dp-mdpi") fun courseScreen() { rule.setContent { GraphicsCourseScreen({}, {}) }; save("A_course") }
    @Test @Config(qualifiers = "w400dp-h1100dp-mdpi") fun home() {
        rule.setContent { AppNavGraph(rememberNavController()) }
        rule.waitUntil(15_000) { rule.onAllNodes(hasText("Computer Graphics Minicourse")).fetchSemanticsNodes().isNotEmpty() }
        rule.mainClock.advanceTimeBy(1000); save("A_home")
    }

    @Composable private fun Big(k: Float, body: @Composable () -> Unit) = CompositionLocalProvider(LocalDensity provides Density(LocalDensity.current.density, k), content = body)
    private fun save(name: String) {
        rule.waitForIdle(); val v = rule.activity.window.decorView; val b = Bitmap.createBitmap(v.width, v.height, Bitmap.Config.ARGB_8888)
        rule.runOnUiThread { v.draw(Canvas(b)) }
        val f = File("build/course-shots").apply { mkdirs() }.resolve("$name.png"); FileOutputStream(f).use { b.compress(Bitmap.CompressFormat.PNG, 100, it) }
    }
}
