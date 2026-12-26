package com.example.frenchproject.screens.dictionary

import androidx.compose.runtime.Composable
import com.example.frenchproject.screens.learning.PhraseEntry
import com.example.frenchproject.screens.learning.PhraseListScreen
import com.example.frenchproject.screens.learning.PhraseSection

private val animalsSections = listOf(
    PhraseSection(
        "Pets — Animaux domestiques",
        listOf(
            PhraseEntry("le chien", "dog"),
            PhraseEntry("la chienne", "female dog / bitch"),
            PhraseEntry("le chat", "cat (male)"),
            PhraseEntry("la chatte", "cat (female)"),
            PhraseEntry("le lapin", "rabbit"),
            PhraseEntry("le hamster", "hamster"),
            PhraseEntry("le perroquet", "parrot"),
            PhraseEntry("le poisson rouge", "goldfish"),
            PhraseEntry("la tortue", "turtle / tortoise"),
            PhraseEntry("le cochon d'Inde", "guinea pig")
        )
    ),
    PhraseSection(
        "Farm Animals — Animaux de la ferme",
        listOf(
            PhraseEntry("la vache", "cow"),
            PhraseEntry("le taureau", "bull"),
            PhraseEntry("le cheval", "horse"),
            PhraseEntry("la jument", "mare"),
            PhraseEntry("le mouton", "sheep"),
            PhraseEntry("la brebis", "ewe (female sheep)"),
            PhraseEntry("le cochon / le porc", "pig"),
            PhraseEntry("la poule", "hen"),
            PhraseEntry("le coq", "rooster"),
            PhraseEntry("le poulet", "chicken (meat)"),
            PhraseEntry("le canard", "duck"),
            PhraseEntry("l'oie (f)", "goose"),
            PhraseEntry("la dinde", "turkey (female)"),
            PhraseEntry("la chèvre", "goat"),
            PhraseEntry("l'âne (m)", "donkey"),
            PhraseEntry("le bœuf", "ox / beef")
        )
    ),
    PhraseSection(
        "Wild Animals — Animaux sauvages",
        listOf(
            PhraseEntry("le lion", "lion"),
            PhraseEntry("la lionne", "lioness"),
            PhraseEntry("le tigre", "tiger"),
            PhraseEntry("l'éléphant (m)", "elephant"),
            PhraseEntry("la girafe", "giraffe"),
            PhraseEntry("le zèbre", "zebra"),
            PhraseEntry("le singe", "monkey / ape"),
            PhraseEntry("l'ours (m)", "bear"),
            PhraseEntry("le loup", "wolf"),
            PhraseEntry("le renard", "fox"),
            PhraseEntry("le cerf", "deer / stag"),
            PhraseEntry("l'écureuil (m)", "squirrel"),
            PhraseEntry("le sanglier", "wild boar"),
            PhraseEntry("le lapin sauvage", "wild rabbit"),
            PhraseEntry("le rhinocéros", "rhinoceros"),
            PhraseEntry("l'hippopotame (m)", "hippopotamus"),
            PhraseEntry("le léopard", "leopard"),
            PhraseEntry("la hyène", "hyena")
        )
    ),
    PhraseSection(
        "Sea Life — Vie marine",
        listOf(
            PhraseEntry("le poisson", "fish"),
            PhraseEntry("le requin", "shark"),
            PhraseEntry("le dauphin", "dolphin"),
            PhraseEntry("la baleine", "whale"),
            PhraseEntry("le crabe", "crab"),
            PhraseEntry("le homard", "lobster"),
            PhraseEntry("la pieuvre", "octopus"),
            PhraseEntry("la méduse", "jellyfish"),
            PhraseEntry("le phoque", "seal"),
            PhraseEntry("la crevette", "shrimp / prawn"),
            PhraseEntry("la raie", "ray (fish)")
        )
    ),
    PhraseSection(
        "Birds — Oiseaux",
        listOf(
            PhraseEntry("l'oiseau (m)", "bird"),
            PhraseEntry("l'aigle (m)", "eagle"),
            PhraseEntry("le hibou", "owl"),
            PhraseEntry("le perroquet", "parrot"),
            PhraseEntry("le manchot", "penguin", note = "In everyday French often called le pingouin, which is strictly the auk"),
            PhraseEntry("le flamant rose", "flamingo"),
            PhraseEntry("le moineau", "sparrow"),
            PhraseEntry("le corbeau", "crow / raven"),
            PhraseEntry("la colombe", "dove"),
            PhraseEntry("le pigeon", "pigeon"),
            PhraseEntry("le canari", "canary"),
            PhraseEntry("la cigogne", "stork")
        )
    ),
    PhraseSection(
        "Reptiles & Amphibians",
        listOf(
            PhraseEntry("le serpent", "snake"),
            PhraseEntry("la grenouille", "frog"),
            PhraseEntry("le lézard", "lizard"),
            PhraseEntry("le crocodile", "crocodile"),
            PhraseEntry("la tortue", "turtle / tortoise"),
            PhraseEntry("le caméléon", "chameleon"),
            PhraseEntry("le crapaud", "toad")
        )
    )
)

@Composable
fun AnimalsScreen(onBack: () -> Unit) {
    PhraseListScreen(
        title = "Animals",
        intro = "French animal nouns have grammatical gender. Each entry shows the article (le / la / l') which indicates the gender. Many animals have distinct masculine and feminine forms.",
        sections = animalsSections,
        onBack = onBack
    )
}
