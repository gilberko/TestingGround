package com.example.developmentapp.graphics

import android.graphics.Bitmap
import android.graphics.Canvas
import androidx.activity.ComponentActivity
import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.semantics.getOrNull
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performSemanticsAction
import com.example.developmentapp.screens.graphics.GRAPHICS_LESSONS
import com.example.developmentapp.screens.graphics.LessonScreen
import java.io.File
import java.io.FileOutputStream
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

/** One very tall screen per tab, so the whole tab is composed and captured at once. */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35], qualifiers = "w400dp-h7000dp-mdpi")
abstract class CourseTestBase {
    @get:Rule val rule = createAndroidComposeRule<ComponentActivity>()

    /** Opens every tab, saves a picture of it, checks the text and moves every slider. */
    protected fun checkLesson(number: Int) {
        val lesson = GRAPHICS_LESSONS.first { it.number == number }
        rule.setContent { LessonScreen(lesson, {}, {}) }
        val dir = File("build/course-shots").apply { mkdirs() }
        val all = StringBuilder()
        val problems = ArrayList<String>()
        lesson.tabs.forEachIndexed { i, tab ->
            val t0 = System.nanoTime()
            rule.onNode(isTab() and hasText(tab.title)).performScrollTo().performClick()
            rule.waitForIdle()
            val t1 = System.nanoTime()
            val text = shownText()
            val t2 = System.nanoTime()
            all.append(text).append('\n')
            save(screen(), File(dir, "L%02d_%02d.png".format(number, i)))
            val t3 = System.nanoTime()
            if (Regex("TODO|lorem|coming soon|placeholder", RegexOption.IGNORE_CASE).containsMatchIn(text)) problems += "${tab.title}: placeholder text"
            problems += deadSliders(tab.title)
            println("TIME $number ${tab.title}: open ${(t1 - t0) / 1000000} text ${(t2 - t1) / 1000000} save ${(t3 - t2) / 1000000} sliders ${(System.nanoTime() - t3) / 1000000}")
        }
        assertTrue("last tab is the summary", lesson.tabs.last().title == "Summary")
        val seen = all.toString().lowercase()
        problems += TOPICS.getValue(number).filter { t -> t.split("|").none { it.lowercase() in seen } }.map { "topic missing: $it" }
        assertTrue(problems.joinToString("\n"), problems.isEmpty())
    }

    private fun isTab() = SemanticsMatcher.expectValue(SemanticsProperties.Role, androidx.compose.ui.semantics.Role.Tab)

    private fun shownText() = rule.onAllNodes(SemanticsMatcher("any") { true }, useUnmergedTree = true).fetchSemanticsNodes()
        .joinToString("\n") { n ->
            (n.config.getOrNull(SemanticsProperties.Text)?.joinToString(" ") { it.text } ?: "") + " " +
                (n.config.getOrNull(SemanticsProperties.ContentDescription)?.joinToString(" ") ?: "")
        }

    /** Every slider must change at least one figure of its tab. */
    private fun deadSliders(tab: String): List<String> {
        val sliders = rule.onAllNodes(SemanticsMatcher.keyIsDefined(SemanticsActions.SetProgress))
        val out = ArrayList<String>()
        for (i in sliders.fetchSemanticsNodes().indices) {
            val range = sliders.fetchSemanticsNodes()[i].config[SemanticsProperties.ProgressBarRangeInfo]
            val before = figures()
            val lo = range.range.start; val hi = range.range.endInclusive
            val target = if (range.current < (lo + hi) / 2) lo + (hi - lo) * .85f else lo + (hi - lo) * .15f
            sliders[i].performSemanticsAction(SemanticsActions.SetProgress) { it(target) }
            rule.waitForIdle()
            if (figures() == before) out += "$tab: slider $i changes nothing"
            sliders[i].performSemanticsAction(SemanticsActions.SetProgress) { it(range.current) }
        }
        return out
    }

    private val reused by lazy { rule.activity.window.decorView.let { Bitmap.createBitmap(it.width, it.height, Bitmap.Config.ARGB_8888) } }

    private fun screen(): Bitmap {
        val v = rule.activity.window.decorView
        val b = reused
        rule.runOnUiThread { v.draw(Canvas(b)) }
        return b
    }

    private fun figures(): List<Int> {
        val b = screen()
        return rule.onAllNodesWithTag("figure").fetchSemanticsNodes().map { n ->
            val r = n.boundsInWindow
            val w = r.width.toInt(); val h = r.height.toInt()
            val px = IntArray(w * h); b.getPixels(px, 0, w, r.left.toInt(), r.top.toInt(), w, h); px.contentHashCode()
        }
    }

    private fun save(b: Bitmap, f: File) { FileOutputStream(f).use { b.compress(Bitmap.CompressFormat.PNG, 100, it) } }
}
