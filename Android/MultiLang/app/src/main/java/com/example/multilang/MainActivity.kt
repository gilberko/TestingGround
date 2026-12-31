package com.example.multilang

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.saveable.rememberSaveableStateHolder
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import com.example.multilang.course.Course
import com.example.multilang.course.CourseRepository
import com.example.multilang.ui.theme.MultiLangTheme
import java.io.Serializable

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MultiLangTheme {
                MultiLangApp()
            }
        }
    }
}

/** A place in the app. Back always goes one level up, to [parent]. */
data class Route(
    val language: Language? = null,
    val inCourse: Boolean = false,
    val part: Int? = null,
    val lesson: Int? = null,
    val review: Boolean = false,
) : Serializable {
    val parent: Route?
        get() = when {
            review -> copy(review = false)
            lesson != null -> copy(lesson = null)
            part != null -> copy(part = null)
            inCourse -> copy(inCourse = false)
            language != null -> Route()
            else -> null
        }
}

@Composable
fun MultiLangApp() {
    var route by rememberSaveable { mutableStateOf(Route()) }
    val goBack = { route.parent?.let { route = it } ?: Unit }
    BackHandler(enabled = route.parent != null) { goBack() }

    var showRomanization by rememberSaveable { mutableStateOf(true) }
    var showPhonetic by rememberSaveable { mutableStateOf(true) }
    val speaker = rememberSpeaker(route.language?.voice)
    val scriptStyle = ScriptStyle(
        script = route.language?.script,
        showRomanization = showRomanization,
        onToggle = { showRomanization = !showRomanization },
        showPhonetic = showPhonetic,
        onTogglePhonetic = { showPhonetic = !showPhonetic },
        speaker = speaker,
    )

    // Keeps scroll positions, the open tab and answers when moving between screens.
    val screenStates = rememberSaveableStateHolder()
    CompositionLocalProvider(LocalScriptStyle provides scriptStyle) {
        screenStates.SaveableStateProvider(route.toString()) {
            val here = route
            val language = here.language
            val folder = language?.courseFolder
            when {
                language == null -> HomeScreen(onLanguageClick = { route = Route(it) })
                folder == null -> NotAvailableScreen(language, onBack = goBack)
                !here.inCourse -> LanguageScreen(
                    language = language,
                    onMiniCourseClick = { route = here.copy(inCourse = true) },
                    onBack = goBack,
                )
                else -> {
                    val course = rememberCourse(folder)
                    val part = here.part?.let { course?.part(it) }
                    val lesson = part?.lessons?.find { it.number == here.lesson }
                    when {
                        course == null -> LoadingScreen(language.displayName, onBack = goBack)
                        part == null -> CourseScreen(
                            title = "${language.displayName} Mini Course",
                            course = course,
                            onPartClick = { route = here.copy(part = it.number) },
                            onBack = goBack,
                        )
                        here.review -> PartReviewScreen(part, onBack = goBack)
                        lesson == null -> PartScreen(
                            part = part,
                            onReviewClick = { route = here.copy(review = true) },
                            onLessonClick = { route = here.copy(lesson = it.number) },
                            onBack = goBack,
                        )
                        else -> LessonScreen(
                            course = course,
                            lesson = lesson,
                            onLessonClick = {
                                route = here.copy(part = course.partOf(it).number, lesson = it.number)
                            },
                            onBack = goBack,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun rememberCourse(folder: String): Course? {
    val assets = LocalContext.current.assets
    val course by produceState(CourseRepository.cached(folder), folder) {
        value = CourseRepository.load(assets, folder)
    }
    return course
}
