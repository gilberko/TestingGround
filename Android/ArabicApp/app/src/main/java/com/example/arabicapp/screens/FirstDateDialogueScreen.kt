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

private data class FirstDateDLine(val speaker: String, val ar: String, val translit: String, val en: String)

private val firstDateDialogue = listOf(
    FirstDateDLine("K", "مرحبا! إنتِ جيل؟", "Mar7aba! Inti Jill?", "Hi! Are you Jill?"),
    FirstDateDLine("J", "أيوا، أنا جيل. وإنتَ كيفن؟ ميريام حكتلي عنّك كتير.", "Aywa, ana Jill. W inta Kevin? Miriam 7akatli 3annak ktiir.", "Yes, I'm Jill. And you're Kevin? Miriam told me a lot about you."),
    FirstDateDLine("K", "والله؟ وحكتلي عنّك كمان — بس أشيا حلوة!", "Walla? W 7akatli 3annik kamaan — bass ashya 7ilwe!", "Really? She told me about you too — only nice things!"),
    FirstDateDLine("J", "هههه، منيح. كيفك؟", "Hahaha, mnii7. Kiifak?", "Haha, good. How are you?"),
    FirstDateDLine("K", "منيح، الحمدلله. وإنتِ كيفك؟", "Mnii7, el-7amdilla. W inti kiifik?", "Good, thank God. And how are you?"),
    FirstDateDLine("J", "تمام، بس شوي متوترة. أول مرة بطلع مع حدا ما بعرفه.", "Tamaam, bass shwayy mitwattra. Awwal marra baTla3 ma3 7ada ma ba3rfo.", "Fine, just a bit nervous. It's the first time I'm going out with someone I don't know."),
    FirstDateDLine("K", "وأنا كمان! يلا نقعد.", "W ana kamaan! Yalla ni23od.", "Me too! Come on, let's sit down."),
    FirstDateDLine("J", "قدّيش عمرك يا كيفن؟", "2addeish 3umrak ya Kevin?", "How old are you, Kevin?"),
    FirstDateDLine("K", "عمري تنين وتلاتين سنة. وإنتِ؟", "3umri tneen w talaatiin sane. W inti?", "I'm thirty-two. And you?"),
    FirstDateDLine("J", "أنا عمري تسعة وعشرين.", "Ana 3umri tis3a w 3ishriin.", "I'm twenty-nine."),
    FirstDateDLine("K", "ومن وين إنتِ؟", "W min wein inti?", "And where are you from?"),
    FirstDateDLine("J", "أنا من حيفا، بس هلّق ساكنة بالقدس. وإنتَ؟", "Ana min 7eifa, bass halla2 saakne bil-Quds. W inta?", "I'm from Haifa, but now I live in Jerusalem. And you?"),
    FirstDateDLine("K", "أنا من لندن أصلاً، بس صرلي خمس سنين هون.", "Ana min London asLan, bass Sarli khams sniin hoon.", "I'm originally from London, but I've been here for five years."),
    FirstDateDLine("J", "وشو بتشتغل؟", "W shu btishtghil?", "And what do you do for work?"),
    FirstDateDLine("K", "أنا مهندس برمجة بشركة هاي-تك. وإنتِ شو بتشتغلي؟", "Ana muhandis barmaje b-sharkit hai-tek. W inti shu btishtghli?", "I'm a software engineer at a high-tech company. And what do you do?"),
    FirstDateDLine("J", "أنا ممرّضة بمستشفى.", "Ana mumarriDa b-mustashfa.", "I'm a nurse at a hospital."),
    FirstDateDLine("K", "واو، شغل صعب! وشو بتحبّي تعملي بوقت الفراغ؟", "Waw, shughl Sa3b! W shu bt7ibbi ti3mali b-wa2t el-faraagh?", "Wow, a hard job! And what do you like to do in your free time?"),
    FirstDateDLine("J", "بحبّ أركض وأقرا كتب، وبحبّ أطبخ كمان. وإنتَ؟ شو هواياتك؟", "B7ibb arkoD w a2ra kutub, w b7ibb aTbukh kamaan. W inta? Shu hiwaayaatak?", "I like running and reading books, and I also like cooking. And you? What are your hobbies?"),
    FirstDateDLine("K", "بلعب فوتبول كل سبت، وبحبّ أصوّر.", "Bal3ab futbool kull sabt, w b7ibb aSawwir.", "I play football every Saturday, and I like taking photos."),
    FirstDateDLine("J", "شو نوع الموسيقى اللي بتحبّها؟", "Shu noo3 el-musii2a elli bt7ibbha?", "What kind of music do you like?"),
    FirstDateDLine("K", "بحبّ الروك والجاز، والصبح بسمع فيروز. وإنتِ؟", "B7ibb er-rok wil-jaaz, w eS-Sub7 basma3 Feiruuz. W inti?", "I like rock and jazz, and in the morning I listen to Fairuz. And you?"),
    FirstDateDLine("J", "أنا بحبّ البوب، وكمان الموسيقى العربية القديمة — أم كلثوم مثلاً.", "Ana b7ibb el-pop, w kamaan el-musii2a el-3arabiyye el-2adiime — Umm Kulthuum masalan.", "I like pop, and also old Arabic music — Umm Kulthum, for example."),
    FirstDateDLine("K", "وشو نوع الأكل اللي بتحبّيه؟", "W shu noo3 el-akl elli bt7ibbii?", "And what kind of food do you like?"),
    FirstDateDLine("J", "بموت عالأكل الإيطالي! بس كمان بحبّ الحمّص والفلافل. وإنتَ؟", "Bmuut 3al-akl el-iTaali! Bass kamaan b7ibb el-7ummuS wil-falaafel. W inta?", "I'm crazy about Italian food! But I also love hummus and falafel. And you?"),
    FirstDateDLine("K", "أنا بحبّ الأكل الهندي — كل ما كان حار أكتر، أحسن!", "Ana b7ibb el-akl el-hindi — kull ma kaan 7aarr aktar, a7san!", "I love Indian food — the spicier, the better!"),
    FirstDateDLine("J", "لا، أنا ما بحبّ الأكل الحار أبداً.", "La2, ana ma b7ibb el-akl el-7aarr abadan.", "No, I don't like spicy food at all."),
    FirstDateDLine("K", "طيّب، المرّة الجاي منروح على مطعم إيطالي؟", "Tayyib, el-marra ej-jaaye mnruu7 3ala maT3am iTaali?", "OK, next time shall we go to an Italian restaurant?"),
    FirstDateDLine("J", "أكيد! لازم نشكر ميريام.", "Akiid! Laazim nushkur Miriam.", "Definitely! We have to thank Miriam.")
)

private val firstDateNotes = listOf(
    "Miriam set the date up: in Arabic you'd say ميريام رتّبتلنا الموعد — Miriam rattabatilna el-maw3ad — Miriam arranged the date for us.",
    "Kevin says -ak forms (kiifak, 3umrak, hiwaayaatak = to a man); Kevin says -ik / -i forms to Jill (kiifik, 3annik, btishtghli, bt7ibbi = to a woman).",
    "3umri … sane — lit. 'my age is … years'. The question is 2addeish 3umrak (m) / 3umrik (f).",
    "Sarli khams sniin hoon — 'I've been here five years' (Sar-li = it has become to me; see Questions → Since When).",
    "shu noo3 … elli bt7ibbo/bt7ibbha — 'what kind of … do you like' (noo3 = kind / type). bt7ibbii = bt7ibbi + -o (it, m): what you (f) like.",
    "bmuut 3ala … — lit. 'I die for …' = I'm crazy about / I love.",
    "kull ma … aktar, a7san — 'the more …, the better' (see Comparisons).",
    "mnruu7 — 'we go / shall we go' (Pal/Leb mn- for b- + n-; also bnruu7)."
)

@Composable
private fun FirstDateSection(title: String) {
    Spacer(modifier = Modifier.height(16.dp))
    Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
    Spacer(modifier = Modifier.height(4.dp))
    HorizontalDivider()
    Spacer(modifier = Modifier.height(8.dp))
}

@Composable
private fun FirstDateCard(line: FirstDateDLine, showArabic: Boolean) {
    val (containerColor, contentColor) = dialogueSpeakerColors(if (line.speaker == "K") 0 else 1)
    val labelColor = contentColor
    val speakerLabel = if (line.speaker == "K") "Kevin" else "Jill"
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
fun FirstDateDialogueScreen() {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp)
    ) {
        item {
            Text(
                text = "A blind date: Kevin and Jill have never met. Their friend Miriam set them up, and they meet at a café.",
                style = MaterialTheme.typography.bodyMedium,
                fontStyle = FontStyle.Italic
            )
        }
        item { FirstDateSection("Arabic & Pronunciation") }
        items(firstDateDialogue) { line ->
            FirstDateCard(line = line, showArabic = true)
            Spacer(modifier = Modifier.height(6.dp))
        }
        item { FirstDateSection("English Translation") }
        items(firstDateDialogue) { line ->
            FirstDateCard(line = line, showArabic = false)
            Spacer(modifier = Modifier.height(6.dp))
        }
        item { FirstDateSection("Notes") }
        items(firstDateNotes) { note ->
            Text(
                text = fixArabizi("• $note"),
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(vertical = 3.dp)
            )
        }
        dialogueWordsSection(firstDateWords)
        item { Spacer(modifier = Modifier.height(16.dp)) }
    }
}

private val firstDateWords = listOf(
    dNoun("مرّة", "marra", "time (one time)", "f", "مرّتين marrtein (= twice)", "مرّات marraat"),
    dNoun("عمر", "3umr", "age (also: life)", "m", null, "أعمار a3maar", "3umri = my age; 2addeish 3umrak? = how old are you?"),
    dNoun("سنة", "sane", "year", "f", "سنتين sintein", "سنين sniin", "after 3–10: sniin (khams sniin); after 11+: sane (tneen w talaatiin sane)"),
    dNoun("شغل", "shughl", "work, job", "m", null, "أشغال ashghaal", "usually uncountable"),
    dNoun("مهندس", "muhandis", "engineer", "m", "مهندسين muhandsein", "مهندسين muhandsiin", "woman: **مهندسة muhandse** (f) · pl **مهندسات muhandsaat**"),
    dNoun("شركة", "sharike", "company", "f", "شركتين shariktein", "شركات sharikaat"),
    dNoun("ممرّضة", "mumarriDa", "nurse (woman)", "f", "ممرّضتين mumarriDtein", "ممرّضات mumarriDaat", "man: **ممرّض mumarriD** (m) · pl **ممرّضين mumarriDiin**"),
    dNoun("مستشفى", "mustashfa", "hospital", "m", "مستشفيين mustashfayein", "مستشفيات mustashfayaat"),
    dNoun("وقت", "wa2t", "time", "m", "وقتين wa2tein", "أوقات aw2aat", "wa2t el-faraagh = free time"),
    dNoun("كتاب", "ktaab", "book", "m", "كتابين ktaabein", "كتب kutub"),
    dNoun("هواية", "hiwaaye", "hobby", "f", "هوايتين hiwaaytein", "هوايات hiwaayaat"),
    dNoun("نوع", "noo3", "kind, type", "m", "نوعين noo3ein", "أنواع anwaa3"),
    dNoun("موسيقى", "musii2a", "music", "f", null, null, "uncountable"),
    dNoun("أكل", "akl", "food", "m", null, null, "uncountable"),
    dNoun("مطعم", "maT3am", "restaurant", "m", "مطعمين maT3amein", "مطاعم maTaa3im"),
    dVerb("حكى", "7aka", "بيحكي bi7ki", "to tell, to speak", "7akatli = she told me"),
    dVerb("طلع", "Tili3", "بيطلع byiTla3", "to go out; Tili3 ma3 = to go out with"),
    dVerb("قعد", "2a3ad", "بيقعد bi23od", "to sit"),
    dVerb("سكن", "sikin", "بيسكن byiskun", "to live (reside)", "saakne = living (f), saaken = living (m)"),
    dVerb("اشتغل", "ishtaghal", "بيشتغل byishtghil", "to work"),
    dVerb("حبّ", "7abb", "بيحبّ bi7ibb", "to love, to like"),
    dVerb("عمل", "3imil", "بيعمل bi3mal", "to do, to make"),
    dVerb("ركض", "rakaD", "بيركض byurkoD", "to run"),
    dVerb("قرا", "2ara", "بيقرا bi2ra", "to read"),
    dVerb("طبخ", "Tabakh", "بيطبخ byuTbukh", "to cook"),
    dVerb("لعب", "li3ib", "بيلعب byil3ab", "to play"),
    dVerb("صوّر", "Sawwar", "بيصوّر biSawwir", "to take photos"),
    dVerb("سمع", "simi3", "بيسمع byisma3", "to hear, to listen to"),
    dVerb("مات", "maat", "بيموت bimuut", "to die", "bmuut 3ala … = I'm crazy about …"),
    dVerb("شكر", "shakar", "بيشكر byushkur", "to thank"),
    dAdj("متوتّر", "mitwattir", "متوتّرة mitwattra", "nervous, tense"),
    dAdj("صعب", "Sa3b", "صعبة Sa3be", "hard, difficult"),
    dAdj("قديم", "2adiim", "قديمة 2adiime", "old (things)"),
    dAdj("حارّ", "7aarr", "حارّة 7aarra", "hot, spicy"),
    dAdj("عربي", "3arabi", "عربية 3arabiyye", "Arabic, Arab"),
    dAdj("إيطالي", "iTaali", "إيطالية iTaaliyye", "Italian"),
    dAdj("هندي", "hindi", "هندية hindiyye", "Indian"),
    dPrep("عن", "3an", "about; from", "7akatli **3ann**ak ktiir = she told me a lot about you · 3annik = about you (f)"),
    dPrep("مع", "ma3", "with", "baTla3 **ma3** 7ada = I go out with someone"),
    dPrep("من", "min", "from", "**min** wein inti? = where are you from? · ana **min** 7eifa = I'm from Haifa"),
    dPrep("بـ", "b- / bi- (bil- = bi + il)", "in, at", "saakne **bil**-Quds = I live in Jerusalem · **b**-sharkit hai-tek = at a high-tech company · **b**-wa2t el-faraagh = in free time"),
    dPrep("على", "3ala / 3a-", "on; to", "bmuut **3al**-akl el-iTaali = I'm crazy about (lit. I die on) Italian food · mnruu7 **3ala** maT3am = we'll go to a restaurant"),
    dConj("و", "w- / wa-", "and"),
    dConj("بس", "bass", "but"),
    dConj("اللي", "elli / illi", "that, which, who", "el-musii2a elli bt7ibbha = the music that you like"),
    dConj("كلّ ما", "kull ma", "the more … / every time that", "kull ma kaan 7aarr aktar, a7san = the spicier, the better")
)
