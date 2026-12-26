package com.example.frenchproject.screens.dictionary

import androidx.compose.runtime.Composable
import com.example.frenchproject.screens.learning.PhraseEntry
import com.example.frenchproject.screens.learning.PhraseListScreen
import com.example.frenchproject.screens.learning.PhraseSection

private val techSections = listOf(
    PhraseSection(
        "Software & Development",
        listOf(
            PhraseEntry("le code", "code"),
            PhraseEntry("déboguer", "to debug"),
            PhraseEntry("le design / la maquette", "a design"),
            PhraseEntry("concevoir", "to design"),
            PhraseEntry("implémenter", "to implement"),
            PhraseEntry("le débogueur", "debugger"),
            PhraseEntry("les tests (m pl)", "testing"),
            PhraseEntry("le compilateur", "compiler"),
            PhraseEntry("l'éditeur de liens (m)", "linker"),
            PhraseEntry("les scripts (m pl)", "scripts"),
            PhraseEntry("l'automatisation (f)", "automation"),
            PhraseEntry("l'intelligence artificielle (f)", "artificial intelligence"),
            PhraseEntry("le bug", "bug"),
            PhraseEntry("la fuite (mémoire)", "leak (memory)"),
            PhraseEntry("l'allocation (f)", "allocation"),
            PhraseEntry("ça ne marche pas", "it doesn't work"),
            PhraseEntry("ça marche", "it works"),
            PhraseEntry("tout fonctionne", "everything works")
        )
    ),
    PhraseSection(
        "Project & Team",
        listOf(
            PhraseEntry("la réunion", "meeting"),
            PhraseEntry("la date limite", "deadline"),
            PhraseEntry("l'estimation (f)", "estimate"),
            PhraseEntry("être prêt(e)", "to be ready"),
            PhraseEntry("ne pas être encore prêt(e)", "not ready yet"),
            PhraseEntry("le projet", "project"),
            PhraseEntry("simple", "simple"),
            PhraseEntry("compliqué(e)", "complicated")
        )
    ),
    PhraseSection(
        "Roles",
        listOf(
            PhraseEntry("le programmeur / la programmeuse", "programmer"),
            PhraseEntry("le designer / la designeuse", "designer"),
            PhraseEntry("le chef de produit", "product manager"),
            PhraseEntry("le chef d'équipe", "team leader"),
            PhraseEntry("le manager", "manager"),
            PhraseEntry("l'ingénieur(e) logiciel(le)", "software engineer")
        )
    ),
    PhraseSection(
        "Hardware & Infrastructure",
        listOf(
            PhraseEntry("l'ordinateur portable (m)", "laptop"),
            PhraseEntry("l'ordinateur (m)", "computer"),
            PhraseEntry("la machine virtuelle", "virtual machine"),
            PhraseEntry("l'environnement (m)", "environment"),
            PhraseEntry("le disque dur", "hard drive"),
            PhraseEntry("le disque dur portable", "portable hard drive"),
            PhraseEntry("la clé USB", "USB stick / disk on key"),
            PhraseEntry("le port USB", "USB port"),
            PhraseEntry("le port série", "serial port"),
            PhraseEntry("le port", "port"),
            PhraseEntry("le réseau", "network"),
            PhraseEntry("le câble Ethernet", "Ethernet cable"),
            PhraseEntry("le câble", "cable"),
            PhraseEntry("le processeur", "processor"),
            PhraseEntry("la mémoire", "memory"),
            PhraseEntry("la bibliothèque", "library"),
            PhraseEntry("le module", "module"),
            PhraseEntry("le logiciel", "software"),
            PhraseEntry("le matériel", "hardware"),
            PhraseEntry("l'émulation (f)", "emulation"),
            PhraseEntry("la simulation", "simulation")
        )
    )
)

@Composable
fun TechScreen(onBack: () -> Unit) {
    PhraseListScreen(
        title = "Tech",
        intro = "Tech vocabulary for the French-speaking workplace. Abbreviations: (m) = masculine, (f) = feminine, (pl) = plural.",
        sections = techSections,
        onBack = onBack
    )
}
