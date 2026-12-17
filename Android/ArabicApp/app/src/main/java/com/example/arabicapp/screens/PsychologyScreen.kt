package com.example.arabicapp.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

// Simple Dictionary → Psychology. Word lines are bold in English, Arabic and arabizi (user request).
@Composable
fun PsychologyScreen() {
    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        PSNote("Words for psychology, therapy, feelings and the mind. Palestinian first, Lebanese/Syrian where it differs. Many of these words come from the root ن-ف-س nafs (soul, self), the same as Hebrew נפש.")

        PSSectionHeader("The Field and the Professionals")
        PSWord("psychology — علم النفس — 3ilm en-nafs  (lit. the science of the soul)")
        PSInfo("psychological / mental: نفسي nafsi (m) / نفسية nafsiyye (f) · mental health: الصحّة النفسية eS-Sa77a en-nafsiyye")
        PSWord("psychologist — أخصائي نفسي / أخصائية نفسية — akhiSSaa2i nafsi (m) / akhiSSaa2iyye nafsiyye (f)")
        PSInfo("pl: أخصائيين نفسيين akhiSSaa2iyyiin nafsiyyiin · also: عالم نفس 3aalim nafs (a researcher / scientist)")
        PSWord("therapist — معالج نفسي / معالجة نفسية — mu3aalij nafsi (m) / mu3aalije nafsiyye (f)")
        PSWord("psychiatrist — طبيب نفسي / طبيبة نفسية — Tabiib nafsi (m) / Tabiibe nafsiyye (f)")
        PSInfo("everyday: دكتور نفسي doktoor nafsi / دكتورة نفسية doktoora nafsiyye · pl: أطبّاء نفسيين aTibbaa2 nafsiyyiin")
        PSSmall("A psychiatrist is a medical doctor (Tabiib), a psychologist is not (akhiSSaa2i = specialist). In everyday talk people often say doktoor nafsi for both.")

        PSSectionHeader("Therapy and Techniques")
        PSWord("therapy — علاج نفسي — 3ilaaj nafsi  (3ilaaj = treatment)")
        PSInfo("a therapy session: جلسة jalse (f) · pl: جلسات jalsaat · I go to therapy: **bruu7 3ala 3ilaaj nafsi**")
        PSWord("hypnosis — تنويم مغناطيسي — tanwiim maghnaaTiisi  (lit. magnetic putting-to-sleep)")
        PSWord("meditation — تأمّل — ta2ammul")
        PSInfo("to meditate: تأمّل t2ammal / بيتأمّل byit2ammal · the same word also means to contemplate, to gaze at")

        PSSectionHeader("Feelings in General")
        PSWord("feelings — مشاعر — mashaa3ir  (Leb: mashaa3er;  your \"mesh3er\")")
        PSInfo("singular: شعور shu3uur (a feeling, m) · pl: مشاعر mashaa3ir")
        PSWord("feelings / sensations — أحاسيس — a7aasiis  (your \"a7ases\")")
        PSInfo("singular: إحساس i7saas (a feeling, a sense, m) · same root as 7ass (to feel)")
        PSWord("emotions — عواطف — 3awaaTif")
        PSInfo("singular: عاطفة 3aaTfe (f) · emotional: عاطفي 3aaTfi (m) / عاطفية 3aaTfiyye (f)")
        PSWord("to feel — حسّ — 7ass / بحسّ — b7iss (I feel)  (your \"7es\")")
        PSInfo("**7es** is the verb: **7asseit** = I felt (Leb **7asset**) · **bti7iss** = you feel (m) · the noun is إحساس i7saas")
        PSWord("awareness / consciousness — وعي — wa3i  (your \"wa3e\")")
        PSInfo("aware: واعي waa3i (m) / واعية waa3ye (f) · unconscious: اللاوعي el-la-wa3i (the unconscious)")

        PSSectionHeader("Emotions")
        PSWord("love — حبّ — 7ubb")
        PSInfo("to love: حبّ 7abb / بحبّ b7ibb (I love) · in love: مغروم maghruum (m) / مغرومة maghruume (f)")
        PSWord("anger — غضب — ghaDab")
        PSInfo("angry: غضبان ghaDbaan (m) / غضبانة ghaDbaane (f) · everyday: معصّب mi3aSSib / معصبة mi3aSSbe")
        PSSmall("Nervous / short-tempered: عصبي 3aSabi — from عصب 3aSab (nerve), the same root as Hebrew עצב (nerve), עצבים, עצבני. So kunt mi3aSSib ≈ הייתי עצבני.")
        PSWord("being upset / hurt feelings — زعل — za3al")
        PSInfo("upset: زعلان za3laan (m) / زعلانة za3laane (f) · don't be upset: **la tiz3al** · I upset him: **za33alto**")
        PSWord("panic / terror — ذعر — zu3r  (formal;  dh → z in speech)")
        PSSmall("You wrote \"za3ar\": there is no common Levantine feeling-word za3ar. You probably heard za3al (upset, very common) or zu3r (panic, more formal). Both are here; if neither fits, ask your teacher which one it was.")
        PSWord("tension / stress — توتّر — tawattur  (your \"tawatour\")")
        PSInfo("stressed / tense: متوتّر mitwattir (m) / متوتّرة mitwattre (f) · people also just say stress: **3indi stress**")
        PSWord("anxiety / worry — قلق — 2ala2")
        PSInfo("worried: قلقان 2al2aan (m) / قلقانة 2al2aane (f) · don't worry: **la ti2la2** · **la t7mal hamm** (Pal) / **ma t3attil hamm** (Leb)")
        PSWord("fear — خوف — khoof")
        PSInfo("afraid: خايف khaayif (m) / خايفة khaayfe (f) · to be afraid of: **khaaf min** · I'm afraid of dogs: **bkhaaf min el-klaab**")
        PSWord("boredom / being fed up — زهق — zaha2")
        PSInfo("bored / fed up: زهقان zah2aan (m) / زهقانة zah2aane (f) · I'm fed up: **zhi2t**")
        PSWord("hatred — كره — kurh")
        PSInfo("to hate: كره kirih / بيكره byikrah · I hate: **bakrah**")
        PSWord("optimistic — متفائل — mitfaa2il (m) / mitfaa2le (f)  (your \"metfe2el\")")
        PSInfo("optimism: تفاؤل tafaa2ul · pessimistic: متشائم mitshaa2im (m) / **mitshaa2me** (f) · pessimism: تشاؤم tashaa2um")
        PSWord("happiness — سعادة — sa3aade")
        PSInfo("happy: مبسوط mabsuuT (m) / مبسوطة mabsuuTa (f) · formal: سعيد sa3iid / سعيدة sa3iide")
        PSWord("sadness — حزن — 7uzn")
        PSInfo("sad: حزين 7aziin (m) / حزينة 7aziine (f)")

        PSSectionHeader("The Self and Personality")
        PSWord("self-confidence — ثقة بالنفس — si2a bin-nafs  (formal: thi2a)")
        PSSmall("A different word from ساعة sa3a (hour)! ثقة (trust) is spelled with th and q: th → s and q → 2 in speech, so thi2a / si2a. ساعة has a 3ein in the middle: sa3a. They only sound alike to a learner's ear.")
        PSInfo("trust: ثقة si2a (f) · I trust you: **ana waasi2 fiik** / **3indi si2a fiik** · confident: واثق من حاله waasi2 min 7aalo")
        PSWord("personality / character — شخصية — shakhSiyye")
        PSInfo("yes, from شخص shakhS (a person) · a strong personality: **shakhSiyye 2awiyye** · pl: شخصيات shakhSiyyaat")
        PSWord("human being — إنسان — insaan  (your \"ensen\")")
        PSInfo("pl: ناس naas (people) / بشر bashar (humans) · humane / humanity: إنساني insaani / إنسانية insaaniyye")
        PSWord("habit — عادة — 3aade")
        PSInfo("pl: عادات 3aadaat (your \"3adet\") · normally / usually: عادةً 3aadatan · normal: عادي 3aadi")
        PSWord("belief — اعتقاد — i3ti2aad")
        PSInfo("pl: اعتقادات i3ti2aadaat (your \"e3te2adet\") · to believe / think: اعتقد i3ta2ad / بعتقد ba3ti2id")
        PSWord("behavior — تصرّف — taSarruf")
        PSInfo("pl: تصرّفات taSarrufaat (your \"tasaroufet\") · to behave / act: تصرّف tSarraf / بيتصرّف byitSarraf")
        PSWord("theory — نظرية — naZariyye  (your \"nazareye\")")
        PSInfo("pl: نظريات naZariyyaat · in theory: **naZariyyan**")

        PSSectionHeader("Experience and Development")
        PSWord("experience — تجربة — tajrube  (your \"tajroube\")")
        PSInfo("also = an experiment / a try · pl: تجارب tajaarub (your \"tajaroub\" is the plural) · to try: جرّب jarrab / بجرّب bjarrib")
        PSWord("childhood — طفولة — Tufuule  (your \"tfoule\")")
        PSInfo("in my childhood: **bi-Tufuulti** · child: طفل Tifl (m) / طفلة Tifle (f)")
        PSWord("impact / effect / influence — تأثير — ta2thiir / ta2siir  (your \"taser / tather\")")
        PSInfo("both pronunciations are heard: **ta2thiir** (careful / formal) and **ta2siir** (th → s, everyday) · pl: تأثيرات ta2thiiraat")
        PSWord("to affect / to influence — أثّر على — aththar 3ala / 2assar 3ala")
        PSInfo("influenced / affected: متأثّر mit2aththir / **mit2assir** (m) · it affected me a lot: **aththar 3alayy ktiir**")
        PSWord("in a … way — بشكل — b-shakl  (your \"bshakel\")")
        PSInfo("shakl = shape, form · b-shakl + adjective makes an adverb: بشكل عادي b-shakl 3aadi = normally · بشكل كويّس b-shakl kwayyis = well · بشكل عام b-shakl 3aamm = in general")

        PSSectionHeader("Thinking")
        PSWord("thinking — تفكير — tafkiir  (the word on its own, with no his / her / my)")
        PSInfo("my thinking: تفكيري tafkiiri · your: تفكيرك tafkiirak (m) / **tafkiirik** (f) · his: تفكيره tafkiiro (your \"tafkerou\")")
        PSInfo("her: تفكيرها tafkiirha (Leb **tafkiira** — the h drops, your \"tafkera\") · our: تفكيرنا tafkiirna · their: تفكيرهم tafkiirhon")
        PSWord("to think — فكّر — fakkar / بفكّر — bfakkir (I think)")
        PSInfo("I'm thinking about you: **3am bfakkir fiik** · a thought / an idea: فكرة fikra (f) · pl: أفكار afkaar")

        PSSectionHeader("Useful Verbs")
        PSWord("to avoid — تجنّب — tjannab / byitjannab  (your \"etjanab\")")
        PSInfo("avoidance: تجنّب tajannub · he avoids people: **byitjannab en-naas**")
        PSWord("to accept — تقبّل — t2abbal / byit2abbal  (your \"et2abal\")")
        PSInfo("acceptance: تقبّل ta2abbul (same spelling as the verb) · to accept yourself: **tit2abbal 7aalak** · everyday \"to agree / accept\": رضي ridi / بيرضى byirDa")
        PSWord("to express — عبّر عن — 3abbar 3an / bi3abbir 3an  (your \"3aber\")")
        PSInfo("express your feelings: **3abbir 3an mashaa3rak** (to m) / **3abbri 3an mashaa3rik** (to f) · expression: تعبير ta3biir")
        PSWord("to change (something) — غيّر — ghayyar / bighayyir")
        PSInfo("to change (yourself, to become different): تغيّر tghayyar / بيتغيّر byitghayyar · change: تغيير taghyiir · he changed a lot: **tghayyar ktiir**")
        PSWord("to be able / can — قدر — 2idir / ba2dar (I can)  (Leb/Syr: be2dar / b2der)")
        PSInfo("your \"ana bo2dar\" is close to the northern (Lebanese / Syrian) form **be2dar / b2der**; Palestinian says **ana ba2dar** · I can't: **ma ba2darish** (Pal) / **ma be2der** (Leb) · Leb also: **fiyyi** (I can)")
        PSWord("to need — احتاج — i7taaj / byi7taaj")
        PSInfo("I need: **ba7taaj** (formal-ish) · everyday: **biddi** (I want / I need) or **ana b7aaje la-…**")

        PSSectionHeader("b7aaje — Noun or Verb?")
        PSWord("in need (of) — بحاجة — b7aaje  (b- = in + حاجة 7aaje = need)")
        PSInfo("7aaje is a NOUN (a need; also \"a thing\"). b7aaje is b- + the noun: \"I'm in need\". The VERB \"to need\" is **i7taaj** (above).")
        PSExample("ana b7aaje la-musaa3de — أنا بحاجة لمساعدة — I need help.  (lit. I'm in need of help)")
        PSExample("ma fi 7aaje — ما في حاجة — There's no need.")
        PSExample("ba7taaj musaa3de — بحتاج مساعدة — I need help.  (the verb)")

        PSSectionHeader("Sentences")
        PSExample("mbaari7 7asseit bil-ghaDab — مبارح حسّيت بالغضب — Yesterday I felt angry (lit. I felt the anger).  (Leb: mbaare7 7asset bil-ghaDab)")
        PSExample("mbaari7 kunt mi3aSSib — مبارح كنت معصّب — Yesterday I was angry. (m;  f: mi3aSSbe)  — the most everyday way")
        PSExample("mbaari7 7asseit 7aali ghaDbaan — مبارح حسّيت حالي غضبان — Yesterday I felt (myself) angry.")
        PSNote("Why bil-ghaDab and not el-ghaDab? The verb 7ass takes b- before the thing you feel: 7asseit bil-bard = I felt cold, 7asseit b-wuja3 = I felt pain. bil- = b- + el- (\"the\"), because anger here is a general noun. So bil-ghaDab is not \"angrily\" (Hebrew בכעס); it works like Hebrew חש ב-: חשתי בכאב = I felt pain. With an adjective, use 7aal- instead: 7asseit 7aali ghaDbaan / ta3baan.")
        PSExample("bruu7 3ala 3ilaaj nafsi marra bil-usbuu3 — بروح على علاج نفسي مرّة بالأسبوع — I go to therapy once a week.")
        PSExample("laazim t3abbir 3an mashaa3rak — لازم تعبّر عن مشاعرك — You need to express your feelings. (to m)")
        PSExample("3indo si2a bin-nafs ktiir — عنده ثقة بالنفس كتير — He has a lot of self-confidence.")
        PSExample("ma ba2dar aghayyir 3aadaati — ما بقدر أغيّر عاداتي — I can't change my habits.")
        PSExample("et-Tufuule bit2aththir 3ala esh-shakhSiyye — الطفولة بتأثّر على الشخصية — Childhood affects the personality.")
        PSExample("et-ta2ammul bisaa3id 3al-2ala2 — التأمّل بساعد عالقلق — Meditation helps with anxiety.")

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
private fun PSSectionHeader(text: String) {
    Spacer(modifier = Modifier.height(20.dp))
    Text(
        text = fixArabizi(text),
        style = MaterialTheme.typography.titleLarge,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.fillMaxWidth()
    )
    Spacer(modifier = Modifier.height(8.dp))
    HorizontalDivider()
    Spacer(modifier = Modifier.height(8.dp))
}

// English, Arabic and arabizi all bold.
@Composable
private fun PSWord(text: String) {
    Text(
        text = richText(boldEnglishHead(boldHeadwordLine(text))),
        style = MaterialTheme.typography.bodyMedium,
        modifier = Modifier.padding(top = 6.dp, bottom = 2.dp)
    )
}

@Composable
private fun PSInfo(text: String) {
    Text(
        text = richText(boldInfoLine("    $text")),
        style = MaterialTheme.typography.bodyMedium,
        modifier = Modifier.padding(vertical = 1.dp)
    )
}

@Composable
private fun PSExample(text: String) {
    Text(
        text = richText("    e.g. " + boldExampleLine(text)),
        style = MaterialTheme.typography.bodyMedium,
        fontStyle = FontStyle.Italic,
        modifier = Modifier.padding(vertical = 1.dp)
    )
}

@Composable
private fun PSSmall(text: String) {
    Text(
        text = fixArabizi("    $text"),
        style = MaterialTheme.typography.bodySmall,
        modifier = Modifier.padding(vertical = 2.dp)
    )
}

@Composable
private fun PSNote(text: String) {
    Spacer(modifier = Modifier.height(8.dp))
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer)
    ) {
        Text(
            text = fixArabizi(text),
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(12.dp)
        )
    }
    Spacer(modifier = Modifier.height(4.dp))
}
