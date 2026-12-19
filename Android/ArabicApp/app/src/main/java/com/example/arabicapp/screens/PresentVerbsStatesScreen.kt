package com.example.arabicapp.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

// Learning → Verbs And Tenses → Present Tense Verbs and States.
// The b- present verb vs the active participle (3aarif, mitzakkir, 3aayish…).
// Markup: **x** = bold (see RichText.kt). Palestinian first, Lebanese second.

@Composable
fun PresentVerbsStatesScreen() {
    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        PVSBody("You read correctly: for some verbs Arabic has **two** ways to say the present. The b- verb (**ba3rif**, I know) and the **active participle** (**ana 3aarif**, I know). Both are correct, but they don't mean exactly the same thing. This screen explains the difference, how to build each one, and checks your examples.")

        // ───────────── THE IDEA ─────────────
        PVSSection("1. The Idea — Habit vs State")
        PVSBody("**The b- present** (ba3rif, batzakkar, bashtghil) = a habit, a general fact or something you do repeatedly: \"I work (every day)\", \"I know (in general)\".")
        PVSBody("**The active participle** (3aarif, mitzakkir, raayi7) = a **state** you're in right now, a position (sitting, standing), movement in progress (going, coming), or a **result** (\"I've eaten\" → I'm full). It's like an adjective: \"I am knowing / I am remembering / I am going\".")
        PVSSub("Compared to Hebrew")
        PVSBody("Hebrew has no choice here: its present tense **is** a participle (בינוני). That's why אני יודע / יודעת changes for gender like an adjective. So Hebrew אני יודע covers both Arabic **ba3rif** and **ana 3aarif**. Arabic keeps the two apart.")
        PVSSub("Compared to English")
        PVSBody("English has a similar split: \"I work\" (habit) vs \"I'm working\" (now). But English can't say \"I'm knowing\" or \"I'm remembering\", while Arabic participles do exactly that: **ana 3aarif** = I know (right now, I'm aware), **ana mitzakkir** = I remember (it's in my head now).")
        PVSNote("Rule of thumb: verbs of knowing, perceiving, position and motion like the participle (3aarif, faahim, shaayif, saami3, 2aa3id, naayim, raayi7, jaay). Verbs of doing (work, eat, write, study) use the b- present, plus 3am for \"right now\".")

        // ───────────── BUILD THE PRESENT ─────────────
        PVSSection("2. How To Build the Present (b- verb)")
        PVSBody("Take the verb's stem and add a **person prefix** (and for some persons an ending), then put **b-** in front. Without the b- you get the form used after biddi, ra7 and laazim.")
        PVSTable("ana — **ba**-3rif (Leb **ba**-3ref / bi3ref) — prefix a- → ba-")
        PVSTable("inta — **bti**-3rif — t-")
        PVSTable("inti — **bti**-3rf**i** — t- … -i")
        PVSTable("huwwe — **byi**-3rif — y-")
        PVSTable("hiyye — **bti**-3rif — t-")
        PVSTable("i7na — **mni**-3rif (also **bni**3rif) — n- (b + n → mn)")
        PVSTable("intu — **bti**-3rf**u** (Leb -o) — t- … -u")
        PVSTable("hinne — **byi**-3rf**u** (Leb -o) — y- … -u")
        PVSBody("It changes for **person**, but \"I\" is the same for a man and a woman: **ana ba3rif** = אני יודע and אני יודעת.")

        // ───────────── BUILD THE PARTICIPLE ─────────────
        PVSSection("3. How To Build the Active Participle")
        PVSSub("Simple verbs (Form I): the pattern فاعل CaaCiC")
        PVSBody("Put the three root letters into **C-aa-C-i-C**: 3-r-f → **3aarif**, f-h-m → **faahim**, s-k-n → **saakin**, 3-y-sh → **3aayish**. Feminine adds **-e / -a** (the i drops): **3aarfe**. Plural adds **-iin**: **3aarfiin**.")
        PVSSub("Longer verbs (Forms II–X): m- + the present stem")
        PVSBody("Take the present stem and put **m-** (mi-/mu-) in front, with an i in the last syllable: (byi)tzakkar → **mitzakkir**, (bi)saafir → **msaafir**, (bi)7aafiz → **m7aafiz**, (byi)shtghil → **mishtghil**. Feminine and plural as above: **mitzakkra**, **mitzakkriin**. The same m- that Hebrew uses in מְלַמֵּד, מִתְלַבֵּשׁ.")
        PVSSub("Only three forms")
        PVSBody("The participle does **not** change for person, only for gender and number: **m / f / pl**. So **ana 3aarif**, **inta 3aarif**, **huwwe 3aarif** all use the same word, and the pronoun tells you who. Hebrew has four (יודע / יודעת / יודעים / יודעות). Spoken Arabic usually uses one plural for men and women (**3aarfiin**).")

        // ───────────── TABLES ─────────────
        PVSSection("4. Side by Side — All Persons")
        PVSBody("Each line: pronoun — **b- verb** · **participle** — Hebrew.")

        PVSSub("To know — عرف 3irif")
        PVSTable("ana — **ba3rif** (Leb ba3ref) · **3aarif / 3aarfe** (m/f) — אני יודע / יודעת")
        PVSTable("inta — **bti3rif** · **3aarif** — אתה יודע")
        PVSTable("inti — **bti3rfi** · **3aarfe** — את יודעת")
        PVSTable("huwwe — **byi3rif** · **3aarif** — הוא יודע")
        PVSTable("hiyye — **bti3rif** · **3aarfe** — היא יודעת")
        PVSTable("i7na — **mni3rif** · **3aarfiin** — אנחנו יודעים")
        PVSTable("intu — **bti3rfu** · **3aarfiin** — אתם יודעים")
        PVSTable("hinne — **byi3rfu** · **3aarfiin** — הם יודעים")
        PVSExample("**ana 3aarif** weino — I know where he is (right now, I'm aware)")
        PVSExample("**ba3rif** as2ud — I know how to drive (an ability, a general fact)")
        PVSExample("**inti 3aarfe** shu Saar? — Do you (f) know what happened?")
        PVSExample("**byi3rif** kull en-naas bil-7ayy — He knows everyone in the neighbourhood")

        PVSSub("To live — عاش 3aash, and ساكن saakin")
        PVSTable("ana — **ba3iish** · **3aayish / 3aayshe** — אני חי / חיה")
        PVSTable("inta — **bit3iish** · **3aayish** — אתה חי")
        PVSTable("inti — **bit3iishi** · **3aayshe** — את חיה")
        PVSTable("huwwe — **bi3iish** · **3aayish** — הוא חי")
        PVSTable("hiyye — **bit3iish** · **3aayshe** — היא חיה")
        PVSTable("i7na — **mn3iish** · **3aayshiin** — אנחנו חיים")
        PVSTable("intu — **bit3iishu** · **3aayshiin** — אתם חיים")
        PVSTable("hinne — **bi3iishu** · **3aayshiin** — הם חיים")
        PVSExample("**ana 3aayish** bil-Quds halla2 — I'm living in Jerusalem now")
        PVSExample("el-falasTiiniyye **bi3iishu** bi-kull el-3aalam — Palestinians live all over the world (a general fact)")
        PVSExample("jaddi lissa **3aayish** — My grandfather is still alive")
        PVSBody("For \"I live (reside) in…\" the most common word is the participle **saakin / saakne / saakniin** (from sakan, to reside): **ana saakne b-7eifa** = I (f) live in Haifa. That's the one you heard in the First Date dialogue.")

        PVSSub("To remember — تذكّر tzakkar")
        PVSTable("ana — **batzakkar** (Leb bitzakkar) · **mitzakkir / mitzakkra** — אני זוכר / זוכרת")
        PVSTable("inta — **btitzakkar** · **mitzakkir** — אתה זוכר")
        PVSTable("inti — **btitzakkari** · **mitzakkra** — את זוכרת")
        PVSTable("huwwe — **byitzakkar** · **mitzakkir** — הוא זוכר")
        PVSTable("hiyye — **btitzakkar** · **mitzakkra** — היא זוכרת")
        PVSTable("i7na — **mnitzakkar** · **mitzakkriin** — אנחנו זוכרים")
        PVSTable("intu — **btitzakkaru** · **mitzakkriin** — אתם זוכרים")
        PVSTable("hinne — **byitzakkaru** · **mitzakkriin** — הם זוכרים")
        PVSExample("**inta mitzakkir** ismha? — Do you remember her name? (now)")
        PVSExample("**daayman batzakkar** 3iid milaado — I always remember his birthday (a habit)")
        PVSExample("**mish mitzakkra** (Leb **mesh mitzakkra**) — I (f) don't remember")

        PVSSub("To work — اشتغل ishtaghal (the verb, not the participle)")
        PVSTable("ana — **bashtghil** (Leb bishtighil) — אני עובד / עובדת")
        PVSTable("inta — **btishtghil** — אתה עובד")
        PVSTable("inti — **btishtghli** — את עובדת")
        PVSTable("huwwe — **byishtghil** — הוא עובד")
        PVSTable("hiyye — **btishtghil** — היא עובדת")
        PVSTable("i7na — **mnishtghil** — אנחנו עובדים")
        PVSTable("intu — **btishtghlu** — אתם עובדים")
        PVSTable("hinne — **byishtghlu** — הם עובדים")
        PVSBody("Here Arabic does **not** use a participle for \"I'm working\". Habit or job = **bashtghil**; right now = **3am bashtghil**. (**shaghghaal** = working, functioning, mostly about machines: el-mukayyif mish shaghghaal = the AC isn't working.)")
        PVSExample("**bashtghil** b-sharike kbiire — I work at a big company")
        PVSExample("**3am bashtghil**, b7aakiik ba3dein — I'm working, I'll talk to you later")

        PVSSub("To keep / look after — حافظ على 7aafaz 3ala")
        PVSTable("ana — **ba7aafiz 3ala Sa77ti** — אני שומר / שומרת על הבריאות")
        PVSTable("inta — **bit7aafiz 3ala Sa77tak** — אתה שומר על הבריאות")
        PVSTable("inti — **bit7aafzi 3ala Sa77tik** — את שומרת על הבריאות")
        PVSTable("huwwe — **bi7aafiz 3ala Sa77to** — הוא שומר על הבריאות")
        PVSTable("hiyye — **bit7aafiz 3ala Sa77ta** — היא שומרת על הבריאות")
        PVSTable("i7na — **mn7aafiz 3ala Sa77itna** — אנחנו שומרים על הבריאות")
        PVSTable("intu — **bit7aafzu 3ala Sa77itkum** — אתם שומרים על הבריאות")
        PVSTable("hinne — **bi7aafzu 3ala Sa77ithum** — הם שומרים על הבריאות")
        PVSBody("Looking after your health is a habit, so the **b- verb** is the natural choice. Note: Arabic says \"**my** health\" (Sa77ti), not \"the health\". The participle **m7aafiz / m7aafza** exists (huwwe m7aafiz 3ala 7aalo = he keeps himself in shape), but it describes the person more than the habit, and as a noun **m7aafiz** also means \"governor\". Use it carefully.")

        // ───────────── YOUR EXAMPLES ─────────────
        PVSSection("5. Your Examples — Checked")
        PVSExample("**אני יודע** — correct. **ana 3aarif / 3aarfe** (state, very common) or **ba3rif** (general, and \"know how to\").")
        PVSExample("**אני חי** — correct. **ana 3aayish / 3aayshe** (alive / living somewhere now) or **ba3iish** (general fact). For your address, **saakin / saakne**.")
        PVSExample("**אני עובד** — this one doesn't work as a participle. Use the verb: **bashtghil**, and **3am bashtghil** for right now.")
        PVSExample("**אני זוכר** — correct. **ana mitzakkir / mitzakkra** (now) or **batzakkar** (Leb **bitzakkar**). Both are very common.")
        PVSExample("**אני שומר על הבריאות** — mostly the verb: **ba7aafiz 3ala Sa77ti**. The participle m7aafiz is possible but less natural here (less certain).")
        PVSNote("Sources: Levantine grammars describe the participle as the form for a current state with verbs of knowing and perceiving, and for motion in progress, with the b- form for habits and emphasis. The individual forms above are standard Levantine. Where a source didn't confirm the exact usage, it's marked \"less certain\".")

        // ───────────── MORE PAIRS ─────────────
        PVSSection("6. More Pairs — Participle vs Verb")
        PVSBody("Each pair: **participle** (state / now) vs **b- verb** (habit / general).")
        PVSExample("**faahim / faahme** — I get it (now) · **bafham** — I understand (in general): ana **mish faahim** shu bt2uul = I don't get what you're saying · **bafham** 3arabi = I understand Arabic")
        PVSExample("**shaayif / shaayfe** — I see (now) · **bashuuf** — I see (regularly): **shaayif** el-baaS? = do you see the bus? · **bashuufo** kull yoom = I see him every day")
        PVSExample("**saami3 / saam3a** — I hear (now) · **basma3** — I listen (habit): **saami3** hal-Soot? = do you hear that noise? · **basma3** Feiruuz eS-Sub7 = I listen to Fairuz in the morning")
        PVSExample("**raayi7 / raay7a** — I'm going (on my way) · **baruu7** — I go (regularly): **ana raayi7** 3al-beit = I'm going home · **baruu7** 3al-jaam3a kull yoom = I go to university every day")
        PVSExample("**jaay / jaaye** — I'm coming · **baaji** — I come: **jaay**, stanna! = I'm coming, wait! · **baaji** hon kull jum3a = I come here every Friday")
        PVSExample("**naayim / naayme** — asleep · **banaam** — I sleep: el-walad **naayim** = the boy is asleep · **banaam** bakkiir = I go to bed early")
        PVSExample("**2aa3id / 2aa3de** — sitting · **bu23od** — I sit (down): **2aa3de** bil-2ahwe = she's sitting in the café · **bu23od** hon daayman = I always sit here")
        PVSExample("**laabis / laabse** — wearing · **balbas** — I wear (habit): **laabse** fusTaan a7mar = she's wearing a red dress · **balbas** jiinz bish-shughl = I wear jeans at work")
        PVSExample("**7aabib / 7aabbe** — feel like (now) · **b7ibb** — I like / love: **7aabib** timshi? = do you feel like walking? · **b7ibb** el-mashi = I love walking")
        PVSExample("**maakil / maakle** — I've eaten (I'm full) · **baakol** — I eat: la, shukran, **ana maakil** = no thanks, I've eaten · **baakol** fawaakih kull yoom = I eat fruit every day")
        PVSNote("The \"result\" participle (maakil, shaarib, Saayif) = English \"have done\": **ana maakhid** el-mafaatii7 = I've got (taken) the keys. More in Learning → Participles.")

        // ───────────── NEGATION ─────────────
        PVSSection("7. Negation")
        PVSBody("The two forms are negated differently, like a verb vs an adjective:")
        PVSTable("participle → **mish** (Leb **mesh**): **mish 3aarif** = I don't know · **mish mitzakkra** = I (f) don't remember")
        PVSTable("b- verb → **ma** (Pal also **ma …-sh**): **ma ba3rif** / **ma ba3rifsh** = I don't know · **ma batzakkar** = I don't remember")
        PVSBody("**ma ba3rif** and **mish 3aarif** are both everyday ways to say \"I don't know\". Lebanese speakers, like your teacher, say **ma ba3ref** and **mesh 3aarif**.")

        // ───────────── EXAMPLES ─────────────
        PVSSection("8. Lots of Examples")
        PVSExample("انا عارف شو بدّك — **ana 3aarif** shu biddak — I know what you want — אני יודע מה אתה רוצה")
        PVSExample("بعرف احكي عربي شوي — **ba3rif** a7ki 3arabi shwayy — I can speak a little Arabic — אני יודע לדבר קצת ערבית")
        PVSExample("هي عارفة الطريق — hiyye **3aarfe** eT-Tarii2 — She knows the way — היא יודעת את הדרך")
        PVSExample("مين بيعرف؟ — miin **byi3rif**? — Who knows? — מי יודע?")
        PVSExample("انتو عارفين وين المطعم؟ — intu **3aarfiin** wein el-maT3am? — Do you (pl) know where the restaurant is? — אתם יודעים איפה המסעדה?")
        PVSExample("انا ساكن بتل أبيب — ana **saakin** b-tal abiib — I live in Tel Aviv — אני גר בתל אביב")
        PVSExample("كيف عايش؟ — kiif **3aayish**? — How are you getting on? (lit. how are you living?) — איך אתה חי?")
        PVSExample("بنعيش مرّة وحدة — **mn3iish** marra wa7de — We only live once — חיים רק פעם אחת")
        PVSExample("انتِ متذكّرة اسمي؟ — inti **mitzakkra** ismi? — Do you (f) remember my name? — את זוכרת את השם שלי?")
        PVSExample("ما بتذكّر وين حطّيت المفاتيح — **ma batzakkar** wein 7aTTeit el-mafaatii7 — I don't remember where I put the keys — אני לא זוכר איפה שמתי את המפתחות")
        PVSExample("هم متذكّرين كل إشي — hinne **mitzakkriin** kull ishi — They remember everything — הם זוכרים הכל")
        PVSExample("بشتغل من تسعة لخمسة — **bashtghil** min tis3a la-khamse — I work from nine to five — אני עובד מתשע עד חמש")
        PVSExample("هي عم بتشتغل هلّأ — hiyye **3am btishtghil** halla2 — She's working right now — היא עובדת עכשיו")
        PVSExample("بحافظ على صحّتي — **ba7aafiz 3ala Sa77ti** — I look after my health — אני שומר על הבריאות")
        PVSExample("انا رايح عالسوق، بدّك شي؟ — ana **raayi7** 3as-suu2, biddak shi? — I'm going to the market, do you want anything? — אני הולך לשוק, אתה צריך משהו?")
        PVSExample("كل يوم بروح عالسوق — kull yoom **baruu7** 3as-suu2 — Every day I go to the market — כל יום אני הולך לשוק")
        PVSExample("مش فاهمة — **mish faahme** — I (f) don't understand — אני לא מבינה")
        PVSExample("بفهم بس ما بحكي — **bafham** bass **ma ba7ki** — I understand but I don't speak — אני מבין אבל לא מדבר")
        PVSExample("شايف هداك البيت؟ — **shaayif** hadaak el-beit? — Do you see that house? — אתה רואה את הבית ההוא?")
        PVSExample("الولاد نايمين — el-wlaad **naaymiin** — The kids are asleep — הילדים ישנים")
        PVSExample("ابوي قاعد بالبيت — abuuy **2aa3id** bil-beit — My father is (sitting) at home — אבא שלי יושב בבית")
        PVSExample("لا شكراً، انا ماكلة — la shukran, ana **maakle** — No thanks, I've (f) eaten — לא תודה, כבר אכלתי")

        PVSNote("Related: Learning → Participles (active and passive participles in detail), Present Tense (the b- present), Continuous (3am).")

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
private fun PVSSection(text: String) {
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
private fun PVSSub(text: String) {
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

@Composable
private fun PVSBody(text: String) {
    Text(
        text = richText(text),
        style = MaterialTheme.typography.bodyMedium,
        modifier = Modifier.padding(vertical = 2.dp)
    )
}

@Composable
private fun PVSTable(text: String) {
    Text(
        text = richText("  $text"),
        style = MaterialTheme.typography.bodyMedium,
        modifier = Modifier.padding(vertical = 1.dp)
    )
}

@Composable
private fun PVSExample(text: String) {
    Text(
        text = richText("• $text"),
        style = MaterialTheme.typography.bodyMedium,
        modifier = Modifier.padding(start = 8.dp, top = 2.dp, bottom = 2.dp)
    )
}

@Composable
private fun PVSNote(text: String) {
    Text(
        text = richText(text),
        style = MaterialTheme.typography.bodySmall,
        fontStyle = FontStyle.Italic,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier.padding(vertical = 3.dp)
    )
}
