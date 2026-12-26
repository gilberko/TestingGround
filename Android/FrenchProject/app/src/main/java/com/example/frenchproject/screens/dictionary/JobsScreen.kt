package com.example.frenchproject.screens.dictionary

import androidx.compose.runtime.Composable
import com.example.frenchproject.screens.learning.PhraseEntry
import com.example.frenchproject.screens.learning.PhraseListScreen
import com.example.frenchproject.screens.learning.PhraseSection

private val jobsSections = listOf(
    PhraseSection(
        "Medical",
        listOf(
            PhraseEntry("médecin", "doctor"),
            PhraseEntry("infirmier / infirmière", "nurse"),
            PhraseEntry("chirurgien / chirurgienne", "surgeon"),
            PhraseEntry("dentiste", "dentist"),
            PhraseEntry("psychologue", "psychologist"),
            PhraseEntry("vétérinaire", "veterinarian")
        ),
        intro = "médecin is traditionally invariable — both genders use the same form (le/la médecin). Dentiste and psychologue are also the same for both genders."
    ),
    PhraseSection(
        "Education & Training",
        listOf(
            PhraseEntry("professeur / professeure", "teacher"),
            PhraseEntry("entraîneur / entraîneuse", "trainer")
        ),
        intro = "professeure is officially endorsed (especially in Canada/Quebec). In metropolitan France, le professeur is still commonly used for women."
    ),
    PhraseSection(
        "Legal & Finance",
        listOf(
            PhraseEntry("avocat / avocate", "lawyer"),
            PhraseEntry("comptable", "accountant")
        )
    ),
    PhraseSection(
        "Engineering",
        listOf(
            PhraseEntry("ingénieur / ingénieure", "engineer")
        )
    ),
    PhraseSection(
        "Trades",
        listOf(
            PhraseEntry("plombier / plombière", "plumber"),
            PhraseEntry("cordonnier / cordonnière", "cobbler"),
            PhraseEntry("ouvrier du bâtiment / ouvrière du bâtiment", "construction worker")
        )
    ),
    PhraseSection(
        "Administration",
        listOf(
            PhraseEntry("secrétaire", "secretary")
        )
    ),
    PhraseSection(
        "Arts & Media",
        listOf(
            PhraseEntry("acteur / actrice", "actor / actress"),
            PhraseEntry("réalisateur / réalisatrice", "film director"),
            PhraseEntry("producteur / productrice", "film producer")
        )
    ),
    PhraseSection(
        "Sports",
        listOf(
            PhraseEntry("athlète", "athlete"),
            PhraseEntry("maître-nageur / maître-nageuse", "lifeguard")
        )
    ),
    PhraseSection(
        "Food Service",
        listOf(
            PhraseEntry("serveur / serveuse", "waiter / waitress"),
            PhraseEntry("chef / cheffe", "chef"),
            PhraseEntry("barman / barmaid", "bartender")
        ),
        intro = "cheffe is the officially endorsed feminine form per the Académie française (2019). barmaid is an English loanword used in French."
    ),
    PhraseSection(
        "Retail",
        listOf(
            PhraseEntry("vendeur / vendeuse", "salesperson"),
            PhraseEntry("commerçant / commerçante", "shopkeeper / shopowner"),
            PhraseEntry("caissier / caissière", "cashier")
        )
    )
)

@Composable
fun JobsScreen(onBack: () -> Unit) {
    PhraseListScreen(
        title = "Jobs & Professions",
        intro = "French job titles have grammatical gender. Many professions have distinct masculine and feminine forms. Some are invariable (same word for both genders).\n\nWhere two forms are shown, the masculine comes first, then the feminine.",
        sections = jobsSections,
        onBack = onBack
    )
}
