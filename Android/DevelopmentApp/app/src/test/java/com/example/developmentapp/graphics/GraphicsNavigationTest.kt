package com.example.developmentapp.graphics

import android.graphics.Bitmap
import android.graphics.Canvas
import androidx.activity.ComponentActivity
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.hasClickAction
import androidx.compose.ui.test.hasContentDescription
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performScrollToNode
import androidx.compose.ui.test.performSemanticsAction
import androidx.compose.ui.test.performTouchInput
import androidx.compose.ui.test.onLast
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.developmentapp.navigation.AppNavGraph
import com.example.developmentapp.navigation.Screen
import com.example.developmentapp.screens.graphics.GRAPHICS_LESSONS
import com.example.developmentapp.screens.graphics.LessonScreen
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35], qualifiers = "w400dp-h800dp-mdpi")
class GraphicsNavigationTest {
    @get:Rule val rule = createAndroidComposeRule<ComponentActivity>()
    private lateinit var nav: NavHostController

    private fun openHome() {
        rule.setContent { nav = rememberNavController(); AppNavGraph(nav) }
        rule.waitUntil(15_000) { rule.runOnUiThread { nav.currentDestination?.route } == Screen.Home.route }
        rule.waitForIdle()
    }
    private fun route() = rule.runOnUiThread { nav.currentDestination?.route }
    private fun lesson() = rule.runOnUiThread { nav.currentBackStackEntry?.arguments?.getInt("number") }
    private fun button(t: String) = rule.onNode(hasText(t, substring = true) and hasClickAction())
    private fun open(t: String) { button(t).performScrollTo().performClick(); rule.waitForIdle() }
    private fun tap(t: String) { button(t).performClick(); rule.waitForIdle() }
    private fun systemBack() { rule.runOnUiThread { rule.activity.onBackPressedDispatcher.onBackPressed() }; rule.waitForIdle() }

    @Test fun allTwelveButtonsInOrder() {
        openHome(); open("Computer Graphics Minicourse"); assertEquals(Screen.GraphicsCourse.route, route())
        assertEquals((1..12).toList(), GRAPHICS_LESSONS.map { it.number })
        val tops = GRAPHICS_LESSONS.map { l -> button("Lesson ${l.number} - ${l.title}").fetchSemanticsNode().positionInRoot.y }
        assertEquals("buttons are in order", tops.sorted(), tops)
        for (l in GRAPHICS_LESSONS) {
            open("Lesson ${l.number} - ${l.title}"); assertEquals(l.number, lesson())
            rule.onNode(hasText("Lesson ${l.number} of 12")).assertExists(); rule.onNode(hasText(l.title)).assertExists()
            tap("Back to"); assertEquals(Screen.GraphicsCourse.route, route())
        }
        rule.onNode(hasContentDescription("Back")).performClick(); rule.waitForIdle(); assertEquals(Screen.Home.route, route())
    }

    @Test fun nextAndPrevious() {
        openHome(); open("Computer Graphics Minicourse"); open("Lesson 1 - ")
        button("Previous").assertIsNotEnabled()
        for (n in 2..12) { tap("Next"); assertEquals(n, lesson()) }
        button("Next").assertIsNotEnabled(); button("Previous").assertIsEnabled()
        for (n in 11 downTo 1) { tap("Previous"); assertEquals(n, lesson()) }
        tap("Next"); systemBack(); assertEquals("system back returns to the course", Screen.GraphicsCourse.route, route())
        systemBack(); assertEquals(Screen.Home.route, route())
    }

    @Test fun otherHomeButtonsStillWork() {
        openHome()
        for (t in listOf("C/C++", "Rust", "Go", "Python", "Assembly", "Data Structures", "Algorithms", "TCP/IP", "Debugging, Profiling And Tracing", "AI and Neural Networks", "Java", "Databases", "Kotlin And Android", "Web Development", "Unity Tutorial")) {
            rule.onNode(hasText(t) and hasClickAction()).performScrollTo().performClick(); rule.waitForIdle()
            assertNotEquals(t, Screen.Home.route, route()); assertNotEquals(t, Screen.GraphicsCourse.route, route())
            systemBack(); assertEquals(t, Screen.Home.route, route())
        }
    }

    @Config(sdk = [35], qualifiers = "w400dp-h7000dp-mdpi")
    /** Presses Play in every animated tab, checks that a picture changes, and that Pause stops it. */
    @Test fun animationsRunAndStop() {
        var number by androidx.compose.runtime.mutableIntStateOf(8)
        rule.setContent { androidx.compose.runtime.key(number) { LessonScreen(GRAPHICS_LESSONS[number - 1], {}, {}) } }
        val played = ArrayList<String>()
        for (n in 1..12) {
            number = n; rule.waitForIdle()
            for (tab in GRAPHICS_LESSONS[n - 1].tabs) {
                rule.onNode(SemanticsMatcher.expectValue(SemanticsProperties.Role, Role.Tab) and hasText(tab.title)).performScrollTo().performClick(); rule.waitForIdle()
                val plays = rule.onAllNodes(hasText("Play") and hasClickAction())
                for (k in plays.fetchSemanticsNodes().indices) {
                val play = plays[k]
                rule.mainClock.autoAdvance = false
                val before = picture(); play.performSemanticsAction(SemanticsActions.OnClick); run(600); val moved = picture(); rule.onAllNodes(hasText("Pause") and hasClickAction())[0].assertExists()
                assertNotEquals("Lesson $n ${tab.title} does not move", before, moved)
                rule.onAllNodes(hasText("Pause") and hasClickAction())[0].performSemanticsAction(SemanticsActions.OnClick); run(500); val stop = picture()
                run(500); assertEquals("Lesson $n ${tab.title} does not stop", stop, picture())
                rule.mainClock.autoAdvance = true; rule.waitForIdle(); played += "$n ${tab.title}"
                }
            }
        }
        println("PLAYED $played"); assertTrue("$played", played.size >= 6)
    }
    /** Real touches on a phone-sized screen: a demo button and a drag of the inverse kinematics target. */
    @Test fun touchWorks() {
        var number by androidx.compose.runtime.mutableIntStateOf(3)
        rule.setContent { androidx.compose.runtime.key(number) { LessonScreen(GRAPHICS_LESSONS[number - 1], {}, {}) } }
        val list = { rule.onAllNodes(androidx.compose.ui.test.hasScrollToNodeAction()).onLast() }
        list().performScrollToNode(hasText("Next frame"))
        val a = picture(); rule.onNode(hasText("Next frame") and hasClickAction()).performClick(); assertNotEquals("Next frame", a, picture())
        number = 11; rule.waitForIdle()
        rule.onNode(SemanticsMatcher.expectValue(SemanticsProperties.Role, Role.Tab) and hasText("Kinematics")).performScrollTo().performClick(); rule.waitForIdle()
        val figure = hasContentDescription("Illustration: The angles are calculated from the target.")
        list().performScrollToNode(figure)
        val before = picture(); val node = rule.onNode(figure); val k = node.fetchSemanticsNode().size.width / 320f
        node.performTouchInput { down(androidx.compose.ui.geometry.Offset(222 * k, 62 * k)); moveTo(androidx.compose.ui.geometry.Offset(180 * k, 90 * k)); moveTo(androidx.compose.ui.geometry.Offset(140 * k, 60 * k)); up() }
        assertNotEquals("drag", before, picture())
    }

    private fun run(ms: Int) { repeat(ms / 50) { rule.waitForIdle(); rule.mainClock.advanceTimeBy(50) }; rule.waitForIdle() }

    private fun picture(): List<Int> {
        rule.waitForIdle()
        val v = rule.activity.window.decorView; val b = Bitmap.createBitmap(v.width, v.height, Bitmap.Config.ARGB_8888); rule.runOnUiThread { v.draw(Canvas(b)) }
        return rule.onAllNodesWithTag("figure").fetchSemanticsNodes().map { n -> val r = n.boundsInRoot; val h = r.height.toInt().coerceAtMost(b.height - r.top.toInt()); val w = r.width.toInt(); if (h <= 0 || w <= 0) 0 else IntArray(w * h).also { b.getPixels(it, 0, w, r.left.toInt(), r.top.toInt(), w, h) }.contentHashCode() }
    }
}
