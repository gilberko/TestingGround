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

// Simple Dictionary → Need, Must, Ask, Have… Word lines are bold in English, Arabic and arabizi.
@Composable
fun NeedMustAskHaveScreen() {
    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        NMNote("How to say have to, need, ask someone to do something, demand, be able to, can, have something, and forbidden / allowed. Palestinian first, Lebanese where it differs (your teacher says lezem, mesh, 3andi). Many of these words take a b-less verb after them, like Hebrew ש + future: laazim truu7 = חובה שתלך.")

        NMSectionHeader("1. Have To / Must")
        NMWord("must, have to — لازم — laazim  (Leb: lezem)")
        NMInfo("never changes; the verb after it has no b-: **laazim aruu7** = I have to go · **laazim truu7i** = you (f) have to go · **laazim yruu7u** = they have to go")
        NMExample("لازم أصحى بكّير بكرا — **laazim aS7a** bakkiir bukra — I have to wake up early tomorrow")
        NMExample("لازم تشوف هالفيلم — **laazim tshuuf** hal-film — You have to see this film")
        NMWord("forced, obliged — مجبور — majbuur  (f: majbuura · pl: majbuuriin)")
        NMInfo("a passive participle (\"forced\", from jabar = to force), so it agrees with the person; stronger than laazim, \"I have no choice\"")
        NMExample("مجبورة أشتغل اليوم — **majbuura ashtghil** el-yoom — I (f) have to work today (no choice)")
        NMExample("مش مجبور تجاوب — **mish majbuur** tjaawib — You don't have to answer")
        NMWord("necessary — ضروري — Daruuri  (f: Daruuriyye)")
        NMInfo("**mish Daruuri** = not necessary, never mind · **Daruuri ashuufak** = I need to see you (it's important)")
        NMExample("ضروري تحكي معه — **Daruuri** ti7ki ma3o — It's important that you talk to him")
        NMWord("no need — مش لازم — mish laazim  (Leb: mesh lezem)")
        NMWord("must not — لازم ما — laazim ma  (+ verb)")
        NMInfo("**mish laazim tiiji** = you don't have to come (לא חייב) · **laazim ma tiiji** = you must not come (חייב שלא)")
        NMWord("I should have — كان لازم — kaan laazim  (Leb: ken lezem)")
        NMExample("كان لازم أقلّك — **kaan laazim** a2ullak — I should have told you")

        NMSectionHeader("2. Need")
        NMWord("to need — احتاج — i7taaj / بحتاج — ba7taaj (I need)  (Leb: b7tej)")
        NMInfo("a real verb: **bti7taaj** (you m) · **bti7taaji** (you f) · **byi7taaj** (he) · **min7taaj** (we) · past **i7tajt** (I needed) · + noun or b-less verb")
        NMExample("بحتاج مساعدة — **ba7taaj** musaa3ade — I need help")
        NMExample("بتحتاجي إشي؟ — **bti7taaji** ishi? — Do you (f) need anything?")
        NMWord("in need of — محتاج — mi7taaj  (f: mi7taaje · pl: mi7taajiin)")
        NMInfo("the participle, a state right now: **ana mi7taaj noome** = I need a sleep · also = needy, poor")
        NMWord("needs (doing) — بدّه — biddo  (Leb: baddo)")
        NMInfo("bidd- (want) is also used for things that \"need\" something: **es-sayyaara bidha taSlii7** = the car needs fixing · **et-talafoon biddo shaHn** = the phone needs charging")
        NMExample("هالشغلة بدها وقت — hash-shaghle **bidha** wa2t — This thing needs time")
        NMWord("needed — لازم — laazim  (+ noun)")
        NMExample("شو لازم للطبخة؟ — shu **laazim** laT-Tabkha? — What's needed for the dish?")
        NMWord("a need — حاجة — 7aaje  (pl: 7aajaat)")
        NMInfo("**fi 7aaje?** = is there a need? · **ma fi 7aaje** = there's no need · same root as i7taaj")

        NMSectionHeader("3. Ask Someone To Do Something")
        NMWord("to ask (request) — طلب — Talab / بطلب — baTlub (I ask)")
        NMInfo("**Talab min** + person + (**inno**) + b-less verb, exactly like Hebrew ביקש ממנו שיבוא")
        NMExample("طلبت منه ييجي — **Talabt minno** yiiji — I asked him to come — ביקשתי ממנו שיבוא")
        NMExample("طلبت مني إنّي أستنّاها — **Talbat minni inni** astannaaha — She asked me to wait for her — היא ביקשה ממני שאחכה לה")
        NMExample("بدّي أطلب منك إشي — biddi **aTlub minnak** ishi — I want to ask you (for) something — אני רוצה לבקש ממך משהו")
        NMWord("to ask (a question) — سأل — sa2al / بسأل — bas2al (I ask)")
        NMInfo("**sa2al** = ask a question (שאל), **Talab** = ask for / request (ביקש). Same split as Hebrew: **sa2alto weino** = I asked him where he is · **Talabt minno maSaari** = I asked him for money")
        NMWord("please (could you…) — ممكن — mumkin  (+ b-less verb)")
        NMExample("ممكن تسكّر الباب؟ — **mumkin** tsakkir el-baab? — Could you close the door?")
        NMWord("to ask a favour — بدّي منك خدمة — biddi minnak khidme")
        NMInfo("lit. \"I want a service from you\" · **a3mel ma3ruuf** = please, do me a favour")

        NMSectionHeader("4. Demand / Insist")
        NMWord("to demand — طالب — Taalab / بطالب — baTaalib (I demand)")
        NMInfo("formal and strong (rights, salary, politics): **Taalab b-** + noun, or **Taalab inno** + verb")
        NMExample("العمّال عم بطالبوا بزيادة — el-3ummaal 3am **biTaalbu b**-ziyaade — The workers are demanding a raise")
        NMExample("طالبوا إنّه يستقيل — **Taalabu inno** yista2iil — They demanded that he resign")
        NMWord("to insist — أصرّ — aSarr / بصرّ — baSirr (I insist)")
        NMInfo("**aSarr 3ala** + noun / **inno** + verb: **aSarr 3ala** el-7a2 = he insisted on his right")
        NMExample("أصرّت إنّه يدفع — **aSarrat inno** yidfa3 — She insisted that he pay")
        NMWord("to order, tell (someone to) — قال لـ — 2aal la-  (2allo = he told him)")
        NMExample("قلّي أستنّى — **2alli** astanna — He told me to wait")

        NMSectionHeader("5. Be Able / Can")
        NMWord("can, be able — قدر — 2idir / بقدر — ba2dar (I can)")
        NMInfo("the regular verb, used everywhere: **bti2dar** (you m) · **ma ba2dar** = I can't · **ma 2dirt** = I couldn't")
        NMExample("بتقدر تساعدني؟ — **bti2dar** tsaa3idni? — Can you help me?")
        NMWord("can — فيني — fiini  (Leb/Syr; also fiyyi)")
        NMInfo("not a verb: fii + ending: **fiik** (you m) · **fiiki** (you f) · **fiiha** (she) · **fiina** (we) · **ma fiini** = I can't")
        NMExample("فيني إجي بكرا — **fiini** iiji bukra — I can come tomorrow")
        NMWord("able, capable — قادر — 2aadir  (f: 2aadre · pl: 2aadriin)")
        NMInfo("the participle: **mish 2aadir** = I'm not able (I can't, now) · **2aadir 3ala** = capable of")
        NMExample("مش قادرة أنام — **mish 2aadre** anaam — I (f) can't sleep")
        NMWord("possible, maybe — ممكن — mumkin")
        NMInfo("**mumkin?** = may I? · **mish mumkin!** = impossible! / no way!")
        NMWord("know how to — بعرف — ba3rif  (+ b-less verb)")
        NMInfo("skills, like Hebrew יודע לשחות: **ba3rif asba7** = I can (know how to) swim · **bti3rif tsuu2?** = can you drive?")
        NMNote("More on 2idir and fiini, with full tables: Learning → Verbs And Tenses → Special Verbs Worth Mentioning.")

        NMSectionHeader("6. To Have Something")
        NMWord("to have (own) — عندي — 3indi  (Leb: 3andi)")
        NMInfo("3ind + ending, like Hebrew יש לי: **3indak** (you m) · **3indik** (you f) · **3indo** (he) · **3inna** (we) · **ma 3indi** = I don't have · past **kaan 3indi**")
        NMExample("عندي سيارة — **3indi** sayyaara — I have a car")
        NMWord("to have (on me, with me) — معي — ma3i")
        NMInfo("for things you're carrying right now: **ma3ak maSaari?** = do you have money on you? (יש עליך כסף?) · **ma3i wa2t** = I have time")
        NMExample("ما معي مصاري هلّأ — **ma ma3i** maSaari halla2 — I don't have money on me now")
        NMWord("to belong to, have (a right / a debt) — إلي — ili")
        NMInfo("il- + ending: **hay ili** = this is mine · **ilak 3indi maSaari** = I owe you money (lit. you have money with me) · **ilo khaaS fii** = it has its own")
        NMWord("there is / there are — في — fii")
        NMInfo("**fii ma7aTTa hon?** = is there a station here? · **ma fii** = there isn't")
        NMNote("3indi = I own it · ma3i = I've got it on me now · ili = it's mine / I'm owed it. More in Learning → Verbs And Tenses → Exists, Have, Want.")

        NMSectionHeader("7. Forbidden / Not Allowed / Allowed")
        NMWord("forbidden, not allowed — ممنوع — mamnuu3  (f: mamnuu3a · pl: mamnuu3iin)")
        NMInfo("everyday word in Palestinian and Lebanese, and on every sign")
        NMSub("a) mamnuu3 + b-less verb: \"you're not allowed to…\"")
        NMInfo("mamnuu3 stays the same, only the verb changes (like laazim):")
        NMTable("ana — **mamnuu3 aakol** hon — I'm not allowed to eat here — אסור לי לאכול כאן (word for word: אסור שאוכל)")
        NMTable("inta — **mamnuu3 taakol** hon — אסור לך לאכול כאן (אסור שתאכל)")
        NMTable("inti — **mamnuu3 taakli** hon — אסור לך לאכול כאן (אסור שתאכלי)")
        NMTable("huwwe — **mamnuu3 yaakol** hon — אסור לו לאכול כאן (אסור שיאכל)")
        NMTable("hiyye — **mamnuu3 taakol** hon — אסור לה לאכול כאן (אסור שתאכל)")
        NMTable("i7na — **mamnuu3 naakol** hon — אסור לנו לאכול כאן (אסור שנאכל)")
        NMTable("intu — **mamnuu3 taaklu** hon — אסור לכם לאכול כאן (אסור שתאכלו)")
        NMTable("hinne — **mamnuu3 yaaklu** hon — אסור להם לאכול כאן (אסור שיאכלו)")
        NMSub("b) mamnuu3 + noun: signs and rules")
        NMInfo("mamnuu3 + the action noun (maSdar), and it stays **mamnuu3** even before a feminine noun:")
        NMExample("ممنوع الأكل هون — **mamnuu3 el-akl** hon — No eating here — אסור לאכול כאן / האכילה אסורה כאן")
        NMExample("ممنوع التدخين — **mamnuu3 et-tadkhiin** — No smoking — העישון אסור")
        NMExample("ممنوع السباحة — **mamnuu3 es-siba7a** — No swimming — אסור לשחות")
        NMExample("ممنوع الوقوف — **mamnuu3 el-wu2uuf** — No parking / no stopping — אסור לחנות")
        NMExample("ممنوع الدخول — **mamnuu3 ed-dukhuul** — No entry — הכניסה אסורה")
        NMSub("c) mamnuu3 about a person: \"banned\"")
        NMInfo("now it agrees like an adjective: **hiyye mamnuu3a min es-safar** = she's banned from travelling (מנועה מלצאת מהארץ) · **hinne mamnuu3iin min ed-dukhuul** = they're banned from entering")
        NMSub("Your Hebrew, checked")
        NMInfo("**mamnuu3 ekol / tekol hon** is correct (Arabic aakol / taakol). But **מניעה** means \"prevention\" (a noun), so \"מניעה שאוכל כאן\" isn't Hebrew. Say **אסור לי לאכול כאן**, or word for word **אסור שאוכל כאן**.")
        NMInfo("**mamnuu3 el-akl hon** is correct too. In Hebrew: **האכילה אסורה כאן** or simply **אסור לאכול כאן**. \"מנועה האכילה\" isn't natural Hebrew. **מנוע** fits only for a person who is barred: מנוע מלצאת מהארץ = mamnuu3 min es-safar.")
        NMSub("Grammar: these are passive participles")
        NMInfo("You're right: **mamnuu3** is a **passive participle** on the pattern مفعول **maf3uul**, from **منع mana3** (to prevent, forbid) = \"that which is prevented\". The same root as Hebrew **מנע**, and **mamnuu3** ≈ **מנוע**.")
        NMInfo("**masmuu7** (allowed) is built the same way from **سمح sama7** (to allow; the same verb as **law sama7t** = \"if you allow\" = please). It follows the regular maf3uul rule (سمح → مسموح), though our source only spelled out mamnuu3. Other words on the same pattern: **majbuur** (forced), **mafhuum** (understood), **maktuub** (written), **mashghuul** (busy, lit. \"occupied\").")
        NMInfo("Nice parallel: Hebrew uses passive forms too. **אסור** is the פָּעוּל form of אסר (\"bound\"), and **מותר** is the הֻפְעַל present of התיר (\"permitted\").")
        NMWord("allowed — مسموح — masmuu7")
        NMInfo("**masmuu7 + la- + person** = X is allowed, and masmuu7 itself doesn't change, like מותר לך / לה: **masmuu7lak** (you m) · **masmuu7lik** (you f) · **masmuu7lo** (he) · **masmuu7la** (she) · **masmuu7lna** (we)")
        NMExample("مسموحلك تصوّر هون؟ — **masmuu7lak** tSawwir hon? — Are you allowed to take photos here? — מותר לך לצלם כאן?")
        NMWord("not allowed — مش مسموح — mish masmuu7  (Leb: mesh masmuu7 / ma masmuu7)")
        NMExample("مش مسموح تفوت بدون تذكرة — **mish masmuu7** tfuut biduun tazkara — You're not allowed in without a ticket")
        NMWord("forbidden (religiously); what a shame — حرام — 7araam")
        NMInfo("religiously forbidden (like Hebrew אסור / טריפה), and also \"poor thing! / what a shame\": **7araam, ta3baan** = poor thing, he's tired · the opposite: **7alaal** = permitted (religiously), also \"well deserved\"")
        NMWord("it's not OK / it's not done — ما بيصير — ma biSiir  (Pal: ma biSiirsh)")
        NMExample("ما بيصير تحكي هيك — **ma biSiir** ti7ki heik — You can't talk like that (it's not OK)")
        NMNote("Sources: South Levantine ممنوع mamnuu3 / mamnuu3a = forbidden (kaikki / Wiktionary); mamnuu3 = the maf3uul passive participle, \"that which is prevented\" (sublearn, Form I passive participles); Lebanese \"Mamnou3\" (SKeyes series on censorship). See also Learning → Participles, and Special Verbs Worth Mentioning → Need and Must.")

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
private fun NMSectionHeader(text: String) {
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

@Composable
private fun NMSub(text: String) {
    Spacer(modifier = Modifier.height(10.dp))
    Text(
        text = fixArabizi(text),
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.primary,
        modifier = Modifier.fillMaxWidth()
    )
    Spacer(modifier = Modifier.height(4.dp))
}

// English, Arabic and arabizi all bold.
@Composable
private fun NMWord(text: String) {
    Text(
        text = richText(boldEnglishHead(boldHeadwordLine(text))),
        style = MaterialTheme.typography.bodyMedium,
        modifier = Modifier.padding(top = 6.dp, bottom = 2.dp)
    )
}

@Composable
private fun NMInfo(text: String) {
    Text(
        text = richText(boldInfoLine("    $text")),
        style = MaterialTheme.typography.bodyMedium,
        modifier = Modifier.padding(vertical = 1.dp)
    )
}

@Composable
private fun NMTable(text: String) {
    Text(
        text = richText("    $text"),
        style = MaterialTheme.typography.bodyMedium,
        modifier = Modifier.padding(vertical = 1.dp)
    )
}

@Composable
private fun NMExample(text: String) {
    Text(
        text = richText("    e.g. " + boldExampleLine(text)),
        style = MaterialTheme.typography.bodyMedium,
        fontStyle = FontStyle.Italic,
        modifier = Modifier.padding(vertical = 1.dp)
    )
}

@Composable
private fun NMNote(text: String) {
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
