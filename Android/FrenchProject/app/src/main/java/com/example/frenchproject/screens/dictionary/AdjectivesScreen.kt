package com.example.frenchproject.screens.dictionary

import androidx.compose.runtime.Composable
import com.example.frenchproject.screens.learning.PhraseEntry
import com.example.frenchproject.screens.learning.PhraseListScreen
import com.example.frenchproject.screens.learning.PhraseSection

private val adjectivesSections = listOf(
    PhraseSection(
        "Size & Quantity",
        listOf(
            PhraseEntry("grand / grande", "big / tall"),
            PhraseEntry("petit / petite", "small / short"),
            PhraseEntry("gros / grosse", "fat / large / big"),
            PhraseEntry("long / longue", "long"),
            PhraseEntry("court / courte", "short (length)"),
            PhraseEntry("large", "wide / broad"),
            PhraseEntry("étroit / étroite", "narrow")
        )
    ),
    PhraseSection(
        "Quality & Appearance",
        listOf(
            PhraseEntry("bon / bonne", "good"),
            PhraseEntry("mauvais / mauvaise", "bad"),
            PhraseEntry("beau / bel / belle", "beautiful / handsome", note = "bel used before masc. vowel: un bel homme"),
            PhraseEntry("joli / jolie", "pretty / nice-looking"),
            PhraseEntry("laid / laide", "ugly"),
            PhraseEntry("propre", "clean / own"),
            PhraseEntry("sale", "dirty")
        )
    ),
    PhraseSection(
        "Age & Time",
        listOf(
            PhraseEntry("vieux / vieil / vieille", "old", note = "vieil before masc. vowel: un vieil ami"),
            PhraseEntry("jeune", "young"),
            PhraseEntry("nouveau / nouvel / nouvelle", "new", note = "nouvel before masc. vowel: un nouvel ami"),
            PhraseEntry("ancien / ancienne", "old / former / ancient"),
            PhraseEntry("moderne", "modern")
        )
    ),
    PhraseSection(
        "Physical Qualities",
        listOf(
            PhraseEntry("fort / forte", "strong"),
            PhraseEntry("faible", "weak"),
            PhraseEntry("rapide", "fast / quick"),
            PhraseEntry("lent / lente", "slow"),
            PhraseEntry("chaud / chaude", "hot / warm"),
            PhraseEntry("froid / froide", "cold"),
            PhraseEntry("lourd / lourde", "heavy"),
            PhraseEntry("léger / légère", "light (weight)")
        )
    ),
    PhraseSection(
        "Emotions & Character",
        listOf(
            PhraseEntry("heureux / heureuse", "happy"),
            PhraseEntry("triste", "sad"),
            PhraseEntry("content / contente", "pleased / happy"),
            PhraseEntry("sympa / sympathique", "nice / friendly"),
            PhraseEntry("gentil / gentille", "kind / nice"),
            PhraseEntry("méchant / méchante", "mean / naughty"),
            PhraseEntry("drôle", "funny"),
            PhraseEntry("sérieux / sérieuse", "serious"),
            PhraseEntry("calme", "calm / quiet"),
            PhraseEntry("nerveux / nerveuse", "nervous / irritable"),
            PhraseEntry("timide", "shy"),
            PhraseEntry("courageux / courageuse", "brave / courageous"),
            PhraseEntry("paresseux / paresseuse", "lazy")
        )
    ),
    PhraseSection(
        "Difficulty & Interest",
        listOf(
            PhraseEntry("facile", "easy"),
            PhraseEntry("difficile", "difficult"),
            PhraseEntry("intéressant / intéressante", "interesting"),
            PhraseEntry("ennuyeux / ennuyeuse", "boring"),
            PhraseEntry("important / importante", "important"),
            PhraseEntry("utile", "useful"),
            PhraseEntry("inutile", "useless")
        )
    ),
    PhraseSection(
        "Social & Economic",
        listOf(
            PhraseEntry("libre", "free"),
            PhraseEntry("occupé / occupée", "busy"),
            PhraseEntry("riche", "rich"),
            PhraseEntry("pauvre", "poor"),
            PhraseEntry("célèbre", "famous"),
            PhraseEntry("seul / seule", "alone / only")
        )
    )
)

@Composable
fun AdjectivesScreen(onBack: () -> Unit) {
    PhraseListScreen(
        title = "Adjectives",
        intro = "French adjectives agree in gender and number with the noun they describe. Most are placed after the noun. However, a small group — BANGS adjectives — come before: Beauty (beau, joli), Age (vieux, jeune, nouveau, ancien), Number (premier, dernier), Goodness (bon, mauvais), Size (grand, petit, gros, long, court).\n\nWhere two forms are shown, the masculine comes first, then the feminine.",
        sections = adjectivesSections,
        onBack = onBack
    )
}
