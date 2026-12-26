package com.example.frenchproject.screens.dictionary

import androidx.compose.runtime.Composable
import com.example.frenchproject.screens.learning.PhraseEntry
import com.example.frenchproject.screens.learning.PhraseListScreen
import com.example.frenchproject.screens.learning.PhraseSection

private val timesSections = listOf(
    PhraseSection(
        "Days of the Week",
        listOf(
            PhraseEntry("lundi", "Monday"),
            PhraseEntry("mardi", "Tuesday"),
            PhraseEntry("mercredi", "Wednesday"),
            PhraseEntry("jeudi", "Thursday"),
            PhraseEntry("vendredi", "Friday"),
            PhraseEntry("samedi", "Saturday"),
            PhraseEntry("dimanche", "Sunday")
        ),
        outro = "Using days\n" +
            "le + day = every week (habit):\n" +
            "Le lundi, je travaille. — On Mondays, I work.\n\n" +
            "No article for a specific upcoming day:\n" +
            "Je pars lundi. — I'm leaving on Monday.\n\n" +
            "ce + day = this coming [day]:\n" +
            "ce vendredi — this Friday"
    ),
    PhraseSection(
        "Months",
        listOf(
            PhraseEntry("janvier", "January"),
            PhraseEntry("février", "February"),
            PhraseEntry("mars", "March"),
            PhraseEntry("avril", "April"),
            PhraseEntry("mai", "May"),
            PhraseEntry("juin", "June"),
            PhraseEntry("juillet", "July"),
            PhraseEntry("août", "August"),
            PhraseEntry("septembre", "September"),
            PhraseEntry("octobre", "October"),
            PhraseEntry("novembre", "November"),
            PhraseEntry("décembre", "December")
        ),
        outro = "Using months\n" +
            "No article before a month in general use:\n" +
            "en janvier — in January\n" +
            "au mois de mars — in the month of March\n\n" +
            "Months are always lowercase in French."
    ),
    PhraseSection(
        "Parts of the Day",
        listOf(
            PhraseEntry("le matin", "the morning", examples = listOf("Je travaille le matin." to "I work in the morning.")),
            PhraseEntry("midi", "noon / midday", examples = listOf("On mange à midi." to "We eat at noon.")),
            PhraseEntry("l'après-midi", "the afternoon", examples = listOf("Elle fait du sport l'après-midi." to "She exercises in the afternoon.")),
            PhraseEntry("le soir", "the evening", examples = listOf("On regarde la télé le soir." to "We watch TV in the evening.")),
            PhraseEntry("la nuit", "the night", examples = listOf("Il fait froid la nuit." to "It's cold at night."))
        )
    ),
    PhraseSection(
        "Asking the Time",
        emptyList(),
        intro = "How to ask\n" +
            "Formal: Quelle heure est-il ?\n" +
            "Informal: Il est quelle heure ?\n\n" +
            "Both mean \"What time is it?\" — either is correct in everyday speech."
    ),
    PhraseSection(
        "Telling the Time",
        listOf(
            PhraseEntry("Il est dix heures du matin.", "It is 10:00 a.m."),
            PhraseEntry("Il est dix heures du soir.", "It is 10:00 p.m."),
            PhraseEntry("Il est dix heures six.", "It is 10:06."),
            PhraseEntry("Il est dix heures et quart.", "It is 10:15. (quarter past ten)"),
            PhraseEntry("Il est dix heures et demie.", "It is 10:30. (half past ten)"),
            PhraseEntry("Il est onze heures moins le quart.", "It is 10:45. (quarter to eleven)"),
            PhraseEntry("Il est onze heures moins cinq.", "It is 10:55. (five to eleven)"),
            PhraseEntry("Il est midi.", "It is noon."),
            PhraseEntry("Il est minuit.", "It is midnight.")
        ),
        outro = "Key expressions\n" +
            "et quart — quarter past (+ 15 min)\n" +
            "et demie — half past (+ 30 min) — demie because heure is feminine\n" +
            "moins le quart — quarter to (- 15 min)\n" +
            "moins cinq — five to (- 5 min)\n\n" +
            "Exception: midi et demi / minuit et demi (no e on demi)\n" +
            "because midi and minuit are masculine nouns.\n\n" +
            "du matin = a.m.  |  du soir = p.m. (after noon)\n" +
            "de l'après-midi = p.m. (afternoon, up to ~6pm)"
    ),
    PhraseSection(
        "Asking the Date",
        emptyList(),
        intro = "How to ask\n" +
            "Quelle est la date aujourd'hui ? — What is today's date?\n" +
            "On est le combien ? — What's the date? (informal)"
    ),
    PhraseSection(
        "Telling the Date",
        emptyList(),
        intro = "How to answer\n" +
            "On est le [number] [month].\n" +
            "On est le 14 avril. — It's April 14th.\n\n" +
            "Nous sommes le [day] [number] [month].\n" +
            "Nous sommes le lundi 14 avril. — It's Monday, April 14th.\n\n" +
            "Use cardinal numbers (14, 21, 25…) for all dates\n" +
            "EXCEPT the 1st — always use le premier:\n" +
            "On est le premier mai. — It's May 1st.\n" +
            "(Never say le un — it is always le premier.)"
    )
)

@Composable
fun TimesScreen(onBack: () -> Unit) {
    PhraseListScreen(
        title = "Time & Dates",
        intro = "Days, months, and parts of the day are all lowercase in French. The week starts on Monday (lundi), not Sunday.",
        sections = timesSections,
        onBack = onBack
    )
}
