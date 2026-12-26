package com.example.frenchproject.screens.dictionary

import androidx.compose.runtime.Composable
import com.example.frenchproject.screens.learning.PhraseEntry
import com.example.frenchproject.screens.learning.PhraseListScreen
import com.example.frenchproject.screens.learning.PhraseSection

private val foodSections = listOf(
    PhraseSection(
        "Meals & General",
        listOf(
            PhraseEntry("le petit-déjeuner", "breakfast"),
            PhraseEntry("le déjeuner", "lunch"),
            PhraseEntry("le dîner", "dinner"),
            PhraseEntry("le goûter", "snack (afternoon)"),
            PhraseEntry("la nourriture", "food")
        )
    ),
    PhraseSection(
        "Utensils & Tableware",
        listOf(
            PhraseEntry("le couteau", "knife"),
            PhraseEntry("la fourchette", "fork"),
            PhraseEntry("la cuillère", "spoon"),
            PhraseEntry("la cuillère à soupe", "tablespoon"),
            PhraseEntry("la cuillère à café", "teaspoon"),
            PhraseEntry("l'assiette (f.)", "plate"),
            PhraseEntry("le verre", "glass"),
            PhraseEntry("la tasse", "cup")
        )
    ),
    PhraseSection(
        "Drinks",
        listOf(
            PhraseEntry("l'eau (f.)", "water"),
            PhraseEntry("le café", "coffee"),
            PhraseEntry("le thé", "tea"),
            PhraseEntry("le lait", "milk"),
            PhraseEntry("le vin", "wine"),
            PhraseEntry("la bière", "beer")
        )
    ),
    PhraseSection(
        "Meat",
        listOf(
            PhraseEntry("la viande", "meat"),
            PhraseEntry("le poulet", "chicken")
        )
    ),
    PhraseSection(
        "Vegetables",
        listOf(
            PhraseEntry("les pommes de terre (f.)", "potatoes"),
            PhraseEntry("les carottes (f.)", "carrots"),
            PhraseEntry("les oignons (m.)", "onions"),
            PhraseEntry("les poivrons (m.)", "peppers"),
            PhraseEntry("les concombres (m.)", "cucumbers"),
            PhraseEntry("le persil", "parsley"),
            PhraseEntry("l'aubergine (f.)", "eggplant"),
            PhraseEntry("la patate douce", "sweet potato"),
            PhraseEntry("l'ail (m.)", "garlic"),
            PhraseEntry("les olives (f.)", "olives"),
            PhraseEntry("le maïs", "corn")
        )
    ),
    PhraseSection(
        "Pantry & Grains",
        listOf(
            PhraseEntry("le pain", "bread"),
            PhraseEntry("le riz", "rice"),
            PhraseEntry("les pâtes (f.) / les nouilles (f.)", "pasta / noodles"),
            PhraseEntry("la farine", "flour"),
            PhraseEntry("le blé", "wheat"),
            PhraseEntry("le beurre", "butter"),
            PhraseEntry("l'huile (f.)", "oil"),
            PhraseEntry("l'huile d'olive (f.)", "olive oil"),
            PhraseEntry("le sel", "salt"),
            PhraseEntry("la salade", "salad"),
            PhraseEntry("la soupe", "soup")
        )
    )
)

@Composable
fun FoodScreen(onBack: () -> Unit) {
    PhraseListScreen(
        title = "Food",
        intro = "French food nouns have grammatical gender shown by the article: le (masculine), la (feminine), l' (before vowel), les (plural). The plural article les does not reveal gender — it is noted in parentheses.",
        sections = foodSections,
        onBack = onBack
    )
}
