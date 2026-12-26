package com.example.frenchproject.screens.dictionary

import androidx.compose.runtime.Composable
import com.example.frenchproject.screens.learning.PhraseEntry
import com.example.frenchproject.screens.learning.PhraseListScreen
import com.example.frenchproject.screens.learning.PhraseSection

private val sportsSections = listOf(
    PhraseSection(
        "Sports",
        listOf(
            PhraseEntry("le football", "soccer"),
            PhraseEntry("le basket", "basketball"),
            PhraseEntry("le tennis", "tennis"),
            PhraseEntry("le rugby", "rugby"),
            PhraseEntry("la boxe", "boxing"),
            PhraseEntry("la lutte", "wrestling"),
            PhraseEntry("le golf", "golf"),
            PhraseEntry("la natation", "swimming"),
            PhraseEntry("le surf", "surfing"),
            PhraseEntry("le ski", "skiing"),
            PhraseEntry("la gymnastique", "gymnastics"),
            PhraseEntry("l'haltérophilie (f)", "weight lifting"),
            PhraseEntry("la course", "running"),
            PhraseEntry("le marathon", "marathon"),
            PhraseEntry("le saut à la perche", "pole vaulting"),
            PhraseEntry("le curling", "curling"),
            PhraseEntry("l'athlétisme (m)", "athletics")
        )
    ),
    PhraseSection(
        "Players & Roles",
        listOf(
            PhraseEntry("le joueur / la joueuse", "player"),
            PhraseEntry("l'arbitre (m/f)", "referee"),
            PhraseEntry("l'entraîneur / l'entraîneuse", "coach"),
            PhraseEntry("l'athlète (m/f)", "athlete"),
            PhraseEntry("l'équipe (f)", "team")
        )
    ),
    PhraseSection(
        "Venues & Equipment",
        listOf(
            PhraseEntry("le terrain", "field / court"),
            PhraseEntry("le court", "tennis court"),
            PhraseEntry("le ballon", "ball"),
            PhraseEntry("le filet", "net"),
            PhraseEntry("le but", "goal / goalpost")
        )
    ),
    PhraseSection(
        "Game Concepts",
        listOf(
            PhraseEntry("le match", "match"),
            PhraseEntry("le tournoi", "tournament"),
            PhraseEntry("le score", "score"),
            PhraseEntry("gagner", "to win"),
            PhraseEntry("perdre", "to lose"),
            PhraseEntry("faire match nul", "to tie / draw"),
            PhraseEntry("la pénalité", "penalty"),
            PhraseEntry("le hors-jeu", "offside"),
            PhraseEntry("le temps mort", "time out"),
            PhraseEntry("les règles (f pl)", "rules")
        )
    )
)

@Composable
fun SportsScreen(onBack: () -> Unit) {
    PhraseListScreen(
        title = "Sports",
        intro = "",
        sections = sportsSections,
        onBack = onBack
    )
}
