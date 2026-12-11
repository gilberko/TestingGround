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

private data class MarketMeetingLine(val speaker: String, val ar: String, val translit: String, val en: String)

private val marketMeetingDialogue = listOf(
    MarketMeetingLine("T", "مرحبا!", "Mar7aba!", "Hello!"),
    MarketMeetingLine("L", "هلا، أهلاً!", "Hala, ahlan!", "Hi, welcome!"),
    MarketMeetingLine("T", "شو اسمك؟", "Shu ismak?", "What's your name?"),
    MarketMeetingLine("L", "اسمي أحمد. وإنتا، شو اسمك؟", "Ismi A7mad. W inta, shu ismak?", "My name is Ahmad. And you, what's your name?"),
    MarketMeetingLine("T", "اسمي ماركو. تشرّفنا.", "Ismi Marco. Tsharrafna.", "My name is Marco. Nice to meet you."),
    MarketMeetingLine("L", "تشرّفنا! من وين إنتا؟", "Tsharrafna! Min wein inta?", "Nice to meet you! Where are you from?"),
    MarketMeetingLine("T", "أنا من إيطاليا. وإنتا؟", "Ana min Italia. W inta?", "I'm from Italy. And you?"),
    MarketMeetingLine("L", "أنا من هون، من البلد.", "Ana min hon, min el-balad.", "I'm from here, from the city."),
    MarketMeetingLine("T", "الشوق كتير حلو! هاي أول مرة بيجي هون.", "Is-suu2 ktir 7ilu! Hayi awwal marra biji hon.", "The market is very beautiful! This is my first time here."),
    MarketMeetingLine("L", "أهلاً فيك! بدك تشتري شي؟", "Ahlan fik! Biddak tishtiri shi?", "Welcome! Do you want to buy something?"),
    MarketMeetingLine("T", "أيوا، بس ما بعرف من وين أبدأ.", "Aywa, bas ma ba3rif min wein abda.", "Yes, but I don't know where to start."),
    MarketMeetingLine("L", "لازم تشتري زعتر — هون أحسن زعتر بالمنطقة.", "Lazem tishtiri za3tar — hon a7san za3tar bil-mante2a.", "You must buy za'atar — here is the best za'atar in the region."),
    MarketMeetingLine("T", "والزيتون؟", "W el-zeitun?", "And olives?"),
    MarketMeetingLine("L", "أيوا! الزيتون والزيت هون أحلى شي.", "Aywa! El-zeitun w el-zeit hon a7la shi.", "Yes! Olives and olive oil here are the best thing."),
    MarketMeetingLine("T", "ووين بشتري كنافة؟ بدي أجرب.", "W wein bishtiri knafe? Biddi ujrib.", "And where do I buy knafeh? I want to try it."),
    MarketMeetingLine("L", "روح عالمحل اللي قدام البوابة — أحسن كنافة بالبلد.", "Ru7 3al-ma7all illi 2uddam el-bawwabe — a7san knafe bi-el-balad.", "Go to the shop in front of the gate — the best knafeh in town."),
    MarketMeetingLine("T", "شكراً كتير، أحمد! إنتا كتير لطيف.", "Shukran ktir, A7mad! Inta ktir latif.", "Thank you very much, Ahmad! You are very kind."),
    MarketMeetingLine("L", "أهلاً فيك! تشرّفنا.", "Ahlan fik! Tsharrafna.", "You're welcome! Nice meeting you.")
)

private val marketMeetingWords = listOf(
    dNoun("اسم", "ism", "name", "m", "اسمين ismein", "أسامي asaami"),
    dNoun("سوق", "suu2", "market", "m", "سوقين suu2ein", "أسواق aswaa2", "in MSA it can also be feminine"),
    dNoun("مرّة", "marra", "time (one time), occasion", "f", "مرّتين marrtein (= twice)", "مرّات marraat (= times)"),
    dNoun("زعتر", "za3tar", "za'atar, thyme", "m", null, null, "uncountable — a bag of za'atar: kiis za3tar"),
    dNoun("زيتون", "zeituun", "olives", "m", null, null, "collective (olives in general). One olive: **زيتونة zeituune** (f) · two: **زيتونتين zeituuntein** · plural: **زيتونات zeituunaat**"),
    dNoun("زيت", "zeit", "oil, olive oil", "m", null, "زيوت zyuut", "usually uncountable; plural = kinds of oil"),
    dNoun("كنافة", "knaafe", "knafeh (sweet)", "f", null, null, "uncountable — a piece: 2iT3et knaafe"),
    dNoun("محلّ", "ma7all", "shop, place", "m", "محلّين ma7allein", "محلّات ma7allaat"),
    dNoun("بوّابة", "bawwaabe", "gate", "f", "بوّابتين bawwaabtein", "بوّابات bawwaabaat"),
    dNoun("منطقة", "manTi2a / manTa2a", "area, region", "f", "منطقتين manTi2tein", "مناطق manaaTi2"),
    dNoun("بلد", "balad", "town / the old city (also: country)", "m", "بلدين baladein", "بلاد blaad / بلدان buldaan", "gender varies: often feminine in speech (el-balad 7ilwe)"),
    dVerb("اشترى", "ishtara", "بيشتري biyishtiri", "to buy"),
    dVerb("عرف", "3irif", "بيعرف bya3rif", "to know"),
    dVerb("بدأ", "bada2 / bada", "بيبدا byibda", "to start"),
    dVerb("جرّب", "jarrab", "بيجرّب bijarrib", "to try"),
    dVerb("راح", "raa7", "بيروح biruu7", "to go"),
    dVerb("إجا", "ija", "بيجي biiji", "to come"),
    dAdj("حلو", "7ilu", "حلوة 7ilwe", "nice, beautiful, sweet"),
    dAdj("لطيف", "laTiif", "لطيفة laTiife", "kind, pleasant"),
    dAdj("أوّل", "awwal", "أولى uula", "first", "before a noun it doesn't change: awwal marra = the first time"),
    dAdj("أحسن", "a7san", "أحسن a7san", "better, the best", "comparative of mnii7 / kwayyes — same form for m and f"),
    dConj("و", "w- / wa-", "and"),
    dConj("بس", "bass", "but (also: only)"),
    dConj("اللي", "illi / elli", "that, which, who", "relative word: el-ma7all illi 2uddaam el-bawwaabe = the shop that is in front of the gate")
)

@Composable
private fun MarketMeetingSection(title: String) {
    Spacer(modifier = Modifier.height(16.dp))
    Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
    Spacer(modifier = Modifier.height(4.dp))
    HorizontalDivider()
    Spacer(modifier = Modifier.height(8.dp))
}

@Composable
private fun MarketMeetingCard(line: MarketMeetingLine, showArabic: Boolean) {
    val (containerColor, contentColor) = dialogueSpeakerColors(if (line.speaker == "T") 0 else 1)
    val labelColor = contentColor
    val speakerLabel = when (line.speaker) {
        "T" -> "T (tourist — Marco)"
        else -> "L (local — Ahmad)"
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
fun MarketMeetingScreen() {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp)
    ) {
        item { MarketMeetingSection("Arabic & Pronunciation") }
        items(marketMeetingDialogue) { line ->
            MarketMeetingCard(line = line, showArabic = true)
            Spacer(modifier = Modifier.height(6.dp))
        }
        item { MarketMeetingSection("English Translation") }
        items(marketMeetingDialogue) { line ->
            MarketMeetingCard(line = line, showArabic = false)
            Spacer(modifier = Modifier.height(6.dp))
        }
        dialogueWordsSection(marketMeetingWords)
        item { Spacer(modifier = Modifier.height(16.dp)) }
    }
}
