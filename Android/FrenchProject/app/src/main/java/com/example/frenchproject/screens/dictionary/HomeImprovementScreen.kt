package com.example.frenchproject.screens.dictionary

import androidx.compose.runtime.Composable
import com.example.frenchproject.screens.learning.PhraseEntry
import com.example.frenchproject.screens.learning.PhraseListScreen
import com.example.frenchproject.screens.learning.PhraseSection

private val homeImprovementSections = listOf(
    PhraseSection(
        "Structural Problems",
        listOf(
            PhraseEntry("la peinture s'écaille", "paint is peeling"),
            PhraseEntry("les tuyaux éclatent", "pipes bursting"),
            PhraseEntry("l'inondation (f)", "flood"),
            PhraseEntry("la moisissure", "mould"),
            PhraseEntry("la fuite", "leak"),
            PhraseEntry("la fissure", "crack")
        )
    ),
    PhraseSection(
        "Plumbing",
        listOf(
            PhraseEntry("le plombier", "plumber"),
            PhraseEntry("réparer un tuyau", "to fix a pipe"),
            PhraseEntry("le tuyau", "pipe"),
            PhraseEntry("le robinet", "tap / faucet"),
            PhraseEntry("la canalisation bouchée", "clogged drain"),
            PhraseEntry("l'égout (m)", "drain / sewer"),
            PhraseEntry("la soupape", "valve")
        )
    ),
    PhraseSection(
        "Electrical",
        listOf(
            PhraseEntry("l'électricien (m)", "electrician"),
            PhraseEntry("le court-circuit", "short circuit"),
            PhraseEntry("une panne de courant", "power outage"),
            PhraseEntry("remplacer", "to replace"),
            PhraseEntry("l'ampoule (f)", "light bulb"),
            PhraseEntry("le disjoncteur", "circuit breaker"),
            PhraseEntry("le fusible", "fuse")
        )
    ),
    PhraseSection(
        "Tools",
        listOf(
            PhraseEntry("le marteau", "hammer"),
            PhraseEntry("le clou", "nail"),
            PhraseEntry("la vis", "screw"),
            PhraseEntry("le tournevis", "screwdriver"),
            PhraseEntry("la perceuse", "drill"),
            PhraseEntry("percer", "to drill"),
            PhraseEntry("la scie", "saw")
        )
    ),
    PhraseSection(
        "Renovation & Painting",
        listOf(
            PhraseEntry("rénover", "to renovate"),
            PhraseEntry("peindre", "to paint"),
            PhraseEntry("le pinceau", "paintbrush"),
            PhraseEntry("le rouleau", "roller"),
            PhraseEntry("la peinture", "paint"),
            PhraseEntry("le papier peint", "wallpaper"),
            PhraseEntry("poncer", "to sand")
        )
    ),
    PhraseSection(
        "Floors & Tiles",
        listOf(
            PhraseEntry("les carreaux cassés", "broken tiles"),
            PhraseEntry("carreler", "to tile"),
            PhraseEntry("le parquet", "hardwood floor"),
            PhraseEntry("la moquette", "carpet"),
            PhraseEntry("le carrelage", "tiling")
        )
    )
)

@Composable
fun HomeImprovementScreen(onBack: () -> Unit) {
    PhraseListScreen(
        title = "Home Improvement",
        intro = "",
        sections = homeImprovementSections,
        onBack = onBack
    )
}
