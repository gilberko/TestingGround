package com.example.frenchproject.screens.dictionary

import androidx.compose.runtime.Composable
import com.example.frenchproject.screens.learning.PhraseEntry
import com.example.frenchproject.screens.learning.PhraseListScreen
import com.example.frenchproject.screens.learning.PhraseSection

private val greetingsSections = listOf(
    PhraseSection(
        "Greetings — When You Arrive",
        listOf(
            PhraseEntry("Bonjour", "Hello / Good day", note = "Universal — works morning, afternoon, with anyone"),
            PhraseEntry("Bonsoir", "Good evening", note = "Use from around 6 pm onwards"),
            PhraseEntry("Salut", "Hi", note = "Informal — with friends and people you know well"),
            PhraseEntry("Coucou", "Hey / Hi", note = "Very informal and friendly; common among close friends"),
            PhraseEntry("Allô", "Hello", note = "Used when answering the phone"),
            PhraseEntry("Bienvenue", "Welcome", note = "Said to a guest or someone arriving somewhere new")
        )
    ),
    PhraseSection(
        "Farewells — When You Leave",
        listOf(
            PhraseEntry("Au revoir", "Goodbye", note = "Standard farewell, suitable for all situations"),
            PhraseEntry("Bonne journée", "Have a good day", note = "Said when parting during the daytime"),
            PhraseEntry("Bonne soirée", "Have a good evening", note = "Said when parting in the evening"),
            PhraseEntry("Bonne nuit", "Good night", note = "Said at bedtime or when parting very late"),
            PhraseEntry("Salut", "Bye", note = "Same word as Hi — informal farewell too"),
            PhraseEntry("À bientôt", "See you soon"),
            PhraseEntry("À tout à l'heure", "See you later", note = "Specifically later the same day"),
            PhraseEntry("À demain", "See you tomorrow"),
            PhraseEntry("À la prochaine", "Until next time")
        )
    ),
    PhraseSection(
        "Special Occasions",
        listOf(
            PhraseEntry("Bonne année", "Happy New Year"),
            PhraseEntry("Joyeux anniversaire", "Happy Birthday"),
            PhraseEntry("Félicitations", "Congratulations"),
            PhraseEntry("Bonne chance", "Good luck"),
            PhraseEntry("Bon courage", "Stay strong / Hang in there", note = "Encouragement when someone faces a challenge"),
            PhraseEntry("Joyeux Noël", "Merry Christmas"),
            PhraseEntry("Joyeuses Pâques", "Happy Easter")
        )
    ),
    PhraseSection(
        "How Are You?",
        listOf(
            PhraseEntry("Comment allez-vous ?", "How are you?", note = "Formal — use with strangers, elders, or professionals"),
            PhraseEntry("Comment vas-tu ?", "How are you?", note = "Informal — use with friends and family"),
            PhraseEntry("Ça va ?", "How's it going?", note = "Very casual; the most common everyday version"),
            PhraseEntry("Ça va bien, merci.", "I'm doing well, thank you.", note = "Standard positive reply"),
            PhraseEntry("Pas mal.", "Not bad.", note = "Common relaxed reply"),
            PhraseEntry("Enchanté(e)", "Nice to meet you", note = "Add -e at the end if you are female")
        )
    )
)

@Composable
fun GreetingsScreen(onBack: () -> Unit) {
    PhraseListScreen(
        title = "Greetings",
        intro = "French greetings change depending on the time of day, whether you are arriving or leaving, and how formal the situation is. Note that Bonjour does it all — it covers both \"hello\" and \"good morning/afternoon\".",
        sections = greetingsSections,
        onBack = onBack
    )
}
