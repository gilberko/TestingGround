package com.example.russianapp.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

// ── Data ──────────────────────────────────────────────────────────────────────

internal data class MindEntry(
    val english: String,
    val russian: String,
    val type: String,   // a key of mindTypes
    val note: String = ""
)

/** Type code to (label, explanation), in legend order. */
internal val mindTypes: Map<String, Pair<String, String>> = linkedMapOf(
    "m"      to ("masc." to "masculine noun"),
    "f"      to ("fem." to "feminine noun"),
    "n"      to ("neut." to "neuter noun"),
    "m/f"    to ("m. / f." to "masculine noun used for men and women"),
    "pl"     to ("pl." to "plural noun"),
    "adj"    to ("adj." to "adjective: masculine / feminine"),
    "verb"   to ("verb" to "verb: imperfective / perfective"),
    "phrase" to ("phrase" to "set phrase or expression")
)

internal val mindSections: List<Pair<String, List<MindEntry>>> = listOf(
    "People" to listOf(
        MindEntry("psychologist (m and f)", "психолог", "m/f", "Same noun for a woman: Она хороший психолог — She is a good psychologist"),
        MindEntry("psychiatrist (m and f)", "психиатр", "m/f", "Same noun for a woman: Она психиатр — She is a psychiatrist"),
        MindEntry("therapist (m and f)", "психотерапевт", "m/f", "Careful: терапевт alone normally means a general practitioner (GP)"),
        MindEntry("patient (male)", "пациент", "m"),
        MindEntry("patient (female)", "пациентка", "f"),
        MindEntry("mentor (male)", "наставник", "m", "Also ментор, a modern loanword used for men and women"),
        MindEntry("mentor (female)", "наставница", "f")
    ),
    "Mental State" to listOf(
        MindEntry("insane / crazy", "сумасшедший / сумасшедшая", "adj", "Everyday word, also used as a noun. Offensive if said about a patient"),
        MindEntry("insane / mad", "безумный / безумная", "adj", "Often figurative: безумная идея — a crazy idea"),
        MindEntry("insane (legal term)", "невменяемый / невменяемая", "adj", "Not responsible for one's actions"),
        MindEntry("sane (legal term)", "вменяемый / вменяемая", "adj", "In everyday speech: reasonable, sensible"),
        MindEntry("sane / of sound mind", "в здравом уме", "phrase", "Он в здравом уме — He is sane"),
        MindEntry("normal", "нормальный / нормальная", "adj"),
        MindEntry("mental (of the psyche)", "психический / психическая", "adj", "психическое здоровье — mental health"),
        MindEntry("mental (of the intellect)", "умственный / умственная", "adj", "умственная работа — mental work"),
        MindEntry("psychological", "психологический / психологическая", "adj")
    ),
    "Conditions" to listOf(
        MindEntry("disorder", "расстройство", "n", "психическое расстройство — mental disorder"),
        MindEntry("OCD", "ОКР", "n", "обсессивно-компульсивное расстройство"),
        MindEntry("ADHD", "СДВГ", "m", "синдром дефицита внимания и гиперактивности"),
        MindEntry("anxiety (feeling)", "тревога", "f", "тревожное расстройство — anxiety disorder"),
        MindEntry("anxiety (as a trait or state)", "тревожность", "f"),
        MindEntry("depression", "депрессия", "f", "у него депрессия — he has depression"),
        MindEntry("obsession (being obsessed)", "одержимость", "f"),
        MindEntry("obsession (obsessive idea)", "навязчивая идея", "f", "Clinical term: обсессия"),
        MindEntry("catatonic", "кататонический / кататоническая", "adj", "кататонический ступор — catatonic stupor"),
        MindEntry("panic attack", "паническая атака", "f"),
        MindEntry("trauma", "травма", "f", "Also a physical injury; психологическая травма is specific"),
        MindEntry("stress", "стресс", "m")
    ),
    "Emotions" to listOf(
        MindEntry("emotion", "эмоция", "f"),
        MindEntry("fear", "страх", "m", "страх высоты — fear of heights"),
        MindEntry("happiness", "счастье", "n", "The сч is pronounced like щ"),
        MindEntry("happy", "счастливый / счастливая", "adj", "'I am happy' uses the short form: Я счастлив / Я счастлива"),
        MindEntry("sadness", "грусть", "f"),
        MindEntry("sadness / sorrow", "печаль", "f", "Deeper and more literary than грусть"),
        MindEntry("sad", "грустный / грустная", "adj", "'I am sad' is usually Мне грустно"),
        MindEntry("courage / boldness", "смелость", "f"),
        MindEntry("courage / bravery", "мужество", "n", "Strength in the face of danger or hardship"),
        MindEntry("confused / at a loss", "растерянный / растерянная", "adj", "'I got confused' (mixed things up): Я запутался / Я запуталась"),
        MindEntry("confusion (being at a loss)", "растерянность", "f"),
        MindEntry("confusion / embarrassment", "замешательство", "n", "Medical confusion: спутанность сознания")
    ),
    "Mind and Memory" to listOf(
        MindEntry("mind / intellect", "ум", "m"),
        MindEntry("consciousness", "сознание", "n"),
        MindEntry("thoughts", "мысли", "pl", "Singular: мысль (fem.)"),
        MindEntry("beliefs", "убеждения", "pl", "Singular: убеждение (neut.). Religious belief: вера"),
        MindEntry("perception", "восприятие", "n"),
        MindEntry("memory (ability)", "память", "f", "у меня плохая память — I have a bad memory"),
        MindEntry("memory (something remembered)", "воспоминание", "n", "Plural: воспоминания"),
        MindEntry("to remember (have in memory)", "помнить", "verb", "Imperfective only: Я помню тебя — I remember you"),
        MindEntry("to remember / recall", "вспоминать / вспомнить", "verb", "Я не могу вспомнить — I can't recall"),
        MindEntry("to memorize", "запоминать / запомнить", "verb"),
        MindEntry("to forget", "забывать / забыть", "verb"),
        MindEntry("self-esteem", "самооценка", "f")
    ),
    "Therapy and Treatment" to listOf(
        MindEntry("therapy", "терапия", "f", "Talking therapy: психотерапия"),
        MindEntry("therapy session", "сеанс терапии", "m"),
        MindEntry("treatment", "лечение", "n"),
        MindEntry("diagnosis", "диагноз", "m"),
        MindEntry("prescription", "рецепт", "m", "Also means recipe. по рецепту — by prescription"),
        MindEntry("pills", "таблетки", "pl", "Singular: таблетка (fem.). принимать таблетки — to take pills"),
        MindEntry("support", "поддержка", "f")
    ),
    "Focus, Meditation and Hypnosis" to listOf(
        MindEntry("breathing", "дыхание", "n", "глубокое дыхание — deep breathing"),
        MindEntry("to breathe", "дышать", "verb", "Imperfective only: Дышите глубоко — Breathe deeply"),
        MindEntry("focus / concentration", "сосредоточенность", "f", "Also концентрация. фокус can also mean a magic trick"),
        MindEntry("to focus / to concentrate", "сосредотачиваться / сосредоточиться", "verb", "на + Prepositional: сосредоточиться на работе — to focus on work"),
        MindEntry("meditation", "медитация", "f"),
        MindEntry("to meditate", "медитировать", "verb", "Imperfective"),
        MindEntry("hypnosis", "гипноз", "m", "под гипнозом — under hypnosis"),
        MindEntry("to hypnotise", "гипнотизировать / загипнотизировать", "verb"),
        MindEntry("hypnotherapy", "гипнотерапия", "f")
    ),
    "Behavior" to listOf(
        MindEntry("behavior", "поведение", "n"),
        MindEntry("to behave", "вести себя", "verb", "Imperfective: Он ведёт себя странно — He is behaving strangely"),
        MindEntry("habits", "привычки", "pl", "Singular: привычка (fem.)"),
        MindEntry("reaction", "реакция", "f", "реакция на стресс — reaction to stress"),
        MindEntry("to function", "функционировать", "verb", "Imperfective only")
    ),
    "Problems and Choices" to listOf(
        MindEntry("issue / problem", "проблема", "f"),
        MindEntry("to solve / to resolve", "решать / решить", "verb", "решить проблему — to solve a problem. Also means to decide"),
        MindEntry("to resolve (a conflict)", "разрешать / разрешить", "verb", "разрешить конфликт — to resolve a conflict. Also means to allow"),
        MindEntry("unresolved", "нерешённый / нерешённая", "adj", "нерешённая проблема — an unresolved issue"),
        MindEntry("choice", "выбор", "m"),
        MindEntry("to choose", "выбирать / выбрать", "verb"),
        MindEntry("acceptance", "принятие", "n", "принятие себя — self-acceptance"),
        MindEntry("to accept", "принимать / принять", "verb"),
        MindEntry("to agree", "соглашаться / согласиться", "verb", "с + Instrumental"),
        MindEntry("to disagree", "не соглашаться / не согласиться", "verb", "'I disagree' is usually Я не согласен / Я не согласна")
    ),
    "Useful Expressions" to listOf(
        MindEntry("I feel sad.", "Мне грустно.", "phrase"),
        MindEntry("I'm scared.", "Мне страшно.", "phrase"),
        MindEntry("I feel anxious.", "Мне тревожно.", "phrase"),
        MindEntry("I have anxiety.", "У меня тревожность.", "phrase"),
        MindEntry("I'm under stress.", "У меня стресс.", "phrase"),
        MindEntry("I need help.", "Мне нужна помощь.", "phrase"),
        MindEntry("I have an appointment with a psychologist. (m / f speaker)", "Я записан к психологу. / Я записана к психологу.", "phrase"),
        MindEntry("I go to therapy.", "Я хожу на терапию.", "phrase"),
        MindEntry("I want to talk about it.", "Я хочу поговорить об этом.", "phrase"),
        MindEntry("How do you feel? (formal)", "Как вы себя чувствуете?", "phrase"),
        MindEntry("It's your choice.", "Это твой выбор.", "phrase"),
        MindEntry("Everything will be fine.", "Всё будет хорошо.", "phrase")
    )
)

// ── Composables ───────────────────────────────────────────────────────────────

private fun mindTypeColor(type: String, scheme: ColorScheme) = when (type) {
    "m"         -> scheme.primary
    "f"         -> scheme.secondary
    "n", "verb" -> scheme.tertiary
    else        -> scheme.outline
}

@Composable
private fun MindLegendCard() {
    Card(
        modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text("Type legend:", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
            mindTypes.forEach { (type, text) ->
                Row(modifier = Modifier.fillMaxWidth().padding(top = 4.dp)) {
                    Text(text.first, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Bold,
                        color = mindTypeColor(type, MaterialTheme.colorScheme), modifier = Modifier.weight(1f))
                    Text(text.second, style = MaterialTheme.typography.bodySmall, modifier = Modifier.weight(3f))
                }
            }
        }
    }
}

@Composable
private fun MindSectionHeader(title: String) {
    Column(modifier = Modifier.fillMaxWidth().padding(top = 16.dp, bottom = 4.dp)) {
        Text(title, style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.primary)
        HorizontalDivider(modifier = Modifier.padding(top = 4.dp), color = MaterialTheme.colorScheme.primary)
        Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 4.dp, vertical = 4.dp)) {
            Text("English", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1.7f))
            Text("Russian", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary, modifier = Modifier.weight(1.9f))
            Text("Type", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, modifier = Modifier.weight(0.8f))
        }
    }
}

@Composable
private fun MindRow(entry: MindEntry, isEven: Boolean) {
    val scheme = MaterialTheme.colorScheme
    Card(
        modifier = Modifier.fillMaxWidth().padding(vertical = 1.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isEven) scheme.surfaceVariant.copy(alpha = 0.4f) else scheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth().padding(4.dp)) {
            Row(modifier = Modifier.fillMaxWidth()) {
                Text(entry.english, style = MaterialTheme.typography.bodySmall, modifier = Modifier.weight(1.7f))
                Text(entry.russian, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Bold,
                    color = scheme.primary, modifier = Modifier.weight(1.9f))
                Text(mindTypes[entry.type]?.first ?: entry.type, style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.Bold, color = mindTypeColor(entry.type, scheme), modifier = Modifier.weight(0.8f))
            }
            if (entry.note.isNotEmpty()) {
                Text(entry.note, style = MaterialTheme.typography.labelSmall, color = scheme.onSurfaceVariant,
                    fontStyle = FontStyle.Italic, modifier = Modifier.padding(top = 1.dp))
            }
        }
    }
}

// ── Screen ────────────────────────────────────────────────────────────────────

@Composable
fun MindPsychologyScreen(onBack: () -> Unit) {
    TypedWordListScreen("Mind and Psychology", mindSections, onBack)
}

/** Word list with a type legend and category headers; shared by Mind and Psychology and Body and Health. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun TypedWordListScreen(
    title: String,
    sections: List<Pair<String, List<MindEntry>>>,
    onBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(title) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(innerPadding).padding(horizontal = 8.dp),
            contentPadding = PaddingValues(bottom = 24.dp)
        ) {
            item { MindLegendCard() }
            sections.forEach { (header, entries) ->
                item(key = "header_$header") { MindSectionHeader(header) }
                items(entries.size, key = { "$header-$it" }) { index ->
                    MindRow(entries[index], isEven = index % 2 == 0)
                }
            }
        }
    }
}
