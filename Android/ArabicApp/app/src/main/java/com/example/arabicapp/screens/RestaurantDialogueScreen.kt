package com.example.arabicapp.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.unit.dp

private data class RestaurantDLine(val speaker: String, val ar: String, val translit: String, val en: String)

private val restaurantDDialogue = listOf(
    RestaurantDLine("W", "مسا الخير! أهلاً وسهلاً.", "Masa el-khir! Ahlan w sahlan.", "Good evening! Welcome."),
    RestaurantDLine("A", "مسا النور! منيح، شكراً.", "Masa el-nur! Mni7, shukran.", "Good evening! Fine, thank you."),
    RestaurantDLine("W", "بدكم تشوفوا المنيو؟", "Biddkum tshufu el-minyu?", "Would you like to see the menu?"),
    RestaurantDLine("B", "أيوا، من فضلك.", "Aywa, min fadlak.", "Yes, please."),
    RestaurantDLine("W", "تفضّلوا. اليوم عنّا منسف، مقلوبة، وفرّوج مشوي.", "Tfaddalu. El-yom 3inna mansaf, ma2lube, w farrouj mashwi.", "Here you go. Today we have mansaf, maqluba, and grilled chicken."),
    RestaurantDLine("A", "شو هو المنسف؟", "Shu huwwe el-mansaf?", "What is mansaf?"),
    RestaurantDLine("W", "المنسف طبخة وطنية — لحمة غنم مع رز وصلص الجميد. كتير لذيذ.", "El-mansaf tabkha wataniyye — la7me ghanam ma3 ruzz w sals el-jameed. Ktir laziz.", "Mansaf is a national dish — lamb with rice and jameed sauce. Very delicious."),
    RestaurantDLine("B", "والمقلوبة؟", "W il-ma2lube?", "And the maqluba?"),
    RestaurantDLine("W", "المقلوبة رز مع خضرا ودجاج. بينحبّوها الكل.", "El-ma2lube ruzz ma3 khudra w djaj. Bin7ibbuha el-kull.", "Maqluba is rice with vegetables and chicken. Everyone loves it."),
    RestaurantDLine("B", "بدي فرّوج مشوي. بكم؟", "Biddi farrouj mashwi. Bikam?", "I'd like the grilled chicken. How much is it?"),
    RestaurantDLine("W", "بثمانية وعشرين شيكل.", "Bi tmaniyye w ishrin shekel.", "Twenty-eight shekels."),
    RestaurantDLine("A", "بدي منسف. بكم؟", "Biddi mansaf. Bikam?", "I'd like the mansaf. How much is it?"),
    RestaurantDLine("W", "بخمسة وثلاثين شيكل.", "Bi khamse w talatin shekel.", "Thirty-five shekels."),
    RestaurantDLine("A", "كويّس. وشو في للمشرب؟", "Kwayyes. W shu fi lil-mashreb?", "Good. And what do you have to drink?"),
    RestaurantDLine("W", "عندنا قهوة، شاي، عصير، وماء.", "Indna 2ahwe, shai, 3asir, w mayy.", "We have coffee, tea, juice, and water."),
    RestaurantDLine("B", "بدي شاي، شكراً.", "Biddi shai, shukran.", "I'd like tea, thank you."),
    RestaurantDLine("A", "وأنا بدي قهوة، لو سمحت.", "W ana biddi 2ahwe, law sama7t.", "And I'd like coffee, please."),
    RestaurantDLine("W", "تمام! بيجي عالطول.", "Tamam! Byeji 3at-tool.", "Alright! Coming right away.")
)

private val restaurantWords = listOf(
    dNoun("منيو", "minyu", "menu", "m", null, null, "loanword; formal: قائمة الطعام 2aa2imet eT-Ta3aam (f)"),
    dNoun("منسف", "mansaf", "mansaf (lamb, rice and jameed dish)", "m", "منسفين mansafein", "مناسف manaasif"),
    dNoun("مقلوبة", "ma2luube", "maqluba (upside-down rice dish)", "f", "مقلوبتين ma2luubtein", "مقلوبات ma2luubaat"),
    dNoun("فرّوج", "farruuj", "chicken (a whole bird, for cooking)", "m", "فرّوجين farruujein", "فراريج faraariij"),
    dNoun("جاج", "jaaj / djaaj", "chicken (meat), chickens", "m", null, null, "collective. One chicken: **جاجة jaaje** (f) · two: **جاجتين jaajtein** · plural: **جاجات jaajaat**"),
    dNoun("لحمة", "la7me", "meat", "f", null, "لحوم l7uum", "uncountable; plural = kinds of meat"),
    dNoun("غنم", "ghanam", "sheep (lamb meat: la7met ghanam)", "m", null, null, "collective — one sheep: **نعجة na3je** (f, ewe) / **خاروف khaaruuf** (m, ram / lamb)"),
    dNoun("رز", "ruzz / rizz", "rice", "m", null, null, "uncountable"),
    dNoun("خضرة", "khuDra", "vegetables", "f", null, "خضار khuDaar", "collective; khuDaar is also used for 'vegetables'"),
    dNoun("طبخة", "Tabkha", "dish, cooked meal", "f", "طبختين Tabkhtein", "طبخات Tabkhaat"),
    dNoun("شيكل", "shekel", "shekel", "m", "شيكلين shekelein", "شواقل shawaa2il"),
    dNoun("قهوة", "2ahwe", "coffee", "f", "قهوتين 2ahwtein (= two coffees)", "قهوات 2ahwaat"),
    dNoun("شاي", "shaay", "tea", "m", null, null, "uncountable — two teas: kaasein shaay (two glasses of tea)"),
    dNoun("عصير", "3aSiir", "juice", "m", "عصيرين 3aSiirein", "عصاير 3aSaayir"),
    dNoun("مي", "mayy", "water", "f", null, null, "uncountable and feminine: el-mayy baarde = the water is cold"),
    dVerb("شاف", "shaaf", "بيشوف bishuuf", "to see"),
    dVerb("حبّ", "7abb", "بيحبّ bi7ibb", "to love, to like"),
    dVerb("إجا", "ija", "بيجي biiji", "to come", "byiji 3aT-Tuul = it's coming right away"),
    dVerb("تفضّل", "tfaDDal", "بيتفضّل bitfaDDal", "to be so kind; tfaDDal / tfaDDalu = here you go, please"),
    dAdj("مشوي", "mashwi", "مشوية mashwiyye", "grilled"),
    dAdj("لذيذ", "laziiz", "لذيذة laziize", "tasty, delicious"),
    dAdj("وطني", "waTani", "وطنية waTaniyye", "national"),
    dAdj("كويّس", "kwayyes", "كويّسة kwayyse", "good"),
    dPrep("مع", "ma3", "with", "la7me ghanam **ma3** ruzz = lamb with rice · with me: ma3i"),
    dPrep("بـ", "b- / bi-", "for (a price); in, at", "**bi**kam? = for how much? · **bi** tmaniyye w 3ishriin shekel = for 28 shekels"),
    dPrep("لـ", "la- / li- (lil- = li + il)", "for, to", "shu fi **lil**-mashrab? = what is there for drinking?"),
    dPrep("على", "3ala / 3a-", "on, onto; to", "byiji **3aT**-Tuul = it comes right away (3ala + iT-Tuul, lit. on the length)"),
    dPrep("من", "min", "from; of", "**min** faDlak = please (lit. from your kindness)"),
    dConj("و", "w- / wa-", "and")
)

@Composable
private fun RestaurantDSection(title: String) {
    Spacer(modifier = Modifier.height(16.dp))
    Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
    Spacer(modifier = Modifier.height(4.dp))
    HorizontalDivider()
    Spacer(modifier = Modifier.height(8.dp))
}

@Composable
private fun RestaurantDCard(line: RestaurantDLine, showArabic: Boolean) {
    val (containerColor, contentColor) = dialogueSpeakerColors(
        when (line.speaker) {
            "A" -> 0
            "B" -> 2
            else -> 1
        }
    )
    val labelColor = contentColor
    val speakerLabel = when (line.speaker) {
        "A" -> "A (friend)"
        "B" -> "B (friend)"
        else -> "W (waiter)"
    }
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = containerColor, contentColor = contentColor)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(
                text = speakerLabel,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = labelColor
            )
            Spacer(modifier = Modifier.height(4.dp))
            if (showArabic) {
                Text(
                    text = line.ar,
                    style = MaterialTheme.typography.bodyLarge.copy(textDirection = TextDirection.Rtl),
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = line.translit,
                    style = MaterialTheme.typography.bodyMedium,
                    fontStyle = FontStyle.Italic,
                    color = contentColor.copy(alpha = 0.8f)
                )
            } else {
                Text(
                    text = line.en,
                    style = MaterialTheme.typography.bodyMedium,
                    fontStyle = FontStyle.Italic,
                    color = contentColor.copy(alpha = 0.8f)
                )
            }
        }
    }
}

@Composable
fun RestaurantDialogueScreen() {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp)
    ) {
        item { RestaurantDSection("Arabic & Pronunciation") }
        items(restaurantDDialogue) { line ->
            RestaurantDCard(line = line, showArabic = true)
            Spacer(modifier = Modifier.height(6.dp))
        }
        item { RestaurantDSection("English Translation") }
        items(restaurantDDialogue) { line ->
            RestaurantDCard(line = line, showArabic = false)
            Spacer(modifier = Modifier.height(6.dp))
        }
        dialogueWordsSection(restaurantWords)
        item { Spacer(modifier = Modifier.height(16.dp)) }
    }
}
