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

private data class NewsReporterDLine(val speaker: String, val ar: String, val translit: String, val en: String)

private val newsReporterDialogue = listOf(
    NewsReporterDLine("R", "لو سمحت! أنا رنا، صحفية من جريدة \"اليوم\". ممكن أسألك كم سؤال عن الحادث؟", "Law sama7t! Ana Rana, Sa7afiyye min jariidet \"el-Yom\". Mumkin as2alak kam su2aal 3an el-7aadis?", "Excuse me! I'm Rana, a reporter from the newspaper \"el-Yom\". Can I ask you a few questions about the accident?"),
    NewsReporterDLine("W", "تفضّلي، بس بسرعة، لأنّي مستعجل.", "TfaDDali, bass bi-sur3a, la2inni mista3jil.", "Go ahead, but quickly, because I'm in a hurry."),
    NewsReporterDLine("R", "شو صار بالزبط؟", "Shu Saar biz-zabT?", "What exactly happened?"),
    NewsReporterDLine("W", "كنت واقف عالإشارة، وفجأة سيّارة بيضا ضربت سيّارة حمرا من ورا.", "Kunt waa2if 3al-ishaara, w faj2a sayyaara bayDa Darbat sayyaara 7amra min wara.", "I was standing at the traffic light, and suddenly a white car hit a red car from behind."),
    NewsReporterDLine("R", "مين كان سايق السيّارة البيضا؟", "Miin kaan saayi2 es-sayyaara el-bayDa?", "Who was driving the white car?"),
    NewsReporterDLine("W", "زلمة كبير... يمكن عمره خمسين سنة. مش متأكّد.", "Zalame kbiir... yimkin 3umro khamsiin sane. Mish mit2akkid.", "An older man... maybe fifty years old. I'm not sure."),
    NewsReporterDLine("R", "ومين كان سايق هاي، الحمرا؟", "W miin kaan saayi2 hai, el-7amra?", "And who was driving this one, the red one?"),
    NewsReporterDLine("W", "صبيّة صغيرة، على ما بتذكّر... لا، والله ما بتذكّر منيح.", "Sabiyye Zghiire, 3ala ma batzakkar... la, wallah ma batzakkar mnii7.", "A young woman, as far as I remember... no, honestly, I don't remember well."),
    NewsReporterDLine("R", "وشو صار بعدين؟", "W shu Saar ba3dein?", "And what happened then?"),
    NewsReporterDLine("W", "الزلمة نزل من سيّارته وصار يصرخ عليها، وهي ضلّت قاعدة بالسيّارة. بعد شوي إجت الشرطة.", "Ez-zalame nizil min sayyaarto w Saar yiSrakh 3aleiha, w hiyye Dallat 2aa3de bis-sayyaara. Ba3d shwayy ijat esh-shurTa.", "The man got out of his car and started shouting at her, and she stayed sitting in the car. A bit later the police came."),
    NewsReporterDLine("R", "في حدا انجرح؟", "Fi 7ada injara7?", "Was anyone injured?"),
    NewsReporterDLine("W", "ما بعرف بالزبط. إجا الإسعاف وأخدها، بس مش متأكّد إذا كانت مجروحة ولّا بس خايفة.", "Ma ba3rif biz-zabT. Ija el-is3aaf w akhadha, bass mish mit2akkid iza kaanat majruu7a walla bass khaayfe.", "I don't know exactly. The ambulance came and took her, but I'm not sure if she was hurt or just scared."),
    NewsReporterDLine("R", "والإشارة، كانت حمرا ولّا خضرا؟", "W el-ishaara, kaanat 7amra walla khaDra?", "And the light, was it red or green?"),
    NewsReporterDLine("W", "هاد ما بتذكّره. ما كنت منتبه.", "Haad ma batzakkaro. Ma kunt mintibih.", "That I don't remember. I wasn't paying attention."),
    NewsReporterDLine("R", "طيّب. ممكن تيجي بكرا على مكتب الجريدة، تا تعطينا إفادة كاملة؟", "Tayyib. Mumkin tiiji bukra 3ala maktab ej-jariide, ta-ta3Tiina ifaade kaamle?", "OK. Could you come to the newspaper's office tomorrow to give us a full statement?"),
    NewsReporterDLine("W", "للأسف ما عندي وقت لهاد. وكمان لازم أعطي إفادتي بمركز الشرطة.", "Lal-asaf ma 3indi wa2t la-haad. W kamaan laazim a3Ti ifaadti b-markaz esh-shurTa.", "Unfortunately I don't have time for that. And I also have to give my statement at the police station."),
    NewsReporterDLine("R", "مفهوم. شكراً على وقتك، ويعطيك العافية.", "Mafhuum. Shukran 3ala wa2tak, w ya3Tiik el-3aafye.", "Understood. Thank you for your time, and take care."),
    NewsReporterDLine("W", "الله يعافيكي. مع السلامة.", "Allah y3aafiiki. Ma3 es-salaame.", "You too. Goodbye.")
)

private val newsReporterNotes = listOf(
    "صحفي / صحفية — Sa7afi / Sa7afiyye — journalist, reporter (m / f), from صحيفة Sa7iife = newspaper. A TV or field correspondent is مراسل / مراسلة — muraasil / muraasle.",
    "Who talks to whom: Rana speaks to a man, so she says as2alak (ask you, m), tiiji (you come, m), wa2tak (your time, m). Kariim answers a woman: tfaDDali (not tfaDDal) and Allah y3aafiiki (not y3aafiik).",
    "حادث — 7aadis — accident (also حادثة 7aadse). A car accident = 7aadis sayyaara / 7aadis seir (traffic accident).",
    "Darab / yiDrab = to hit. Darbat (she hit) because sayyaara is feminine. The news would say صدمت Sadamat (collided with / ran into).",
    "saa2 / ysuu2 = to drive; saayi2 = driving / driver (participle): miin kaan saayi2…? = who was driving…?",
    "Being unsure: mish mit2akkid (m) / mit2akkde (f) — I'm not sure · ma batzakkar — I don't remember (same for m and f) · 3ala ma batzakkar — as far as I remember · yimkin — maybe · ma ba3rif biz-zabT — I don't know exactly.",
    "Saar + present verb = started to: Saar yiSrakh = he started shouting. Dall + participle = kept / stayed: Dallat 2aa3de = she stayed sitting.",
    "injara7 = got injured (in- passive of jara7, to wound); majruu7 / majruu7a = injured, hurt. الإسعاف — el-is3aaf — the ambulance (lit. \"first aid\").",
    "إفادة — ifaade — a statement (to the police or a paper); a3Ta ifaade = to give a statement; ifaadti = my statement. Formal also شهادة shahaade = testimony.",
    "ta- + verb = in order to (Lebanese/Palestinian, like 3ashaan): ta-ta3Tiina = so that you give us. la-l-asaf (said lal-asaf) = unfortunately.",
    "mintibih = paying attention (m; f mintibha). ma kunt mintibih = I wasn't paying attention."
)

@Composable
private fun NewsReporterSection(title: String) {
    Spacer(modifier = Modifier.height(16.dp))
    Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
    Spacer(modifier = Modifier.height(4.dp))
    HorizontalDivider()
    Spacer(modifier = Modifier.height(8.dp))
}

@Composable
private fun NewsReporterCard(line: NewsReporterDLine, showArabic: Boolean) {
    val (containerColor, contentColor) = dialogueSpeakerColors(if (line.speaker == "R") 2 else 0)
    val speakerLabel = if (line.speaker == "R") "Rana (reporter)" else "Kariim (witness)"
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = containerColor, contentColor = contentColor)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(
                text = speakerLabel,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = contentColor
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
                    text = fixArabizi(line.translit),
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
fun NewsReporterDialogueScreen() {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp)
    ) {
        item {
            Text(
                text = "There's been a car accident at a junction. Rana, a newspaper reporter, stops Kariim, who saw it happen. He tries to help — but he isn't sure about everything, and he's in a hurry.",
                style = MaterialTheme.typography.bodyMedium,
                fontStyle = FontStyle.Italic
            )
        }
        item { NewsReporterSection("Arabic & Pronunciation") }
        items(newsReporterDialogue) { line ->
            NewsReporterCard(line = line, showArabic = true)
            Spacer(modifier = Modifier.height(6.dp))
        }
        item { NewsReporterSection("English Translation") }
        items(newsReporterDialogue) { line ->
            NewsReporterCard(line = line, showArabic = false)
            Spacer(modifier = Modifier.height(6.dp))
        }
        item { NewsReporterSection("Notes") }
        items(newsReporterNotes) { note ->
            Text(
                text = fixArabizi("• $note"),
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(vertical = 3.dp)
            )
        }
        dialogueWordsSection(newsReporterWords)
        item { Spacer(modifier = Modifier.height(16.dp)) }
    }
}

private val newsReporterWords = listOf(
    dNoun("حادث", "7aadis", "accident", "m", "حادثين 7aadsein", "حوادث 7awaadis"),
    dNoun("سيّارة", "sayyaara", "car", "f", "سيّارتين sayyaartein", "سيّارات sayyaaraat"),
    dNoun("إشارة", "ishaara", "traffic light (also: sign, signal)", "f", "إشارتين ishaartein", "إشارات ishaaraat"),
    dNoun("جريدة", "jariide", "newspaper", "f", "جريدتين jariidtein", "جرايد jaraayid"),
    dNoun("صحفي", "Sa7afi", "journalist, reporter", "m", "صحفيّين Sa7afiyyein", "صحفيّين Sa7afiyyiin", "f: صحفيّة Sa7afiyye"),
    dNoun("سؤال", "su2aal", "question", "m", "سؤالين su2aalein", "أسئلة as2ile"),
    dNoun("شرطة", "shurTa", "police", "f", null, null, "collective; a policeman = شرطي shurTi"),
    dNoun("إسعاف", "is3aaf", "ambulance (lit. first aid)", "m", null, null, "the ambulance = el-is3aaf; also سيّارة إسعاف sayyaarat is3aaf"),
    dNoun("مكتب", "maktab", "office", "m", "مكتبين maktabein", "مكاتب makaatib"),
    dNoun("إفادة", "ifaade", "statement (to police / a paper)", "f", "إفادتين ifaadtein", "إفادات ifaadaat"),
    dNoun("مركز", "markaz", "centre; markaz esh-shurTa = police station", "m", "مركزين markazein", "مراكز maraakiz"),
    dNoun("وقت", "wa2t", "time", "m", "وقتين wa2tein", "أوقات aw2aat"),
    dVerb("صار", "Saar", "بيصير biSiir", "to happen; Saar + verb = to start (doing)"),
    dVerb("ضرب", "Darab", "بيضرب byiDrab", "to hit", "formal / news: صدم Sadam (to collide with)"),
    dVerb("ساق", "saa2", "بيسوق bisuu2", "to drive"),
    dVerb("نزل", "nizil", "بينزل byinzal", "to get out / off (a car), to go down"),
    dVerb("صرخ", "Sarakh", "بيصرخ byiSrakh", "to shout, to scream", "Saar yiSrakh 3aleiha = he started shouting at her"),
    dVerb("ضلّ", "Dall", "بيضلّ biDall", "to stay, to keep (doing)"),
    dVerb("انجرح", "injara7", "بينجرح byinjiri7", "to get injured"),
    dVerb("إجا", "ija", "بيجي biiji", "to come", "she came = ijat"),
    dVerb("أخد", "akhad", "بياخد byaakhud", "to take"),
    dVerb("تذكّر", "tzakkar", "بيتذكّر byitzakkar", "to remember", "ma batzakkar = I don't remember (m and f)"),
    dVerb("أعطى", "a3Ta", "بيعطي bya3Ti", "to give", "a3Ta ifaade = to give a statement"),
    dAdj("أبيض", "abyaD", "بيضا bayDa", "white"),
    dAdj("أحمر", "a7mar", "حمرا 7amra", "red"),
    dAdj("أخضر", "akhDar", "خضرا khaDra", "green"),
    dAdj("متأكّد", "mit2akkid", "متأكّدة mit2akkde", "sure"),
    dAdj("مجروح", "majruu7", "مجروحة majruu7a", "injured, hurt"),
    dAdj("خايف", "khaayif", "خايفة khaayfe", "scared, afraid"),
    dAdj("مستعجل", "mista3jil", "مستعجلة mista3jle", "in a hurry"),
    dAdj("منتبه", "mintibih", "منتبهة mintibha", "paying attention"),
    dPrep("على", "3ala / 3a-", "on, at; at (someone); for", "waa2if **3al**-ishaara = standing at the traffic light · yiSrakh **3alei**ha = shouting at her · shukran **3ala** wa2tak = thanks for your time · **3ala** ma batzakkar = as far as I remember"),
    dPrep("من", "min", "from", "Darbat sayyaara 7amra **min** wara = hit a red car from behind · nizil **min** sayyaarto = got out of his car"),
    dPrep("ورا", "wara", "behind", "min **wara** = from behind"),
    dPrep("بـ", "b- / bi- (bil- = bi + il)", "in, at; with", "**biz**-zabT = exactly · 2aa3de **bis**-sayyaara = sitting in the car · **b**-markaz esh-shurTa = at the police station · **bi**-sur3a = quickly"),
    dPrep("بعد", "ba3d", "after", "**ba3d** shwayy = after a while"),
    dPrep("لـ", "la- / li-", "for, to", "ma 3indi wa2t **la**-haad = I don't have time for that"),
    dPrep("مع", "ma3", "with", "**ma3** es-salaame = goodbye (lit. with safety)"),
    dConj("إذا", "iza", "if, whether"),
    dConj("ولّا", "walla", "or (in questions)", "7amra walla khaDra? = red or green?"),
    dConj("بس", "bass", "but; just, only"),
    dConj("لأنّ", "la2inn-", "because", "la2inni = because I")
)
