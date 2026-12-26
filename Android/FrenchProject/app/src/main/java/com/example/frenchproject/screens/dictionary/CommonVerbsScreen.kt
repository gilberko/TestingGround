package com.example.frenchproject.screens.dictionary

import androidx.compose.runtime.Composable
import com.example.frenchproject.screens.learning.PhraseEntry
import com.example.frenchproject.screens.learning.PhraseListScreen
import com.example.frenchproject.screens.learning.PhraseSection

private val commonVerbsSections = listOf(
    PhraseSection(
        "Essential Irregular Verbs",
        listOf(
            PhraseEntry("être", "to be", note = "je suis, tu es, il est, nous sommes, vous êtes, ils sont"),
            PhraseEntry("avoir", "to have", note = "j'ai, tu as, il a, nous avons, vous avez, ils ont"),
            PhraseEntry("aller", "to go", note = "je vais, tu vas, il va, nous allons, vous allez, ils vont"),
            PhraseEntry("faire", "to do / to make", note = "je fais, tu fais, il fait, nous faisons, vous faites, ils font"),
            PhraseEntry("dire", "to say / to tell", note = "je dis, tu dis, il dit, nous disons, vous dites, ils disent"),
            PhraseEntry("voir", "to see", note = "je vois, tu vois, il voit, nous voyons, vous voyez, ils voient"),
            PhraseEntry("venir", "to come", note = "je viens, tu viens, il vient, nous venons, vous venez, ils viennent"),
            PhraseEntry("pouvoir", "to be able to / can", note = "je peux, tu peux, il peut, nous pouvons, vous pouvez, ils peuvent"),
            PhraseEntry("vouloir", "to want", note = "je veux, tu veux, il veut, nous voulons, vous voulez, ils veulent"),
            PhraseEntry("savoir", "to know (a fact)", note = "je sais, tu sais, il sait, nous savons, vous savez, ils savent"),
            PhraseEntry("prendre", "to take", note = "je prends, tu prends, il prend, nous prenons, vous prenez, ils prennent"),
            PhraseEntry("mettre", "to put / to place", note = "je mets, tu mets, il met, nous mettons, vous mettez, ils mettent"),
            PhraseEntry("partir", "to leave / to depart", note = "je pars, tu pars, il part, nous partons, vous partez, ils partent"),
            PhraseEntry("appeler", "to call", note = "j'appelle, tu appelles, il appelle, nous appelons, vous appelez, ils appellent — note double-l"),
            PhraseEntry("écrire", "to write", note = "j'écris, tu écris, il écrit, nous écrivons, vous écrivez, ils écrivent"),
            PhraseEntry("lire", "to read", note = "je lis, tu lis, il lit, nous lisons, vous lisez, ils lisent"),
            PhraseEntry("boire", "to drink", note = "je bois, tu bois, il boit, nous buvons, vous buvez, ils boivent")
        )
    ),
    PhraseSection(
        "Regular -ER Verbs",
        listOf(
            PhraseEntry("parler", "to speak / to talk"),
            PhraseEntry("manger", "to eat", note = "nous mangeons — spelling change before -o"),
            PhraseEntry("écouter", "to listen (to)"),
            PhraseEntry("regarder", "to look at / to watch"),
            PhraseEntry("aimer", "to love / to like"),
            PhraseEntry("penser", "to think"),
            PhraseEntry("trouver", "to find"),
            PhraseEntry("donner", "to give"),
            PhraseEntry("rester", "to stay / to remain"),
            PhraseEntry("chercher", "to look for / to search"),
            PhraseEntry("travailler", "to work"),
            PhraseEntry("habiter", "to live (somewhere)"),
            PhraseEntry("arriver", "to arrive"),
            PhraseEntry("commencer", "to begin / to start"),
            PhraseEntry("utiliser", "to use"),
            PhraseEntry("montrer", "to show"),
            PhraseEntry("entrer", "to enter"),
            PhraseEntry("passer", "to pass / to spend (time)")
        )
    ),
    PhraseSection(
        "Regular -IR Verbs",
        listOf(
            PhraseEntry("finir", "to finish"),
            PhraseEntry("choisir", "to choose"),
            PhraseEntry("réussir", "to succeed"),
            PhraseEntry("grandir", "to grow up"),
            PhraseEntry("obéir", "to obey"),
            PhraseEntry("remplir", "to fill")
        )
    ),
    PhraseSection(
        "Regular -RE Verbs",
        listOf(
            PhraseEntry("vendre", "to sell"),
            PhraseEntry("répondre", "to answer / to respond"),
            PhraseEntry("attendre", "to wait (for)"),
            PhraseEntry("entendre", "to hear"),
            PhraseEntry("perdre", "to lose"),
            PhraseEntry("rendre", "to return / to give back"),
            PhraseEntry("comprendre", "to understand", note = "conjugates like prendre"),
            PhraseEntry("apprendre", "to learn", note = "conjugates like prendre")
        )
    )
)

@Composable
fun CommonVerbsScreen(onBack: () -> Unit) {
    PhraseListScreen(
        title = "Common Verbs",
        intro = "French verbs fall into three main groups: -ER, -IR, and -RE. Irregular verbs must be memorized individually. The conjugation shown in the note is the présent (present tense).",
        sections = commonVerbsSections,
        onBack = onBack
    )
}
