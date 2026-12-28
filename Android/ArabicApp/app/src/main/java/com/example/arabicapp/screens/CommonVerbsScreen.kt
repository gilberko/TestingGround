package com.example.arabicapp.screens

import androidx.compose.foundation.layout.Column
import androidx.navigation.NavController
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.Alignment
import androidx.compose.material3.Button
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp

// Each form is "Arabic arabizi". iPres/iPast/iFut = I; m* = you (m); f* = you (f).
private data class CommonVerbEntry(
    val en: String,
    val ar: String,
    val tr: String,
    val note: String? = null,
    val iPres: String,
    val iPast: String,
    val iFut: String,
    val mPres: String,
    val mPast: String,
    val mImp: String,
    val fPres: String,
    val fPast: String,
    val fImp: String,
    val example: String? = null,
)

private val movementVerbs = listOf(
    CommonVerbEntry("to walk", "مشى", "masha",
        iPres = "بمشي bamshi", iPast = "مشيت masheet", iFut = "رح امشي ra7 amshi",
        mPres = "بتمشي btimshi", mPast = "مشيت masheet", mImp = "امشي imshi",
        fPres = "بتمشي btimshi (same as m)", fPast = "مشيتِ masheeti", fImp = "امشي imshi (same as m)"),
    CommonVerbEntry("to run", "ركض", "rakad",
        iPres = "بركض barkod", iPast = "ركضت rakadt", iFut = "رح اركض ra7 arkod",
        mPres = "بتركض btirkod", mPast = "ركضت rakadt", mImp = "اركض urkod",
        fPres = "بتركضي btirkodi", fPast = "ركضتِ rakadti", fImp = "اركضي urkodi"),
    CommonVerbEntry("to go", "راح", "raa7",
        iPres = "بروح baruu7", iPast = "رحت ru7t", iFut = "رح أروح ra7 aruu7",
        mPres = "بتروح bitruu7", mPast = "رحت ru7t", mImp = "روح ruu7",
        fPres = "بتروحي bitruu7i", fPast = "رحتِ ru7ti", fImp = "روحي ruu7i"),
    CommonVerbEntry("to return", "رجع", "rija3",
        iPres = "برجع barja3", iPast = "رجعت rji3t", iFut = "رح ارجع ra7 arja3",
        mPres = "بترجع btirja3", mPast = "رجعت rji3t", mImp = "ارجع irja3",
        fPres = "بترجعي btirja3i", fPast = "رجعتِ rji3ti", fImp = "ارجعي irja3i"),
    CommonVerbEntry("to drive", "ساق", "saa2", note = "qaf → glottal stop",
        iPres = "بسوق basuu2", iPast = "سقت su2t", iFut = "رح أسوق ra7 asuu2",
        mPres = "بتسوق bitsuu2", mPast = "سقت su2t", mImp = "سوق suu2",
        fPres = "بتسوقي bitsuu2i", fPast = "سقتِ su2ti", fImp = "سوقي suu2i"),
    CommonVerbEntry("to stop / to stand", "وقف", "wi2if",
        note = "Same word; context distinguishes: \"o2af!\" = Stop! / \"wi2if 3ala rijleih\" = standing on his feet. Stop someone / something (a car, a taxi) = وقّف wa22af: wa22if hon! = stop here!",
        iPres = "بوقف bo2af", iPast = "وقفت wi2ift", iFut = "رح اوقف ra7 o2af",
        mPres = "بتوقف bto2af", mPast = "وقفت wi2ift", mImp = "اوقف o2af",
        fPres = "بتوقفي bto2afi", fPast = "وقفتِ wi2ifti", fImp = "اوقفي o2afi"),
    CommonVerbEntry("to turn (right / left)", "لفّ", "laff",
        note = "liff 3al-yamiin / liff 3ash-shmaal = turn right / turn left. Syrian/Lebanese also برم baram: brom 3al-yamiin. In a taxi you'll also hear خود يمين khud yamiin = take a right",
        iPres = "بلفّ baliff", iPast = "لفّيت laffeet", iFut = "رح الفّ ra7 aliff",
        mPres = "بتلفّ btliff", mPast = "لفّيت laffeet", mImp = "لفّ liff",
        fPres = "بتلفّي btliffi", fPast = "لفّيتِ laffeeti", fImp = "لفّي liffi"),
    CommonVerbEntry("to continue / to keep going", "كمّل", "kammal",
        note = "kammel dughri = keep going straight. ضلّ dall + verb = keep doing something: dallak maashi = keep going",
        iPres = "بكمّل bakammel", iPast = "كمّلت kammalt", iFut = "رح اكمّل ra7 akammel",
        mPres = "بتكمّل btkammel", mPast = "كمّلت kammalt", mImp = "كمّل kammel",
        fPres = "بتكمّلي btkammli", fPast = "كمّلتِ kammalti", fImp = "كمّلي kammli"),
    CommonVerbEntry("to jump", "نطّ", "natt",
        note = "Everyday word in Palestinian and Syrian/Lebanese; قفز 2afaz is the formal/MSA word",
        iPres = "بنطّ banott", iPast = "نطّيت natteet", iFut = "رح انطّ ra7 anott",
        mPres = "بتنطّ bitnott", mPast = "نطّيت natteet", mImp = "نطّ nott",
        fPres = "بتنطّي bitnotti", fPast = "نطّيتِ natteeti", fImp = "نطّي notti"),
    CommonVerbEntry("to swim", "سبح", "sibi7",
        note = "Vowels vary by region (sbi7t / saba7t). Palestinian/Jordanian also عام 3aam (ba3uum, 3umt, 3uum!)",
        iPres = "بسبح basba7", iPast = "سبحت sbi7t", iFut = "رح اسبح ra7 asba7",
        mPres = "بتسبح btisba7", mPast = "سبحت sbi7t", mImp = "اسبح isba7",
        fPres = "بتسبحي btisba7i", fPast = "سبحتِ sbi7ti", fImp = "اسبحي isba7i"),
    CommonVerbEntry("to dive", "غطس", "ghitis",
        note = "Also غاص ghaas (diving deep, scuba). غطس also means to dip / go under the water",
        iPres = "بغطس baghtas", iPast = "غطست ghtist", iFut = "رح اغطس ra7 aghtas",
        mPres = "بتغطس btightas", mPast = "غطست ghtist", mImp = "اغطس ightas",
        fPres = "بتغطسي btightasi", fPast = "غطستِ ghtisti", fImp = "اغطسي ightasi"),
    CommonVerbEntry("to arrive", "وصل", "wisil",
        note = "Present vowels vary: buusal / bawsal; Syrian/Lebanese biwsal. Imperative is rare (used like \"get there!\")",
        iPres = "بوصل buusal", iPast = "وصلت wsilt", iFut = "رح اوصل ra7 uusal",
        mPres = "بتوصل btuusal", mPast = "وصلت wsilt", mImp = "اوصل uusal",
        fPres = "بتوصلي btuusali", fPast = "وصلتِ wsilti", fImp = "اوصلي uusali"),
    CommonVerbEntry("to leave", "طلع", "tili3",
        note = "Leave a place = tili3 min (lit. \"go out of\"). Leave something / someone behind = ترك tarak or خلّى khalla. \"I'm off\" = ana maashi; Lebanese also فلّ fall = to leave / head off",
        iPres = "بطلع batla3", iPast = "طلعت tli3t", iFut = "رح اطلع ra7 atla3",
        mPres = "بتطلع btitla3", mPast = "طلعت tli3t", mImp = "اطلع itla3",
        fPres = "بتطلعي btitla3i", fPast = "طلعتِ tli3ti", fImp = "اطلعي itla3i"),
    CommonVerbEntry("to enter", "فات", "faat",
        note = "The everyday Levantine word; دخل dakhal is also used (a bit more formal). فوت! fuut! = come in!",
        iPres = "بفوت bafuut", iPast = "فتت futt", iFut = "رح افوت ra7 afuut",
        mPres = "بتفوت bitfuut", mPast = "فتت futt", mImp = "فوت fuut",
        fPres = "بتفوتي bitfuuti", fPast = "فتتِ futti", fImp = "فوتي fuuti"),
    CommonVerbEntry("to exit / to go out", "طلع", "tili3",
        note = "Same verb as \"to leave\" (and also \"to go up\"). Exit (sign) = مخرج makhraj. itla3 barra! = get out!",
        iPres = "بطلع batla3", iPast = "طلعت tli3t", iFut = "رح اطلع ra7 atla3",
        mPres = "بتطلع btitla3", mPast = "طلعت tli3t", mImp = "اطلع itla3",
        fPres = "بتطلعي btitla3i", fPast = "طلعتِ tli3ti", fImp = "اطلعي itla3i"),
)

private val toBeVerbs = listOf(
    CommonVerbEntry("to be", "كان", "kaan",
        note = "In the present there is no verb, just like Hebrew: ana ta3baan = I (am) tired. The present form bakuun is used for habits (what you usually are), after biddi / laazim, and for \"will be\": ana ta3baan = I'm tired (right now), but bakuun ta3baan = I'm (usually) tired. See the habit examples below. " +
            "Yes, كان يا ما كان kaan ya ma kaan (\"once upon a time\") uses this same kaan. It's usually read as \"there was, or there wasn't\" (ما = not). " +
            "False friend: Hebrew כאן (here) sounds like Arabic كان (was). \"Here\" in Arabic is هون hon",
        iPres = "بكون bakuun", iPast = "كنت kunt", iFut = "رح اكون ra7 akuun",
        mPres = "بتكون btkuun", mPast = "كنت kunt", mImp = "كون kuun",
        fPres = "بتكوني btkuuni", fPast = "كنتِ kunti", fImp = "كوني kuuni",
        example = "كنت في البيت — kunt fil-beit — I was at home\n" +
            "بكرا رح اكون بالشغل — bukra ra7 akuun bish-shughl — Tomorrow I'll be at work\n" +
            "Habits (bakuun = I'm usually):\n" +
            "كل يوم بكون بالشغل الساعة تسعة — kull yoom bakuun bish-shughl es-saa3a tis3a — Every day I'm at work at nine\n" +
            "دايماً بكون تعبان بعد الشغل — daayman bakuun ta3baan ba3d esh-shughl — I'm always tired after work\n" +
            "بالصيف بكون الجو شوب — bis-seif bikuun ej-jaw shoob — In summer the weather is (usually) hot\n" +
            "لمّا بشرب قهوة بكون مبسوط — lamma bashrab 2ahwe bakuun mabsuut — When I drink coffee I'm happy\n" +
            "يوم الجمعة ما بكون بالبيت — yoom ej-jum3a ma bakuun bil-beit — On Fridays I'm not at home\n" +
            "After biddi / laazim (no b-):\n" +
            "بدّي اكون دكتور — biddi akuun daktoor — I want to be a doctor\n" +
            "لازم تكون هون بكرا — laazim tkuun hon bukra — You (m) have to be here tomorrow\n" +
            "كون منيح — kuun mnii7 — Be good (to a man)\n" +
            "كان يا ما كان — kaan ya ma kaan — Once upon a time"),
)

private val haveWantVerbs = listOf(
    CommonVerbEntry("to have", "عند", "3ind",
        note = "Not a verb: عند 3ind = \"at / by\" + the possessive ending (-i, -ak, -ik): \"at me (there is)…\". Same idea as Hebrew יש לי yesh li. Have on you right now = مع ma3: ma3ak masaari? = do you have money on you?",
        iPres = "عندي 3indi", iPast = "كان عندي kaan 3indi", iFut = "رح يكون عندي ra7 ykuun 3indi",
        mPres = "عندك 3indak", mPast = "كان عندك kaan 3indak", mImp = "— (no imperative)",
        fPres = "عندِك 3indik", fPast = "كان عندِك kaan 3indik", fImp = "— (no imperative)",
        example = "عندي سيّارة — 3indi sayyaara — I have a car\n" +
            "ما عندي وقت — ma 3indi wa2t — I don't have time\n" +
            "عندك إخوة؟ — 3indak ikhwe? — Do you (m) have brothers and sisters?\n" +
            "كان عندي كلب — kaan 3indi kalb — I had a dog"),
    CommonVerbEntry("to want", "بدّ", "bidd",
        note = "Not a verb: from bi-wuddi \"in my wish\" + the possessive ending. Syrian/Lebanese: baddi / baddak / baddik. Followed by a verb without b-: biddi ashrab. The real verb أراد araada (yuriid) is MSA only",
        iPres = "بدّي biddi", iPast = "كان بدّي kaan biddi", iFut = "رح يكون بدّي ra7 ykuun biddi (rare)",
        mPres = "بدّك biddak", mPast = "كان بدّك kaan biddak", mImp = "— (no imperative)",
        fPres = "بدِّك biddik", fPast = "كان بدِّك kaan biddik", fImp = "— (no imperative)",
        example = "بدّي اشرب قهوة — biddi ashrab 2ahwe — I want to drink coffee\n" +
            "شو بدّك؟ — shu biddak? — What do you (m) want?\n" +
            "ما بدّي — ma biddi — I don't want (to)\n" +
            "كان بدّي اجي بس ما قدرت — kaan biddi aaji bass ma 2dirt — I wanted to come but I couldn't"),
)

private val feelingsVerbs = listOf(
    CommonVerbEntry("to cry", "بكى", "baka",
        note = "عيّط 3ayyat is also heard for \"to cry\" (it's the standard word in Egyptian), but in parts of the Levant it means \"to shout / call out\". Usage varies, so baka is the safe choice",
        iPres = "ببكي babki", iPast = "بكيت bakeet", iFut = "رح ابكي ra7 abki",
        mPres = "بتبكي btibki", mPast = "بكيت bakeet", mImp = "ابكي ibki",
        fPres = "بتبكي btibki (same as m)", fPast = "بكيتِ bakeeti", fImp = "ابكي ibki (same as m)"),
    CommonVerbEntry("to laugh", "ضحك", "di7ik",
        note = "Laugh at = di7ik 3ala, which also means \"to fool / trick\" (di7ik 3alei = he fooled him)",
        iPres = "بضحك bad7ak", iPast = "ضحكت d7ikt", iFut = "رح اضحك ra7 ad7ak",
        mPres = "بتضحك btid7ak", mPast = "ضحكت d7ikt", mImp = "اضحك id7ak",
        fPres = "بتضحكي btid7aki", fPast = "ضحكتِ d7ikti", fImp = "اضحكي id7aki"),
    CommonVerbEntry("to smile", "ابتسم", "ibtasam",
        note = "Also تبسّم tbassam. A smile = ابتسامة ibtisaame",
        iPres = "ببتسم babtisim", iPast = "ابتسمت ibtasamt", iFut = "رح ابتسم ra7 abtisim",
        mPres = "بتبتسم btibtisim", mPast = "ابتسمت ibtasamt", mImp = "ابتسم ibtisim",
        fPres = "بتبتسمي btibtismi", fPast = "ابتسمتِ ibtasamti", fImp = "ابتسمي ibtismi"),
)

private val techCheckingVerbs = listOf(
    CommonVerbEntry("to record", "سجّل", "sajjal",
        note = "Record audio / video; also \"to register / sign up\"",
        iPres = "بسجّل basajjel", iPast = "سجّلت sajjalt", iFut = "رح اسجّل ra7 asajjel",
        mPres = "بتسجّل btsajjel", mPast = "سجّلت sajjalt", mImp = "سجّل sajjel",
        fPres = "بتسجّلي btsajjli", fPast = "سجّلتِ sajjalti", fImp = "سجّلي sajjli"),
    CommonVerbEntry("to connect", "وصّل", "wassal",
        note = "Connect a cable / device. Also \"to give a ride\": wasselni = drop me off. Connect to Wi-Fi: itwassal bil-wifi (wording varies)",
        iPres = "بوصّل bawassel", iPast = "وصّلت wassalt", iFut = "رح اوصّل ra7 awassel",
        mPres = "بتوصّل btwassel", mPast = "وصّلت wassalt", mImp = "وصّل wassel",
        fPres = "بتوصّلي btwassli", fPast = "وصّلتِ wassalti", fImp = "وصّلي wassli"),
    CommonVerbEntry("to disconnect", "فصل", "fasal",
        note = "Unplug / cut off. The connection dropped = الخطّ انقطع el-khatt in2ata3",
        iPres = "بفصل bafsil", iPast = "فصلت fasalt", iFut = "رح افصل ra7 afsil",
        mPres = "بتفصل btifsil", mPast = "فصلت fasalt", mImp = "افصل ifsil",
        fPres = "بتفصلي btifsli", fPast = "فصلتِ fasalti", fImp = "افصلي ifsli"),
    CommonVerbEntry("to check", "فحص", "fa7as",
        note = "Examine / test (a check-up = فحص fa7s). Everyday \"check\" is also شيّك shayyak, from English: shayyik 3al-imeil = check the email",
        iPres = "بفحص baf7as", iPast = "فحصت fa7ast", iFut = "رح افحص ra7 af7as",
        mPres = "بتفحص btif7as", mPast = "فحصت fa7ast", mImp = "افحص if7as",
        fPres = "بتفحصي btif7asi", fPast = "فحصتِ fa7asti", fImp = "افحصي if7asi"),
    CommonVerbEntry("to verify / to make sure", "تأكّد", "t2akkad",
        note = "t2akkad min = verify / make sure of. Are you sure? = متأكّد؟ mit2akked? (f: mit2akkde?)",
        iPres = "بتأكّد bat2akkad", iPast = "تأكّدت t2akkadt", iFut = "رح اتأكّد ra7 at2akkad",
        mPres = "بتتأكّد btit2akkad", mPast = "تأكّدت t2akkadt", mImp = "تأكّد t2akkad",
        fPres = "بتتأكّدي btit2akkadi", fPast = "تأكّدتِ t2akkadti", fImp = "تأكّدي t2akkadi"),
    CommonVerbEntry("to test", "اختبر", "ikhtabar",
        note = "Formal / technical: test a product, a theory, a student (اختبار ikhtibaar = a test / exam). In everyday speech people mostly say جرّب jarrab (try it out) or فحص fa7as (check / medical test: fa7S damm = a blood test)",
        iPres = "بختبر bakhtiber", iPast = "اختبرت ikhtabart", iFut = "رح اختبر ra7 akhtiber",
        mPres = "بتختبر btikhtiber", mPast = "اختبرت ikhtabart", mImp = "اختبر ikhtiber",
        fPres = "بتختبري btikhtibri", fPast = "اختبرتِ ikhtabarti", fImp = "اختبري ikhtibri",
        example = "لازم نختبر البرنامج قبل ما نطلقه — laazim nikhtiber el-barnaamaj 2abel ma nTal2o — We have to test the program before we release it\n" +
            "جرّب السيّارة قبل ما تشتريها — jarreb es-sayyaara 2abel ma tishtriiha — Test-drive the car before you buy it"),
)

private val communicationVerbs = listOf(
    CommonVerbEntry("to speak / to talk", "حكى", "7aka", note = "Same word for both. احكي i7ki / e7ki is the command \"speak!\", and in Lebanese also \"I speak\" without b-: baddi e7ki = I want to speak (Pal biddi a7ki)",
        iPres = "بحكي ba7ki", iPast = "حكيت 7akeet", iFut = "رح احكي ra7 a7ki",
        mPres = "بتحكي bti7ki", mPast = "حكيت 7akeet", mImp = "احكي i7ki",
        fPres = "بتحكي bti7ki (same as m)", fPast = "حكيتِ 7akeeti", fImp = "احكي i7ki (same as m)"),
    CommonVerbEntry("to say", "قال", "2aal", note = "qaf → glottal stop",
        iPres = "بقول ba2uul", iPast = "قلت 2ult", iFut = "رح أقول ra7 a2uul",
        mPres = "بتقول bit2uul", mPast = "قلت 2ult", mImp = "قول 2uul",
        fPres = "بتقولي bit2uuli", fPast = "قلتِ 2ulti", fImp = "قولي 2uuli"),
    CommonVerbEntry("to shout / to yell", "صرخ", "sarakh",
        note = "Same word for both; زعق zi3i2 is also common",
        iPres = "بصرخ basrukh", iPast = "صرخت sarakht", iFut = "رح اصرخ ra7 asrukh",
        mPres = "بتصرخ btusrukh", mPast = "صرخت sarakht", mImp = "اصرخ usrukh",
        fPres = "بتصرخي btusrukhi", fPast = "صرختِ sarakhti", fImp = "اصرخي usrukhi"),
    CommonVerbEntry("to apologize", "اعتذر", "i3tazar",
        note = "Apologize to someone = i3tazar min. In practice people usually just say آسف aasif (f: آسفة aasfe) = sorry, or سامحني saam7ni = forgive me",
        iPres = "بعتذر ba3tazer", iPast = "اعتذرت i3tazart", iFut = "رح اعتذر ra7 a3tazer",
        mPres = "بتعتذر bti3tazer", mPast = "اعتذرت i3tazart", mImp = "اعتذر i3tazer",
        fPres = "بتعتذري bti3tazri", fPast = "اعتذرتِ i3tazarti", fImp = "اعتذري i3tazri"),
    CommonVerbEntry("to thank", "شكر", "shakar",
        note = "bashkurak (to a man) / bashkurik (to a woman) = I thank you. Everyday: shukran; Syrian/Lebanese also yislamu",
        iPres = "بشكر bashkur", iPast = "شكرت shakart", iFut = "رح اشكر ra7 ashkur",
        mPres = "بتشكر btushkur", mPast = "شكرت shakart", mImp = "اشكر ushkur",
        fPres = "بتشكري btushkri", fPast = "شكرتِ shakarti", fImp = "اشكري ushkri"),
    CommonVerbEntry("to ask", "سأل", "sa2al",
        note = "Ask someone = sa2al + the person: is2alo = ask him. Ask for something / request / order = طلب talab",
        iPres = "بسأل bas2al", iPast = "سألت sa2alt", iFut = "رح اسأل ra7 as2al",
        mPres = "بتسأل btis2al", mPast = "سألت sa2alt", mImp = "اسأل is2al",
        fPres = "بتسألي btis2ali", fPast = "سألتِ sa2alti", fImp = "اسألي is2ali"),
    CommonVerbEntry("to answer", "جاوب", "jaawab",
        note = "Reply / answer the phone = ردّ radd (3ala): ma radd 3alayy = he didn't answer me",
        iPres = "بجاوب bajaawib", iPast = "جاوبت jaawabt", iFut = "رح اجاوب ra7 ajaawib",
        mPres = "بتجاوب btjaawib", mPast = "جاوبت jaawabt", mImp = "جاوب jaawib",
        fPres = "بتجاوبي btjaawbi", fPast = "جاوبتِ jaawabti", fImp = "جاوبي jaawbi"),
    CommonVerbEntry("to call someone on the phone", "اتّصل ب", "ittasal b-",
        note = "Literally \"connected with\". Very common alternative: رنّ على rann 3ala (\"rang\"), e.g. رنّيت عليه ranneet 3alei = I called him",
        iPres = "بتّصل battasel", iPast = "اتّصلت ittasalt", iFut = "رح اتّصل ra7 attasel",
        mPres = "بتتّصل btittasel", mPast = "اتّصلت ittasalt", mImp = "اتّصل ittasel",
        fPres = "بتتّصلي btittasli", fPast = "اتّصلتِ ittasalti", fImp = "اتّصلي ittasli",
        example = "بدّي اتّصل بإمّي بكرا الصبح — biddi attasel b-immi bukra es-sub7 — I want to call my mother tomorrow morning\n" +
            "رنّ عليّ لمّا توصل — rinn 3alayy lamma tuusal — Call me when you arrive (to a man)\n" +
            "اتّصلت فيك مبارح بس ما رديت — ittasalt fiik mbaari7 bass ma raddeet — I called you yesterday but you didn't answer"),
    CommonVerbEntry("to meet", "قابل", "2aabal",
        note = "Meet someone (by arrangement, an interview, an official). Meet each other = التقى iltaa2a: minitlaa2a bukra? = shall we meet tomorrow? Meet = get to know = تعرّف على t3arraf 3ala (tsharrafna = nice to meet you). Casually you also just say shaaf: shufto mbaari7 = I met (saw) him yesterday",
        iPres = "بقابل ba2aabel", iPast = "قابلت 2aabalt", iFut = "رح اقابل ra7 a2aabel",
        mPres = "بتقابل bit2aabel", mPast = "قابلت 2aabalt", mImp = "قابل 2aabel",
        fPres = "بتقابلي bit2aabli", fPast = "قابلتِ 2aabalti", fImp = "قابلي 2aabli",
        example = "قابلت المدير اليوم — 2aabalt el-mudiir el-yoom — I met the manager today\n" +
            "وين منلتقى؟ — wein minitlaa2a? — Where shall we meet?"),
    CommonVerbEntry("to detail / to explain in detail (לפרט)", "فصّل", "fassal",
        note = "Give the details: fassilli = give me the details (to a man). بالتفصيل bit-tafsiil = in detail. The same verb also means to tailor (clothes)",
        iPres = "بفصّل bafassel", iPast = "فصّلت fassalt", iFut = "رح افصّل ra7 afassel",
        mPres = "بتفصّل btfassel", mPast = "فصّلت fassalt", mImp = "فصّل fassel",
        fPres = "بتفصّلي btfassli", fPast = "فصّلتِ fassalti", fImp = "فصّلي fassli",
        example = "احكيلي بالتفصيل — i7kiili bit-tafsiil — Tell me in detail (to a man)"),
    CommonVerbEntry("to report (לדווח)", "بلّغ", "ballagh",
        note = "Report / inform: ballagh esh-shurta = report to the police, ballagh 3an = report (on) something. A written report = تقرير ta2riir: katab ta2riir = he wrote a report",
        iPres = "ببلّغ baballegh", iPast = "بلّغت ballaght", iFut = "رح ابلّغ ra7 aballegh",
        mPres = "بتبلّغ btballegh", mPast = "بلّغت ballaght", mImp = "بلّغ ballegh",
        fPres = "بتبلّغي btballghi", fPast = "بلّغتِ ballaghti", fImp = "بلّغي ballghi",
        example = "لازم نبلّغ الشرطة — laazim nballegh esh-shurta — We have to report it to the police"),
    CommonVerbEntry("to be silent / to keep quiet (לשתוק)", "سكت", "sikit",
        note = "uskut! = be quiet! / shut up! (blunt). سكّت sakkat = to make someone be quiet. Silence = سكوت skuut",
        iPres = "بسكت baskut", iPast = "سكتت sikitt", iFut = "رح اسكت ra7 askut",
        mPres = "بتسكت btiskut", mPast = "سكتت sikitt", mImp = "اسكت uskut",
        fPres = "بتسكتي btiskuti", fPast = "سكتّي sikitti", fImp = "اسكتي uskuti",
        example = "ليش ساكت؟ — leish saaket? — Why are you (m) so quiet?"),
    CommonVerbEntry("to promise", "وعد", "wa3ad",
        note = "A promise = وعد wa3d. \"I promise (you)!\" = بوعدك! baw3dak (to a woman baw3dik). The present forms vary by region (baw3id / bo3id), so check with your teacher",
        iPres = "بوعد baw3id", iPast = "وعدت wa3adt", iFut = "رح اوعد ra7 aw3id",
        mPres = "بتوعد btaw3id", mPast = "وعدت wa3adt", mImp = "اوعد ow3id (rare)",
        fPres = "بتوعدي btaw3di", fPast = "وعدتِ wa3adti", fImp = "اوعدي ow3di (rare)",
        example = "وعدتني إنّك تيجي — wa3adtni innak tiiji — You (m) promised me you'd come\n" +
            "بوعدك ما رح أتأخّر — baw3dak ma ra7 at2akhkhar — I promise you I won't be late"),
    CommonVerbEntry("to lie", "كذب", "kizib",
        note = "A lie = كذبة kizbe; liar = كذّاب kazzaab. Lie to someone = kizib 3ala: kizib 3alayy = he lied to me. Lebanese past: kezeb",
        iPres = "بكذب bakzib", iPast = "كذبت kzibt", iFut = "رح اكذب ra7 akzib",
        mPres = "بتكذب btikzib", mPast = "كذبت kzibt", mImp = "— (rare)",
        fPres = "بتكذبي btikzibi", fPast = "كذبتِ kzibti", fImp = "— (rare)",
        example = "ما تكذب عليّ! — ma tikzib 3alayy! — Don't lie to me! (to a man)\n" +
            "هاد كذّاب — haad kazzaab — He's a liar"),
    CommonVerbEntry("to deceive / to cheat", "غشّ", "ghashsh",
        note = "Cheat on an exam, cheat a customer, adulterate goods (ghashsh fil-imti7aan = cheated on the exam). Deceive / trick = خدع khada3 (more formal). Fool someone = ضحك على Di7ik 3ala (lit. \"laughed at\"): Di7ik 3alayy = he fooled me",
        iPres = "بغشّ baghushsh", iPast = "غشّيت ghashsheet", iFut = "رح اغشّ ra7 aghushsh",
        mPres = "بتغشّ btighushsh", mPast = "غشّيت ghashsheet", mImp = "— (no imperative)",
        fPres = "بتغشّي btighushshi", fPast = "غشّيتِ ghashsheeti", fImp = "— (no imperative)",
        example = "البيّاع غشّني — el-bayyaa3 ghashshni — The seller cheated me\n" +
            "ضحكوا علينا — Di7ku 3aleina — They fooled us"),
    CommonVerbEntry("to negotiate", "فاوض", "faawaD",
        note = "Formal: negotiate a deal, a contract, a salary (مفاوضات mufaawaDaat = negotiations). Haggling over a price in the market = فاصل faaSal: bifaaSel 3as-si3r = he haggles over the price",
        iPres = "بفاوض bafaawiD", iPast = "فاوضت faawaDt", iFut = "رح افاوض ra7 afaawiD",
        mPres = "بتفاوض bitfaawiD", mPast = "فاوضت faawaDt", mImp = "فاوض faawiD",
        fPres = "بتفاوضي bitfaawDi", fPast = "فاوضتِ faawaDti", fImp = "فاوضي faawDi",
        example = "فاوضت على المعاش — faawaDt 3al-ma3aash — I negotiated my salary\n" +
            "فاصِل، الأسعار هون غالية — faaSil, el-as3aar hon ghaalye — Haggle, the prices here are high (to a man)"),
)

private val sensesVerbs = listOf(
    CommonVerbEntry("to see", "شاف", "shaaf",
        note = "Syrian/Lebanese past: شفت shift",
        iPres = "بشوف bashuuf", iPast = "شفت shuft", iFut = "رح أشوف ra7 ashuuf",
        mPres = "بتشوف bitshuuf", mPast = "شفت shuft", mImp = "شوف shuuf",
        fPres = "بتشوفي bitshuufi", fPast = "شفتِ shufti", fImp = "شوفي shuufi"),
    CommonVerbEntry("to look", "اطّلّع", "ittalla3",
        note = "To look at = ittalla3 3ala. شوف! shuuf! is also used for \"look!\"",
        iPres = "بطّلّع battalla3", iPast = "اطّلّعت ittalla3t", iFut = "رح اطّلّع ra7 attalla3",
        mPres = "بتطّلّع btittalla3", mPast = "اطّلّعت ittalla3t", mImp = "اطّلّع ittalla3",
        fPres = "بتطّلّعي btittal3i", fPast = "اطّلّعتِ ittalla3ti", fImp = "اطّلّعي ittal3i"),
    CommonVerbEntry("to watch", "تفرّج", "tfarraj",
        note = "tfarraj 3ala = watch (TV, a game, a show). Palestinian also حضر 7iDir: 7Dirt film = I watched a movie",
        iPres = "بتفرّج batfarraj", iPast = "تفرّجت tfarrajt", iFut = "رح اتفرّج ra7 atfarraj",
        mPres = "بتتفرّج btitfarraj", mPast = "تفرّجت tfarrajt", mImp = "تفرّج tfarraj",
        fPres = "بتتفرّجي btitfarraji", fPast = "تفرّجتِ tfarrajti", fImp = "تفرّجي tfarraji"),
    CommonVerbEntry("to hear", "سمع", "simi3",
        note = "Syrian/Lebanese: sme3",
        iPres = "بسمع basma3", iPast = "سمعت simi3t", iFut = "رح اسمع ra7 asma3",
        mPres = "بتسمع btisma3", mPast = "سمعت simi3t", mImp = "اسمع isma3",
        fPres = "بتسمعي btisma3i", fPast = "سمعتِ simi3ti", fImp = "اسمعي isma3i"),
    CommonVerbEntry("to listen", "سمع", "simi3",
        note = "Same word as \"to hear\" in everyday speech (isma3! = listen!). نصّت nassat = to listen closely / pay attention",
        iPres = "بسمع basma3", iPast = "سمعت simi3t", iFut = "رح اسمع ra7 asma3",
        mPres = "بتسمع btisma3", mPast = "سمعت simi3t", mImp = "اسمع isma3",
        fPres = "بتسمعي btisma3i", fPast = "سمعتِ simi3ti", fImp = "اسمعي isma3i"),
)

private val mindVerbs = listOf(
    CommonVerbEntry("to know", "عرف", "3irif",
        note = "Also \"to find out\". Syrian/Lebanese past: 3refet",
        iPres = "بعرف ba3ref", iPast = "عرفت 3rift", iFut = "رح اعرف ra7 a3ref",
        mPres = "بتعرف bti3ref", mPast = "عرفت 3rift", mImp = "اعرف i3ref",
        fPres = "بتعرفي bti3rfi", fPast = "عرفتِ 3rifti", fImp = "اعرفي i3rfi"),
    CommonVerbEntry("to think", "فكّر", "fakkar",
        note = "fakkar fi / fakkar 3an = think about. \"I think that…\" = بفكّر إنّه bafakker inno, or بظنّ bazunn",
        iPres = "بفكّر bafakker", iPast = "فكّرت fakkart", iFut = "رح افكّر ra7 afakker",
        mPres = "بتفكّر btfakker", mPast = "فكّرت fakkart", mImp = "فكّر fakker",
        fPres = "بتفكّري btfakkri", fPast = "فكّرتِ fakkarti", fImp = "فكّري fakkri"),
    CommonVerbEntry("to believe", "صدّق", "sadda2",
        note = "Believe a person or a story (ma bsadde2! = I don't believe it!). Believe in God / an idea = آمن ب aaman b-",
        iPres = "بصدّق basadde2", iPast = "صدّقت sadda2t", iFut = "رح اصدّق ra7 asadde2",
        mPres = "بتصدّق btsadde2", mPast = "صدّقت sadda2t", mImp = "صدّق sadde2",
        fPres = "بتصدّقي btsad2i", fPast = "صدّقتِ sadda2ti", fImp = "صدّقي sad2i"),
    CommonVerbEntry("to understand", "فهم", "fihim",
        note = "fhimt? = got it? / ma fhimt = I didn't understand. Syrian/Lebanese past: fhemet",
        iPres = "بفهم bafham", iPast = "فهمت fhimt", iFut = "رح افهم ra7 afham",
        mPres = "بتفهم btifham", mPast = "فهمت fhimt", mImp = "افهم ifham",
        fPres = "بتفهمي btifhami", fPast = "فهمتِ fhimti", fImp = "افهمي ifhami"),
    CommonVerbEntry("to forget", "نسي", "nisi",
        iPres = "بنسى bansa", iPast = "نسيت niseet", iFut = "رح انسى ra7 ansa",
        mPres = "بتنسى btinsa", mPast = "نسيت niseet", mImp = "انسى insa",
        fPres = "بتنسي btinsi", fPast = "نسيتِ niseeti", fImp = "انسي insi"),
    CommonVerbEntry("to remember", "تذكّر", "tzakkar",
        note = "Also heard as tdhakkar. \"Do you remember?\" is often فاكر؟ faaker? (f: faakra?)",
        iPres = "بتذكّر batzakkar", iPast = "تذكّرت tzakkart", iFut = "رح اتذكّر ra7 atzakkar",
        mPres = "بتتذكّر btitzakkar", mPast = "تذكّرت tzakkart", mImp = "تذكّر tzakkar",
        fPres = "بتتذكّري btitzakkari", fPast = "تذكّرتِ tzakkarti", fImp = "تذكّري tzakkari"),
    CommonVerbEntry("to trust", "وثق ب", "wisi2 b-",
        note = "Trust in someone / something = وثق ب or وثق في (wisi2 b- / fi-). The ث is said s or t depending on the speaker, so forms vary; check with your teacher. Very common instead of the verb: the participle واثق waasi2 (ana mish waasi2 fii = I don't trust him) or the noun ثقة si2a (3indi si2a fiik = I trust you). To entrust someone with something = أمّن ammana 3ala",
        iPres = "بثق basi2", iPast = "وثقت wsi2t", iFut = "رح اثق ra7 asi2",
        mPres = "بتثق btisi2", mPast = "وثقت wsi2t", mImp = "ثق si2 (rare)",
        fPres = "بتثقي btis2i", fPast = "وثقتِ wsi2ti", fImp = "ثقي si2i (rare)",
        example = "عندي ثقة فيك — 3indi si2a fiik — I trust you (m)\n" +
            "أنا مش واثق فيه — ana mish waasi2 fii — I don't trust him"),
    CommonVerbEntry("to mean", "قصد", "2asad",
        note = "About what a person means: shu 2asdak? = what do you mean? (to a woman: 2asdik). ma 2asadt = I didn't mean it. About what a word means use يعني ya3ni: shu ya3ni \"shabaab\"? = what does \"shabaab\" mean?",
        iPres = "بقصد ba2sod", iPast = "قصدت 2asadt", iFut = "رح اقصد ra7 a2sod",
        mPres = "بتقصد bti2sod", mPast = "قصدت 2asadt", mImp = "— (no imperative)",
        fPres = "بتقصدي bti2sodi", fPast = "قصدتِ 2asadti", fImp = "— (no imperative)",
        example = "شو قصدك؟ — shu 2asdak? — What do you (m) mean?\n" +
            "آسف، ما قصدت — aasef, ma 2asadt — Sorry, I didn't mean it"),
    CommonVerbEntry("to question / to doubt", "شكّ ب", "shakk b-",
        note = "Question (doubt) something: bashukk fiiha = I doubt it. Question (interrogate) a person, police-style = حقّق مع 7a22a2 ma3. Just ask a question = sa2al (in Communication)",
        iPres = "بشكّ bashukk", iPast = "شكّيت shakkeet", iFut = "رح اشكّ ra7 ashukk",
        mPres = "بتشكّ bitshukk", mPast = "شكّيت shakkeet", mImp = "— (rare)",
        fPres = "بتشكّي bitshukki", fPast = "شكّيتِ shakkeeti", fImp = "— (rare)",
        example = "بشكّ إنّه رح ييجي — bashukk inno ra7 yiiji — I doubt he'll come\n" +
            "الشرطة حقّقت معه — esh-shurta 7a22a2at ma3o — The police questioned him"),
)

private val dailyLifeVerbs = listOf(
    CommonVerbEntry("to eat", "أكل", "akal",
        iPres = "باكل baakol", iPast = "أكلت akalt", iFut = "رح آكل ra7 aakol",
        mPres = "بتاكل btaakol", mPast = "أكلت akalt", mImp = "كُل kul",
        fPres = "بتاكلي btaakli", fPast = "أكلتِ akalti", fImp = "كُلي kuli",
        note = "Lebanese (often Syrian too): the past akalt (I / you m) is usually said with a short helping vowel, akal(e)t, stressed a-KAL-et. Lebanese you (f) is often heard as akalte. Don't confuse it with she ate = akalit / akalet, stressed on the first a (A-ka-let). Palestinian keeps akalt / akalti"),
    CommonVerbEntry("to drink", "شرب", "shirib",
        iPres = "بشرب bashrab", iPast = "شربت shiribt", iFut = "رح اشرب ra7 ashrab",
        mPres = "بتشرب btishrab", mPast = "شربت shiribt", mImp = "اشرب ishrab",
        fPres = "بتشربي btishrabi", fPast = "شربتِ shiribti", fImp = "اشربي ishrabi"),
    CommonVerbEntry("to sleep", "نام", "naam",
        iPres = "بنام banaam", iPast = "نمت nimt", iFut = "رح انام ra7 anaam",
        mPres = "بتنام bitnaam", mPast = "نمت nimt", mImp = "نام naam",
        fPres = "بتنامي bitnaami", fPast = "نمتِ nimti", fImp = "نامي naami"),
    CommonVerbEntry("to wear / to put on (ללבוש)", "لبس", "libis",
        note = "Same root as Hebrew לבש. Also = to get dressed. \"Wearing right now\" uses the participle: لابس laabis (m) / لابسة laabse (f). Vowels vary by region (labas is also heard). Opposite: شلح shala7 = to take off",
        iPres = "بلبس balbas", iPast = "لبست lbist", iFut = "رح البس ra7 albas",
        mPres = "بتلبس btilbas", mPast = "لبست lbist", mImp = "البس ilbas",
        fPres = "بتلبسي btilbasi", fPast = "لبستِ lbisti", fImp = "البسي ilbasi",
        example = "شو رح تلبس اليوم؟ — shu ra7 tilbas el-yoom? — What are you (m) going to wear today?\n" +
            "لابسة فستان أحمر — laabse fustaan a7mar — She's wearing a red dress\n" +
            "البس جاكيت، برد برّا — ilbas jakeet, bard barra — Put on a jacket, it's cold outside (to a man)"),
    CommonVerbEntry("to sit", "قعد", "2a3ad", note = "qaf → glottal stop. جلس jalas is the more formal word",
        iPres = "بقعد ba23od", iPast = "قعدت 2a3adt", iFut = "رح اقعد ra7 a23od",
        mPres = "بتقعد bti23od", mPast = "قعدت 2a3adt", mImp = "اقعد u23od",
        fPres = "بتقعدي bti23di", fPast = "قعدتِ 2a3adti", fImp = "اقعدي u23di"),
    CommonVerbEntry("to rest", "ارتاح", "irtaa7",
        iPres = "برتاح bartaa7", iPast = "ارتحت irta7t", iFut = "رح ارتاح ra7 artaa7",
        mPres = "بترتاح btirtaa7", mPast = "ارتحت irta7t", mImp = "ارتاح irtaa7",
        fPres = "بترتاحي btirtaa7i", fPast = "ارتحتِ irta7ti", fImp = "ارتاحي irtaa7i"),
    CommonVerbEntry("to turn on", "ولّع", "walla3",
        note = "Lit. \"ignited\": lights, fire, stove. For machines/TV also شغّل shaghghal",
        iPres = "بولّع bawalle3", iPast = "ولّعت walla3t", iFut = "رح اولّع ra7 awalle3",
        mPres = "بتولّع btwalle3", mPast = "ولّعت walla3t", mImp = "ولّع walle3",
        fPres = "بتولّعي btwal3i", fPast = "ولّعتِ walla3ti", fImp = "ولّعي wal3i"),
    CommonVerbEntry("to turn off", "طفّى", "taffa",
        iPres = "بطفّي bataffi", iPast = "طفّيت taffeet", iFut = "رح اطفّي ra7 ataffi",
        mPres = "بتطفّي btaffi", mPast = "طفّيت taffeet", mImp = "طفّي taffi",
        fPres = "بتطفّي btaffi (same as m)", fPast = "طفّيتِ taffeeti", fImp = "طفّي taffi (same as m)"),
    CommonVerbEntry("to behave / to act", "تصرّف", "tsarraf",
        note = "Behave nicely = tsarraf mnii7. The other meaning of Hebrew נהוג, \"it's customary\", = el-3aade inno… (عادة 3aade = custom / habit)",
        iPres = "بتصرّف batsarraf", iPast = "تصرّفت tsarraft", iFut = "رح اتصرّف ra7 atsarraf",
        mPres = "بتتصرّف btitsarraf", mPast = "تصرّفت tsarraft", mImp = "تصرّف tsarraf",
        fPres = "بتتصرّفي btitsarrafi", fPast = "تصرّفتِ tsarrafti", fImp = "تصرّفي tsarrafi"),
)

private val shoppingVerbs = listOf(
    CommonVerbEntry("to buy", "اشترى", "ishtara",
        iPres = "بشتري bashtri", iPast = "اشتريت ishtareet", iFut = "رح اشتري ra7 ashtri",
        mPres = "بتشتري btishtri", mPast = "اشتريت ishtareet", mImp = "اشتري ishtri",
        fPres = "بتشتري btishtri (same as m)", fPast = "اشتريتِ ishtareeti", fImp = "اشتري ishtri (same as m)"),
    CommonVerbEntry("to sell", "باع", "baa3",
        iPres = "ببيع babii3", iPast = "بعت bi3t", iFut = "رح ابيع ra7 abii3",
        mPres = "بتبيع bitbii3", mPast = "بعت bi3t", mImp = "بيع bii3",
        fPres = "بتبيعي bitbii3i", fPast = "بعتِ bi3ti", fImp = "بيعي bii3i"),
    CommonVerbEntry("to pay (לשלם)", "دفع", "dafa3",
        note = "Not \"to book\": that is حجز 7ajaz (see Travel). ادفع edfa3 / adfa3 without b- = (that) I pay. Also = to push (the sign on a door). ana badfa3! = I'll pay! / it's on me (also 3alayy). كاش kaash = cash, بالبطاقة bil-bitaa2a = by card",
        iPres = "بدفع badfa3", iPast = "دفعت dafa3t", iFut = "رح ادفع ra7 adfa3",
        mPres = "بتدفع btidfa3", mPast = "دفعت dafa3t", mImp = "ادفع idfa3",
        fPres = "بتدفعي btidfa3i", fPast = "دفعتِ dafa3ti", fImp = "ادفعي idfa3i",
        example = "قدّيش دفعت؟ — 2addeish dafa3t? — How much did you pay?\n" +
            "خلّيني ادفع — khalliini adfa3 — Let me pay\n" +
            "بدّي ادفع بالبطاقة — biddi adfa3 bil-bitaa2a — I want to pay by card"),
    CommonVerbEntry("to rent (לשכור — as the tenant)", "استأجر", "ista2jar",
        note = "The tenant rents from someone. Lebanese baddi esta2jer = I want to rent (Pal biddi asta2jer). Same root as أجّر ajjar (to rent out) and إجار ijaar (the rent money). In everyday speech you'll also hear اخد بالإجار akhad bil-ijaar = took (it) on rent",
        iPres = "بستأجر basta2jer", iPast = "استأجرت ista2jart", iFut = "رح استأجر ra7 asta2jer",
        mPres = "بتستأجر btista2jer", mPast = "استأجرت ista2jart", mImp = "استأجر ista2jer",
        fPres = "بتستأجري btista2jri", fPast = "استأجرتِ ista2jarti", fImp = "استأجري ista2jri",
        example = "استأجرنا شقّة بالقدس — ista2jarna sha22a bil-2uds — We rented an apartment in Jerusalem\n" +
            "قدّيش الإجار بالشهر؟ — 2addeish el-ijaar bish-shahr? — How much is the rent per month?"),
    CommonVerbEntry("to rent out (להשכיר — as the owner)", "أجّر", "ajjar",
        note = "The owner rents something out to someone (ajjar la-). Same root as استأجر ista2jar (to rent, as the tenant). \"For rent\" sign = للإيجار lil-iijaar",
        iPres = "بأجّر ba2ajjer", iPast = "أجّرت ajjart", iFut = "رح أجّر ra7 ajjer",
        mPres = "بتأجّر bit2ajjer", mPast = "أجّرت ajjart", mImp = "أجّر ajjer",
        fPres = "بتأجّري bit2ajjri", fPast = "أجّرتِ ajjarti", fImp = "أجّري ajjri",
        example = "أجّر شقّته لطالب — ajjar sha22to la-taalib — He rented his apartment out to a student"),
    CommonVerbEntry("to spend (money / time)", "صرف", "Saraf",
        note = "Spend money on something (להוציא כסף על) = Saraf masaari 3ala. Waste money (לבזבז) = ضيّع مصاري Dayya3 masaari, or صرف عالفاضي Saraf 3al-faaDi (spent on nothing). Formal: بذّر bazzar (wastefulness = tabziir). Spend time = 2aDDa (2aDDeit el-yoom bil-beit = I spent the day at home)",
        iPres = "بصرف baSrif", iPast = "صرفت Saraft", iFut = "رح اصرف ra7 aSrif",
        mPres = "بتصرف btiSrif", mPast = "صرفت Saraft", mImp = "اصرف iSrif",
        fPres = "بتصرفي btiSrifi", fPast = "صرفتِ Sarafti", fImp = "اصرفي iSrifi",
        example = "قدّيش صرفت عالعرس؟ — 2addeish Saraft 3al-3irs? — How much did you spend on the wedding?\n" +
            "ضيّعت مصاري عالفاضي — Dayya3t masaari 3al-faaDi — I wasted money for nothing"),
)

private val canDecideVerbs = listOf(
    CommonVerbEntry("to be able / can", "قدر", "2idir",
        note = "Yes, there is a regular verb for \"can\": قدر 2idir (qaf → glottal stop). ma ba2dar = I can't. Lebanese past: 2dert. " +
            "Lebanese/Syrian also say \"can\" with في fii + the object ending + a verb without b-: فيني fiini (also fiyyi) = I can, fiik / fiiki = you can, fii = he can, فيها fiiha = she can (that's the \"feha\" you hear), fiina, fiikon, fiihon. ma fiini = I can't. " +
            "مُمكن mumkin = maybe / is it possible? (mumkin tsaa3idni? = could you help me?). More in Learning → Verbs And Tenses → Special Verbs Worth Mentioning",
        iPres = "بقدر ba2dar", iPast = "قدرت 2dirt", iFut = "رح اقدر ra7 a2dar",
        mPres = "بتقدر bti2dar", mPast = "قدرت 2dirt", mImp = "— (no imperative)",
        fPres = "بتقدري bti2dari", fPast = "قدرتِ 2dirti", fImp = "— (no imperative)",
        example = "بتقدر تساعدني؟ — bti2dar tsaa3idni? — Can you (m) help me?\n" +
            "ما قدرت اجي مبارح — ma 2dirt aaji mbaari7 — I couldn't come yesterday\n" +
            "فيني ساعدك — fiini saa3dak — I can help you (Leb/Syr)\n" +
            "ما فيها تيجي اليوم — ma fiiha tiiji el-yoom — She can't come today (Leb/Syr)"),
    CommonVerbEntry("to decide", "قرّر", "2arrar",
        note = "qaf → glottal stop. Decision = قرار 2araar",
        iPres = "بقرّر ba2arrer", iPast = "قرّرت 2arrart", iFut = "رح اقرّر ra7 a2arrer",
        mPres = "بتقرّر bt2arrer", mPast = "قرّرت 2arrart", mImp = "قرّر 2arrer",
        fPres = "بتقرّري bt2arri", fPast = "قرّرتِ 2arrarti", fImp = "قرّري 2arri",
        example = "لسّا ما قرّرت — lissa ma 2arrart — I haven't decided yet\n" +
            "قرّرت اسافر عَ لبنان — 2arrart asaafer 3a-libnaan — I decided to travel to Lebanon"),
    CommonVerbEntry("to guess", "حزّر", "7azzar",
        note = "7azzer shu! = guess what! The formal/MSA word is خمّن khamman",
        iPres = "بحزّر ba7azzer", iPast = "حزّرت 7azzart", iFut = "رح احزّر ra7 a7azzer",
        mPres = "بتحزّر bt7azzer", mPast = "حزّرت 7azzart", mImp = "حزّر 7azzer",
        fPres = "بتحزّري bt7azzri", fPast = "حزّرتِ 7azzarti", fImp = "حزّري 7azzri",
        example = "حزّر مين شفت اليوم! — 7azzer miin shuft el-yoom! — Guess who I saw today!"),
    CommonVerbEntry("to agree (להסכים)", "وافق", "waafa2",
        note = "Agree to / approve something: waafa2 3ala. Agree with someone / come to an agreement = اتّفق مع ittafa2 ma3: ittafa2na = we agreed / deal! In conversation: ma3ak 7a2 = you're right",
        iPres = "بوافق bawaafe2", iPast = "وافقت waafa2t", iFut = "رح اوافق ra7 awaafe2",
        mPres = "بتوافق bitwaafe2", mPast = "وافقت waafa2t", mImp = "وافق waafe2",
        fPres = "بتوافقي bitwaaf2i", fPast = "وافقتِ waafa2ti", fImp = "وافقي waaf2i",
        example = "أبوه ما وافق — abuu ma waafa2 — His father didn't agree\n" +
            "اتّفقنا — ittafa2na — We agreed / Deal!"),
    CommonVerbEntry("to accept (לקבל)", "قبل", "2ibil",
        note = "Accept an offer, an apology, a job. ma ba2bal! = I won't accept (that)! Got accepted (to university, a job) = انقبل in2abal. To receive (a package, a salary) is a different verb: استلم istalam (in Actions & Tasks)",
        iPres = "بقبل ba2bal", iPast = "قبلت 2bilt", iFut = "رح اقبل ra7 a2bal",
        mPres = "بتقبل bti2bal", mPast = "قبلت 2bilt", mImp = "اقبل i2bal",
        fPres = "بتقبلي bti2bali", fPast = "قبلتِ 2bilti", fImp = "اقبلي i2bali",
        example = "قبلت الشغل — 2bilt esh-shughl — I accepted the job\n" +
            "انقبلت بالجامعة — in2abalt bil-jaam3a — I got accepted to university"),
)

private val travelVerbs = listOf(
    CommonVerbEntry("to travel (לנסוע)", "سافر", "saafar",
        note = "Travel abroad / out of town: saafar 3a-libnaan = traveled to Lebanon. مسافر msaafer = travelling / away. Going somewhere in town (by bus, by car) is just raa7: baruu7 bil-baas = I go by bus. Driving = saa2 (Movement)",
        iPres = "بسافر basaafer", iPast = "سافرت saafart", iFut = "رح اسافر ra7 asaafer",
        mPres = "بتسافر bitsaafer", mPast = "سافرت saafart", mImp = "سافر saafer",
        fPres = "بتسافري bitsaafri", fPast = "سافرتِ saafarti", fImp = "سافري saafri",
        example = "إيمتى مسافر؟ — eemta msaafer? — When are you (m) travelling?\n" +
            "سافرنا عَ تركيا بالصيف — saafarna 3a-turkiyya bis-seif — We travelled to Turkey in the summer"),
    CommonVerbEntry("to book / to reserve (להזמין מקום)", "حجز", "7ajaz",
        note = "For a hotel room, a table, a ticket. A reservation = حجز 7ajz; booked = محجوز ma7juuz. Don't mix it up with دفع dafa3 = to pay",
        iPres = "بحجز ba7jiz", iPast = "حجزت 7ajazt", iFut = "رح احجز ra7 a7jiz",
        mPres = "بتحجز bti7jiz", mPast = "حجزت 7ajazt", mImp = "احجز i7jiz",
        fPres = "بتحجزي bti7jizi", fPast = "حجزتِ 7ajazti", fImp = "احجزي i7jizi",
        example = "بدّي احجز غرفة لليلتين — biddi a7jiz ghurfe la-leilten — I want to book a room for two nights\n" +
            "حجزنا طاولة بالمطعم — 7ajazna Taawle bil-mat3am — We booked a table at the restaurant\n" +
            "حجزت الغرفة ودفعت بالبطاقة — 7ajazt el-ghurfe w-dafa3t bil-bitaa2a — I booked the room and paid by card"),
    CommonVerbEntry("to fly (לטוס)", "طار", "Taar",
        note = "Birds and planes fly: et-tayyaara Taarat = the plane took off. A person flying somewhere usually says سافرت بالطيّارة saafart bit-tayyaara = I flew (travelled by plane). Taar also = to vanish: Taaru el-masaari = the money is gone",
        iPres = "بطير baTiir", iPast = "طرت Tirt", iFut = "رح اطير ra7 aTiir",
        mPres = "بتطير bitTiir", mPast = "طرت Tirt", mImp = "طير Tiir",
        fPres = "بتطيري bitTiiri", fPast = "طرتِ Tirti", fImp = "طيري Tiiri",
        example = "الطيّارة رح تطير الساعة خمسة — et-tayyaara ra7 tTiir es-saa3a khamse — The plane will take off at five"),
    CommonVerbEntry("to sail (לשוט)", "أبحر", "ab7ar",
        note = "Formal / written word (from بحر ba7r = sea). In everyday speech people just say راح بالباخرة raa7 bil-baakhra (went by ship) or طلع بالشختورة Tili3 bish-shakhtuura (went out on a small boat, Leb/Syr). Spoken forms below are less common; check with your teacher",
        iPres = "ببحر bab7er", iPast = "أبحرت ab7art", iFut = "رح ابحر ra7 ab7er",
        mPres = "بتبحر btib7er", mPast = "أبحرت ab7art", mImp = "ابحر ab7er",
        fPres = "بتبحري btib7ri", fPast = "أبحرتِ ab7arti", fImp = "ابحري ab7ri",
        example = "طلعنا بالشختورة عالبحر — Tli3na bish-shakhtuura 3al-ba7r — We went out to sea on a boat"),
)

private val actionVerbs = listOf(
    CommonVerbEntry("to start / to begin (להתחיל)", "بلّش", "ballash",
        note = "The everyday word in Palestinian, Syrian and Lebanese. بدأ bada2 is formal / MSA. Start doing something = ballash + a verb without b-: ballasht ashtghil = I started working. Start work = ballash esh-shughl",
        iPres = "ببلّش baballesh", iPast = "بلّشت ballasht", iFut = "رح ابلّش ra7 aballesh",
        mPres = "بتبلّش btballesh", mPast = "بلّشت ballasht", mImp = "بلّش ballesh",
        fPres = "بتبلّشي btballshi", fPast = "بلّشتِ ballashti", fImp = "بلّشي ballshi",
        example = "بلّشت الشغل الساعة تمانية — ballasht esh-shughl es-saa3a tmaanye — I started work at eight\n" +
            "الفيلم بلّش — el-film ballash — The film has started\n" +
            "بلّش تحكي! — ballesh ti7ki! — Start talking! (to a man)"),
    CommonVerbEntry("to finish / to end (לסיים)", "خلّص", "khallas",
        note = "Finish something = khallas. It ended / it's over (no object) = خلص khilis: el-film khilis. خلص! khalas! = enough / that's it / done (Hebrew slang חלאס comes from it)",
        iPres = "بخلّص bakhalles", iPast = "خلّصت khallast", iFut = "رح اخلّص ra7 akhalles",
        mPres = "بتخلّص btkhalles", mPast = "خلّصت khallast", mImp = "خلّص khalles",
        fPres = "بتخلّصي btkhallsi", fPast = "خلّصتِ khallasti", fImp = "خلّصي khallsi",
        example = "خلّصت الشغل — khallast esh-shughl — I finished work\n" +
            "لمّا تخلّص، تعال — lamma tkhalles, ta3aal — When you finish, come (to a man)\n" +
            "الفيلم خلص — el-film khilis — The film is over"),
    CommonVerbEntry("to open", "فتح", "fata7",
        iPres = "بفتح bafta7", iPast = "فتحت fata7t", iFut = "رح افتح ra7 afta7",
        mPres = "بتفتح btifta7", mPast = "فتحت fata7t", mImp = "افتح ifta7",
        fPres = "بتفتحي btifta7i", fPast = "فتحتِ fata7ti", fImp = "افتحي ifta7i"),
    CommonVerbEntry("to close", "سكّر", "sakkar", note = "Colloquial; lit. \"locked / sealed\"",
        iPres = "بسكّر basakker", iPast = "سكّرت sakkart", iFut = "رح اسكّر ra7 asakker",
        mPres = "بتسكّر btsakker", mPast = "سكّرت sakkart", mImp = "سكّر sakker",
        fPres = "بتسكّري btsakkri", fPast = "سكّرتِ sakkarti", fImp = "سكّري sakkri"),
    CommonVerbEntry("to lock", "قفل", "2afal",
        note = "A lock = قفل 2ifl, key = مفتاح miftaa7. People also just say sakker el-baab bil-miftaa7 = lock the door (lit. close it with the key)",
        iPres = "بقفل ba2fil", iPast = "قفلت 2afalt", iFut = "رح اقفل ra7 a2fil",
        mPres = "بتقفل bti2fil", mPast = "قفلت 2afalt", mImp = "اقفل i2fil",
        fPres = "بتقفلي bti2fli", fPast = "قفلتِ 2afalti", fImp = "اقفلي i2fli"),
    CommonVerbEntry("to give back / to return (something)", "رجّع", "rajja3",
        note = "The doubled-middle form of rija3 (to come back) means to bring back, the same idea as Hebrew לחזור → להחזיר",
        iPres = "برجّع barajje3", iPast = "رجّعت rajja3t", iFut = "رح ارجّع ra7 arajje3",
        mPres = "بترجّع btrajje3", mPast = "رجّعت rajja3t", mImp = "رجّع rajje3",
        fPres = "بترجّعي btraj3i", fPast = "رجّعتِ rajja3ti", fImp = "رجّعي raj3i"),
    CommonVerbEntry("to try", "جرّب", "jarrab",
        note = "Also try on clothes and taste food. Try hard / attempt = حاول 7aawal",
        iPres = "بجرّب bajarreb", iPast = "جرّبت jarrabt", iFut = "رح اجرّب ra7 ajarreb",
        mPres = "بتجرّب btjarreb", mPast = "جرّبت jarrabt", mImp = "جرّب jarreb",
        fPres = "بتجرّبي btjarrbi", fPast = "جرّبتِ jarrabti", fImp = "جرّبي jarrbi"),
    CommonVerbEntry("to help", "ساعد", "saa3ad",
        note = "ممكن تساعدني؟ mumken tsaa3idni? = Can you help me?",
        iPres = "بساعد basaa3ed", iPast = "ساعدت saa3adt", iFut = "رح اساعد ra7 asaa3ed",
        mPres = "بتساعد btsaa3ed", mPast = "ساعدت saa3adt", mImp = "ساعد saa3ed",
        fPres = "بتساعدي btsaa3di", fPast = "ساعدتِ saa3adti", fImp = "ساعدي saa3di"),
    CommonVerbEntry("to look for / to search for (לחפש)", "دوّر على", "dawwar 3ala",
        note = "Always with على 3ala: dawwar 3aleih = he looked for him / it. In fast speech 3ala shortens to عَ 3a. MSA: بحث عن ba7ath 3an. Just \"to look\" is a different verb (see Senses)",
        iPres = "بدوّر badawwer", iPast = "دوّرت dawwart", iFut = "رح ادوّر ra7 adawwer",
        mPres = "بتدوّر bitdawwer", mPast = "دوّرت dawwart", mImp = "دوّر dawwer",
        fPres = "بتدوّري bitdawwri", fPast = "دوّرتِ dawwarti", fImp = "دوّري dawwri",
        example = "على شو بتدوّر؟ — 3ala shu bitdawwer? — What are you (m) looking for?\n" +
            "بدوّر على شقّة — badawwer 3ala sha22a — I'm looking for an apartment\n" +
            "دوّرت عليه بس ما لقيته — dawwart 3aleih bas ma la2eito — I looked for him but didn't find him"),
    CommonVerbEntry("to take", "أخد", "akhad",
        note = "Syrian/Lebanese imperative: khood / khédi",
        iPres = "باخد baakhod", iPast = "أخدت akhadt", iFut = "رح آخد ra7 aakhod",
        mPres = "بتاخد btaakhod", mPast = "أخدت akhadt", mImp = "خُد khud",
        fPres = "بتاخدي btaakhdi", fPast = "أخدتِ akhadti", fImp = "خُدي khudi"),
    CommonVerbEntry("to give", "عطى", "3ata",
        note = "\"Give me!\" = اعطيني a3tiini, or هات haat (f: هاتي haati)",
        iPres = "بعطي ba3ti", iPast = "عطيت 3ateet", iFut = "رح اعطي ra7 a3ti",
        mPres = "بتعطي bti3ti", mPast = "عطيت 3ateet", mImp = "اعطي a3ti",
        fPres = "بتعطي bti3ti (same as m)", fPast = "عطيتِ 3ateeti", fImp = "اعطي a3ti (same as m)"),
    CommonVerbEntry("to make", "عمل", "3imil",
        note = "Same verb as \"to do\". سوّى sawwa is also heard. Cook a meal = طبخ tabakh",
        iPres = "بعمل ba3mal", iPast = "عملت 3milt", iFut = "رح اعمل ra7 a3mal",
        mPres = "بتعمل bti3mal", mPast = "عملت 3milt", mImp = "اعمل i3mal",
        fPres = "بتعملي bti3mali", fPast = "عملتِ 3milti", fImp = "اعملي i3mali"),
    CommonVerbEntry("to do", "عمل", "3imil",
        note = "شو بتعمل؟ shu bti3mal? = What are you doing? / What do you do?",
        iPres = "بعمل ba3mal", iPast = "عملت 3milt", iFut = "رح اعمل ra7 a3mal",
        mPres = "بتعمل bti3mal", mPast = "عملت 3milt", mImp = "اعمل i3mal",
        fPres = "بتعملي bti3mali", fPast = "عملتِ 3milti", fImp = "اعملي i3mali"),
    CommonVerbEntry("to prepare", "جهّز", "jahhaz",
        note = "Get something ready. For food also حضّر 7addar",
        iPres = "بجهّز bajahhez", iPast = "جهّزت jahhazt", iFut = "رح اجهّز ra7 ajahhez",
        mPres = "بتجهّز btjahhez", mPast = "جهّزت jahhazt", mImp = "جهّز jahhez",
        fPres = "بتجهّزي btjahhzi", fPast = "جهّزتِ jahhazti", fImp = "جهّزي jahhzi"),
    CommonVerbEntry("to paint / to draw", "رسم", "rasam",
        note = "Paint a wall = دهن dahan",
        iPres = "برسم barsom", iPast = "رسمت rasamt", iFut = "رح ارسم ra7 arsom",
        mPres = "بترسم btirsom", mPast = "رسمت rasamt", mImp = "ارسم ursom",
        fPres = "بترسمي btirsmi", fPast = "رسمتِ rasamti", fImp = "ارسمي ursmi"),
    CommonVerbEntry("to read", "قرأ", "2ara", note = "qaf → glottal stop",
        iPres = "بقرا ba2ra", iPast = "قريت 2areet", iFut = "رح اقرا ra7 a2ra",
        mPres = "بتقرا bti2ra", mPast = "قريت 2areet", mImp = "اقرا i2ra",
        fPres = "بتقري bti2ri", fPast = "قريتِ 2areeti", fImp = "اقري i2ri"),
    CommonVerbEntry("to write", "كتب", "katab",
        iPres = "بكتب baktub", iPast = "كتبت katabt", iFut = "رح اكتب ra7 aktub",
        mPres = "بتكتب btuktub", mPast = "كتبت katabt", mImp = "اكتب uktub",
        fPres = "بتكتبي btuktbi", fPast = "كتبتِ katabti", fImp = "اكتبي uktbi"),
    CommonVerbEntry("to pick up / to lift", "شال", "shaal",
        note = "Lift / carry / take away. Pick up from the floor = لقط la2at. Pick someone up (by car) = مرّ على marr 3ala. Pick up the phone = ردّ ع التلفون radd 3at-talafoon",
        iPres = "بشيل bashiil", iPast = "شلت shilt", iFut = "رح اشيل ra7 ashiil",
        mPres = "بتشيل bitshiil", mPast = "شلت shilt", mImp = "شيل shiil",
        fPres = "بتشيلي bitshiili", fPast = "شلتِ shilti", fImp = "شيلي shiili"),
    CommonVerbEntry("to pick / to choose", "اختار", "ikhtaar",
        note = "Also نقّى na22a = to pick out (the best ones). Pick fruit / flowers = قطف 2ataf",
        iPres = "بختار bakhtaar", iPast = "اخترت ikhtart", iFut = "رح اختار ra7 akhtaar",
        mPres = "بتختار btikhtaar", mPast = "اخترت ikhtart", mImp = "اختار ikhtaar",
        fPres = "بتختاري btikhtaari", fPast = "اخترتِ ikhtarti", fImp = "اختاري ikhtaari"),
    CommonVerbEntry("to put", "حطّ", "7att",
        iPres = "بحطّ ba7ott", iPast = "حطّيت 7atteet", iFut = "رح احطّ ra7 a7ott",
        mPres = "بتحطّ bit7ott", mPast = "حطّيت 7atteet", mImp = "حطّ 7ott",
        fPres = "بتحطّي bit7otti", fPast = "حطّيتِ 7atteeti", fImp = "حطّي 7otti"),
    CommonVerbEntry("to send", "بعت", "ba3at",
        note = "Lebanese \"I sent\" often sounds like b3atet. ba3atlo = he sent him. Don't mix it up with بعت bi3t = I sold: in Arabic letters they look alike. MSA: أرسل arsal",
        iPres = "ببعت bab3at", iPast = "بعتت ba3att", iFut = "رح ابعت ra7 ab3at",
        mPres = "بتبعت btib3at", mPast = "بعتت ba3att", mImp = "ابعت ib3at",
        fPres = "بتبعتي btib3ati", fPast = "بعتتِ ba3atti", fImp = "ابعتي ib3ati"),
    CommonVerbEntry("to receive", "استلم", "istalam",
        note = "Receive a package, salary, keys. Receive a guest = استقبل ista2bal. \"I got a message\" = اجتني رسالة ijatni risaale",
        iPres = "بستلم bastalem", iPast = "استلمت istalamt", iFut = "رح استلم ra7 astalem",
        mPres = "بتستلم btistalem", mPast = "استلمت istalamt", mImp = "استلم istalem",
        fPres = "بتستلمي btistalmi", fPast = "استلمتِ istalamti", fImp = "استلمي istalmi"),
    CommonVerbEntry("to fix / to repair", "صلّح", "salla7",
        iPres = "بصلّح basalle7", iPast = "صلّحت salla7t", iFut = "رح اصلّح ra7 asalle7",
        mPres = "بتصلّح btsalle7", mPast = "صلّحت salla7t", mImp = "صلّح salle7",
        fPres = "بتصلّحي btsal7i", fPast = "صلّحتِ salla7ti", fImp = "صلّحي sal7i"),
    CommonVerbEntry("to change", "غيّر", "ghayyar",
        note = "Change clothes = غيّر أواعيه ghayyar awa3ii. Change money = صرّف sarraf. Something changed (by itself) = تغيّر tghayyar",
        iPres = "بغيّر baghayyer", iPast = "غيّرت ghayyart", iFut = "رح اغيّر ra7 aghayyer",
        mPres = "بتغيّر btghayyer", mPast = "غيّرت ghayyart", mImp = "غيّر ghayyer",
        fPres = "بتغيّري btghayyri", fPast = "غيّرتِ ghayyarti", fImp = "غيّري ghayyri"),
    CommonVerbEntry("to build", "بنى", "bana",
        note = "Building (n.) = بناية binaaye (an apartment building) or مبنى mabna",
        iPres = "ببني babni", iPast = "بنيت baneet", iFut = "رح ابني ra7 abni",
        mPres = "بتبني btibni", mPast = "بنيت baneet", mImp = "ابني ibni",
        fPres = "بتبني btibni (same as m)", fPast = "بنيتِ baneeti", fImp = "ابني ibni (same as m)",
        example = "بنوا بيت جديد — banu beit jdiid — They built a new house"),
    CommonVerbEntry("to destroy", "دمّر", "dammar",
        note = "Destroy completely (war, an earthquake, a life). For everyday \"ruin / break\" use kharrab (next entry)",
        iPres = "بدمّر badammer", iPast = "دمّرت dammart", iFut = "رح ادمّر ra7 adammer",
        mPres = "بتدمّر btdammer", mPast = "دمّرت dammart", mImp = "دمّر dammer",
        fPres = "بتدمّري btdammri", fPast = "دمّرتِ dammarti", fImp = "دمّري dammri",
        example = "الزلزال دمّر المدينة — ez-zilzaal dammar el-madiine — The earthquake destroyed the city"),
    CommonVerbEntry("to ruin / to break / to mess up", "خرّب", "kharrab",
        note = "The everyday word: break a device, ruin a plan, spoil the mood. Broken / out of order = خربان kharbaan (f kharbaane). Opposite: salla7 (fix)",
        iPres = "بخرّب bakharreb", iPast = "خرّبت kharrabt", iFut = "رح اخرّب ra7 akharreb",
        mPres = "بتخرّب btkharreb", mPast = "خرّبت kharrabt", mImp = "خرّب kharreb",
        fPres = "بتخرّبي btkharrbi", fPast = "خرّبتِ kharrabti", fImp = "خرّبي kharrbi",
        example = "خرّبت كل شي! — kharrabt kull shi! — I ruined everything!\n" +
            "التلفون خربان — et-talafoon kharbaan — The phone is broken"),
    CommonVerbEntry("to create", "خلق", "khala2",
        note = "Create from nothing (God created the world: alla khala2 ed-dinya); also \"create a problem\" (khala2 mushkile). Everyday \"make / create something\" is just 3imil; found / set up (a company) = أسّس assas",
        iPres = "بخلق bakhlo2", iPast = "خلقت khala2t", iFut = "رح اخلق ra7 akhlo2",
        mPres = "بتخلق btikhlo2", mPast = "خلقت khala2t", mImp = "— (rare)",
        fPres = "بتخلقي btikhlo2i", fPast = "خلقتِ khala2ti", fImp = "— (rare)",
        example = "أسّس شركة سنة ألفين — assas sharike sanet alfein — He founded a company in 2000"),
)

private val workStudyPlayVerbs = listOf(
    CommonVerbEntry("to work", "اشتغل", "ishtaghal",
        iPres = "بشتغل bashtghel", iPast = "اشتغلت ishtaghalt", iFut = "رح اشتغل ra7 ashtghel",
        mPres = "بتشتغل btishtghel", mPast = "اشتغلت ishtaghalt", mImp = "اشتغل ishtghel",
        fPres = "بتشتغلي btishtghli", fPast = "اشتغلتِ ishtaghalti", fImp = "اشتغلي ishtghli"),
    CommonVerbEntry("to practice", "تمرّن", "tmarran",
        note = "Practise / train / exercise (sport, instrument, a language: tmarran 3ala). تدرّب tdarrab = to train (for a job, a team)",
        iPres = "بتمرّن batmarran", iPast = "تمرّنت tmarrant", iFut = "رح اتمرّن ra7 atmarran",
        mPres = "بتتمرّن btitmarran", mPast = "تمرّنت tmarrant", mImp = "تمرّن tmarran",
        fPres = "بتتمرّني btitmarrani", fPast = "تمرّنتِ tmarranti", fImp = "تمرّني tmarrani"),
    CommonVerbEntry("to play (a game / sport)", "لعب", "li3ib",
        note = "Play a game or sport: li3ib football. Play an instrument is a different verb: عزف على 3azaf 3ala (next entry)",
        iPres = "بلعب bal3ab", iPast = "لعبت li3ibt", iFut = "رح العب ra7 al3ab",
        mPres = "بتلعب btil3ab", mPast = "لعبت li3ibt", mImp = "العب il3ab",
        fPres = "بتلعبي btil3abi", fPast = "لعبتِ li3ibti", fImp = "العبي il3abi"),
    CommonVerbEntry("to play (an instrument)", "عزف على", "3azaf 3ala",
        note = "3azaf 3al-3uud / 3al-piano = play the oud / the piano. In everyday Lebanese/Syrian speech you'll also hear دقّ على da22 3ala (lit. to strike / knock): bdi22 3al-piano = I play the piano",
        iPres = "بعزف ba3zif", iPast = "عزفت 3azaft", iFut = "رح اعزف ra7 a3zif",
        mPres = "بتعزف bti3zif", mPast = "عزفت 3azaft", mImp = "اعزف i3zif",
        fPres = "بتعزفي bti3zifi", fPast = "عزفتِ 3azafti", fImp = "اعزفي i3zifi",
        example = "بتعزف على شي آلة؟ — bti3zif 3ala shi aale? — Do you (m) play an instrument?\n" +
            "بعزف عالعود من صغري — ba3zif 3al-3uud min sughri — I've played the oud since I was little"),
    CommonVerbEntry("to study", "درس", "daras",
        iPres = "بدرس badrus", iPast = "درست darast", iFut = "رح ادرس ra7 adrus",
        mPres = "بتدرس btudrus", mPast = "درست darast", mImp = "ادرس udrus",
        fPres = "بتدرسي btudrsi", fPast = "درستِ darasti", fImp = "ادرسي udrsi"),
    CommonVerbEntry("to learn", "تعلّم", "t3allam",
        iPres = "بتعلّم bat3allam", iPast = "تعلّمت t3allamt", iFut = "رح اتعلّم ra7 at3allam",
        mPres = "بتتعلّم btit3allam", mPast = "تعلّمت t3allamt", mImp = "تعلّم t3allam",
        fPres = "بتتعلّمي btit3allami", fPast = "تعلّمتِ t3allamti", fImp = "تعلّمي t3allami"),
    CommonVerbEntry("to teach", "علّم", "3allam",
        iPres = "بعلّم ba3allem", iPast = "علّمت 3allamt", iFut = "رح اعلّم ra7 a3allem",
        mPres = "بتعلّم bt3allem", mPast = "علّمت 3allamt", mImp = "علّم 3allem",
        fPres = "بتعلّمي bt3allmi", fPast = "علّمتِ 3allamti", fImp = "علّمي 3allmi"),
)

private class CVSection(
    val key: String,
    val title: String,
    val intro: List<String> = emptyList(),
    val verbs: List<CommonVerbEntry> = emptyList(),
)

private val cvSections = listOf(
    CVSection("how", "How The Verbs Are Listed", intro = listOf(
        "Each verb is listed in the past tense, 3rd person masculine singular (\"he did\"), the standard Arabic dictionary form. Below it are the forms for I, you (m) and you (f).",
        "• \"I\" has the same form for a man and a woman in Arabic, so it gets a single line: present, past and future.",
        "• Future = رح ra7 + the present without b-.",
        "• Forms shown are Palestinian. Syrian/Lebanese often say bi- for \"I\" (ana bishrab instead of bashrab); bigger differences are given in the note.",
        "• Past tense in Lebanon: a short helping e often breaks the consonants at the end, so akalt sounds like akal(e)t and shribt like shrebet. The spelling doesn't change.",
        "• For to be, to have, to want, can and to go explained in depth, see Learning → Verbs And Tenses → Special Verbs Worth Mentioning.",
    )),
    CVSection("to_be", "To Be", verbs = toBeVerbs),
    CVSection("have_want", "Have and Want", intro = listOf(
        "\"To have\" and \"to want\" are not real verbs in spoken Arabic. They are pseudo-verbs: a little word plus the possessive ending you already know from 3indi / beiti (-i me, -ak you m, -ik you f).",
        "• No b- in the present, no past endings, no imperative.",
        "• Past = كان kaan + the form (kaan 3indi = I had). Future = رح يكون ra7 ykuun + the form.",
        "• Negation with ما ma: ma 3indi = I don't have, ma biddi = I don't want.",
    ), verbs = haveWantVerbs),
    CVSection("can_decide", "Can, Decide and Agree", verbs = canDecideVerbs),
    CVSection("movement", "Movement", verbs = movementVerbs),
    CVSection("travel", "Travel", verbs = travelVerbs),
    CVSection("communication", "Communication", verbs = communicationVerbs),
    CVSection("senses", "Senses", verbs = sensesVerbs),
    CVSection("mind", "Mind", verbs = mindVerbs),
    CVSection("feelings", "Feelings", verbs = feelingsVerbs),
    CVSection("daily_life", "Daily Life", verbs = dailyLifeVerbs),
    CVSection("shopping", "Shopping, Money and Renting", verbs = shoppingVerbs),
    CVSection("actions", "Actions & Tasks", verbs = actionVerbs),
    CVSection("tech", "Tech & Checking", verbs = techCheckingVerbs),
    CVSection("work_study_play", "Work, Study & Play", verbs = workStudyPlayVerbs),
)

/** (route suffix, screen title) for every Common Verbs section; MainActivity builds the routes from this. */
val commonVerbSections: List<Pair<String, String>> = cvSections.map { it.key to it.title }

@Composable
fun CommonVerbsScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 32.dp, vertical = 24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        cvSections.chunked(2).forEach { row ->
            Row(
                modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                row.forEach { s ->
                    Button(
                        onClick = { navController.navigate("common_verbs_${s.key}") },
                        modifier = Modifier.weight(1f)
                    ) { Text(s.title, textAlign = TextAlign.Center) }
                }
                if (row.size == 1) Spacer(modifier = Modifier.weight(1f))
            }
        }
    }
}

@Composable
fun CommonVerbsSectionScreen(key: String) {
    val section = cvSections.firstOrNull { it.key == key } ?: return
    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        CVSectionHeader(section.title)
        section.intro.forEach { CVBodyText(it) }
        if (section.intro.isNotEmpty() && section.verbs.isNotEmpty()) Spacer(modifier = Modifier.height(8.dp))
        section.verbs.forEach { CVVerbCard(it) }
        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
private fun CVVerbCard(v: CommonVerbEntry) {
    Column(modifier = Modifier.padding(bottom = 12.dp)) {
        Text(
            text = fixArabizi("${v.en} — ${v.ar} — ${v.tr}"),
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(vertical = 2.dp)
        )
        v.note?.let {
            Text(
                text = fixArabizi("  ($it)"),
                style = MaterialTheme.typography.bodySmall,
                fontStyle = FontStyle.Italic
            )
        }
        CVFormLine("I", listOf("present" to v.iPres, "past" to v.iPast, "future" to v.iFut))
        CVFormLine("you (m)", listOf("present" to v.mPres, "past" to v.mPast, "imperative" to v.mImp))
        CVFormLine("you (f)", listOf("present" to v.fPres, "past" to v.fPast, "imperative" to v.fImp))
        v.example?.let { ex ->
            Text(
                text = "  Examples:",
                style = MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(top = 4.dp)
            )
            ex.split("\n").forEach { line ->
                Text(text = fixArabizi("    • $line"), style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}

@Composable
private fun CVFormLine(person: String, forms: List<Pair<String, String>>) {
    Text(
        text = buildAnnotatedString {
            append("  ")
            withStyle(SpanStyle(fontWeight = FontWeight.SemiBold)) { append("$person: ") }
            forms.forEachIndexed { i, (label, form) ->
                if (i > 0) append(" · ")
                append("$label ")
                append(fixArabizi(form))
            }
        },
        style = MaterialTheme.typography.bodySmall,
        modifier = Modifier.padding(vertical = 1.dp)
    )
}

@Composable
private fun CVSectionHeader(text: String) {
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
private fun CVBodyText(text: String) {
    Text(
        text = richText(boldHeadwordLine(text)),
        style = MaterialTheme.typography.bodyMedium,
        modifier = Modifier.padding(vertical = 2.dp)
    )
}
