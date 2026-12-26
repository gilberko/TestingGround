package com.example.frenchproject.screens.dictionary

import androidx.compose.runtime.Composable
import com.example.frenchproject.screens.learning.PhraseEntry
import com.example.frenchproject.screens.learning.PhraseListScreen
import com.example.frenchproject.screens.learning.PhraseSection

private val natureSections = listOf(
    PhraseSection(
        "Plants & Trees",
        listOf(
            PhraseEntry("la feuille", "leaf"),
            PhraseEntry("l'arbre (m)", "tree"),
            PhraseEntry("la fleur", "flower"),
            PhraseEntry("l'herbe (f)", "grass"),
            PhraseEntry("le buisson", "bush"),
            PhraseEntry("la vigne", "vine"),
            PhraseEntry("le vignoble", "vineyard"),
            PhraseEntry("la pomme", "apple"),
            PhraseEntry("le fruit", "fruit"),
            PhraseEntry("la paille", "straw"),
            PhraseEntry("le coton", "cotton"),
            PhraseEntry("le nénuphar", "water lily"),
            PhraseEntry("les algues (f pl)", "seaweed"),
            PhraseEntry("l'orchidée (f)", "orchid"),
            PhraseEntry("l'herbe à puce (f)", "poison ivy"),
            PhraseEntry("la menthe", "mint"),
            PhraseEntry("le chêne", "oak"),
            PhraseEntry("l'orme (m)", "elm")
        )
    ),
    PhraseSection(
        "Landscape & Terrain",
        listOf(
            PhraseEntry("la montagne", "mountain"),
            PhraseEntry("la colline", "hill"),
            PhraseEntry("la dune", "dune"),
            PhraseEntry("la forêt", "forest"),
            PhraseEntry("le champ", "field"),
            PhraseEntry("le lac", "lake"),
            PhraseEntry("l'étang (m)", "pond"),
            PhraseEntry("la plage", "beach"),
            PhraseEntry("le sable", "sand"),
            PhraseEntry("la terre", "dirt / soil / earth"),
            PhraseEntry("la boue", "mud"),
            PhraseEntry("la pierre", "stone"),
            PhraseEntry("le rocher", "rock")
        )
    ),
    PhraseSection(
        "Water & Sky",
        listOf(
            PhraseEntry("l'océan (m)", "ocean"),
            PhraseEntry("la mer", "sea"),
            PhraseEntry("le vent", "wind"),
            PhraseEntry("l'arc-en-ciel (m)", "rainbow"),
            PhraseEntry("la neige", "snow"),
            PhraseEntry("la pluie", "rain"),
            PhraseEntry("le soleil", "sun"),
            PhraseEntry("le nuage", "cloud")
        )
    )
)

@Composable
fun NatureScreen(onBack: () -> Unit) {
    PhraseListScreen(
        title = "Nature",
        intro = "French nouns have grammatical gender. The article (le, la, l', les) tells you the gender. Abbreviations: (m) = masculine, (f) = feminine, (pl) = plural.",
        sections = natureSections,
        onBack = onBack
    )
}
