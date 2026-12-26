package com.example.frenchproject.screens.dictionary

import androidx.compose.runtime.Composable
import com.example.frenchproject.screens.learning.PhraseEntry
import com.example.frenchproject.screens.learning.PhraseListScreen
import com.example.frenchproject.screens.learning.PhraseSection

private val trafficDirectionsGeographySections = listOf(
    PhraseSection(
        "Directions",
        listOf(
            PhraseEntry("le nord", "north"),
            PhraseEntry("le sud", "south"),
            PhraseEntry("l'est (m)", "east"),
            PhraseEntry("l'ouest (m)", "west"),
            PhraseEntry("en haut", "up"),
            PhraseEntry("en bas", "down"),
            PhraseEntry("à gauche", "left"),
            PhraseEntry("à droite", "right"),
            PhraseEntry("tourner à gauche", "turn left"),
            PhraseEntry("tourner à droite", "turn right"),
            PhraseEntry("faire demi-tour", "turn around / turn back"),
            PhraseEntry("continuer tout droit", "continue straight"),
            PhraseEntry("en dessous", "below"),
            PhraseEntry("au-dessus", "above"),
            PhraseEntry("monter", "to go up"),
            PhraseEntry("descendre", "to go down"),
            PhraseEntry("prendre la première sortie", "take the first exit"),
            PhraseEntry("prendre la deuxième sortie", "take the second exit")
        )
    ),
    PhraseSection(
        "Traffic & Road Signs",
        listOf(
            PhraseEntry("les embouteillages (m pl) / un bouchon", "traffic jam"),
            PhraseEntry("le feu (tricolore)", "traffic light"),
            PhraseEntry("la limite de vitesse", "speed limit"),
            PhraseEntry("attention à la limite de vitesse", "beware the speed limit"),
            PhraseEntry("les panneaux de signalisation (m pl)", "road signs"),
            PhraseEntry("le panneau stop", "stop sign"),
            PhraseEntry("le panneau de vitesse maximale", "maximum speed sign"),
            PhraseEntry("un barrage routier", "road block"),
            PhraseEntry("la route est bloquée", "the road is blocked"),
            PhraseEntry("la voie", "lane"),
            PhraseEntry("la voie de droite", "right lane"),
            PhraseEntry("la voie de gauche", "left lane")
        )
    ),
    PhraseSection(
        "Geography & Places",
        listOf(
            PhraseEntry("la place", "square")
        )
    )
)

@Composable
fun TrafficDirectionsGeographyScreen(onBack: () -> Unit) {
    PhraseListScreen(
        title = "Traffic, Directions & Geography",
        intro = "Vocabulary for giving directions, talking about traffic, and describing geography. Abbreviations: (m) = masculine, (f) = feminine, (pl) = plural.",
        sections = trafficDirectionsGeographySections,
        onBack = onBack
    )
}
