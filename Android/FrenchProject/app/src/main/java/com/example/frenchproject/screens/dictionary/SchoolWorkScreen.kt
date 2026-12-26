package com.example.frenchproject.screens.dictionary

import androidx.compose.runtime.Composable
import com.example.frenchproject.screens.learning.PhraseEntry
import com.example.frenchproject.screens.learning.PhraseListScreen
import com.example.frenchproject.screens.learning.PhraseSection

private val schoolWorkSections = listOf(
    PhraseSection(
        "Types of School",
        listOf(
            PhraseEntry("l'école (f)", "school (primary)"),
            PhraseEntry("la maternelle", "kindergarten / nursery school"),
            PhraseEntry("l'école primaire (f)", "primary / elementary school"),
            PhraseEntry("le collège", "middle school (grades 6–9)"),
            PhraseEntry("le lycée", "high school (grades 10–12)"),
            PhraseEntry("l'université (f)", "university"),
            PhraseEntry("la grande école", "elite higher education institution"),
            PhraseEntry("la salle de classe", "classroom"),
            PhraseEntry("la cour de récréation", "playground / schoolyard")
        )
    ),
    PhraseSection(
        "People at School",
        listOf(
            PhraseEntry("le directeur / la directrice", "principal / headteacher"),
            PhraseEntry("le professeur / la professeure", "teacher / professor"),
            PhraseEntry("l'enseignant / l'enseignante", "teacher / educator"),
            PhraseEntry("l'élève (m/f)", "student (primary / secondary)"),
            PhraseEntry("l'étudiant / l'étudiante", "student (university)"),
            PhraseEntry("le camarade de classe", "classmate"),
            PhraseEntry("le conseiller / la conseillère", "school counselor"),
            PhraseEntry("le proviseur", "principal (lycée)")
        )
    ),
    PhraseSection(
        "Classroom Objects",
        listOf(
            PhraseEntry("le stylo", "pen"),
            PhraseEntry("le crayon", "pencil"),
            PhraseEntry("la gomme", "eraser"),
            PhraseEntry("le papier", "paper"),
            PhraseEntry("le livre", "book"),
            PhraseEntry("le manuel", "textbook"),
            PhraseEntry("le cahier", "notebook / exercise book"),
            PhraseEntry("le dictionnaire", "dictionary"),
            PhraseEntry("la règle", "ruler"),
            PhraseEntry("les ciseaux (m pl)", "scissors"),
            PhraseEntry("le cartable", "school bag / backpack"),
            PhraseEntry("le tableau (noir)", "blackboard / (smart) board"),
            PhraseEntry("la craie", "chalk"),
            PhraseEntry("le marqueur", "marker"),
            PhraseEntry("la trousse", "pencil case"),
            PhraseEntry("la colle", "glue"),
            PhraseEntry("le taille-crayon", "pencil sharpener")
        )
    ),
    PhraseSection(
        "Places & Facilities",
        listOf(
            PhraseEntry("la bibliothèque", "library"),
            PhraseEntry("le bureau", "office / desk"),
            PhraseEntry("la cantine", "school cafeteria"),
            PhraseEntry("le laboratoire", "laboratory"),
            PhraseEntry("le gymnase", "gymnasium"),
            PhraseEntry("le couloir", "corridor / hallway")
        )
    ),
    PhraseSection(
        "School Life",
        listOf(
            PhraseEntry("l'examen (m)", "exam / test"),
            PhraseEntry("les devoirs (m pl)", "homework"),
            PhraseEntry("la récréation / la récré", "break / recess"),
            PhraseEntry("la note", "grade / mark"),
            PhraseEntry("le bulletin scolaire", "school report card"),
            PhraseEntry("le cours", "class / lesson"),
            PhraseEntry("l'emploi du temps (m)", "timetable / schedule"),
            PhraseEntry("la matière", "school subject"),
            PhraseEntry("le trimestre", "term / quarter")
        )
    ),
    PhraseSection(
        "Verbs — Learning & Working",
        listOf(
            PhraseEntry("apprendre", "to learn"),
            PhraseEntry("enseigner", "to teach"),
            PhraseEntry("écrire", "to write"),
            PhraseEntry("lire", "to read"),
            PhraseEntry("dessiner", "to draw"),
            PhraseEntry("préparer", "to prepare"),
            PhraseEntry("faire", "to do / to make"),
            PhraseEntry("pratiquer", "to practise"),
            PhraseEntry("étudier", "to study"),
            PhraseEntry("comprendre", "to understand"),
            PhraseEntry("répéter", "to repeat / to review"),
            PhraseEntry("calculer", "to calculate"),
            PhraseEntry("répondre", "to answer"),
            PhraseEntry("poser une question", "to ask a question"),
            PhraseEntry("corriger", "to correct"),
            PhraseEntry("réussir (un examen)", "to pass (an exam)"),
            PhraseEntry("échouer (à un examen)", "to fail (an exam)")
        )
    )
)

@Composable
fun SchoolWorkScreen(onBack: () -> Unit) {
    PhraseListScreen(
        title = "School & Work",
        intro = "Vocabulary related to school, education, and learning. Articles are shown with each noun to indicate gender: le / la / l' (singular), les (plural).",
        sections = schoolWorkSections,
        onBack = onBack
    )
}
