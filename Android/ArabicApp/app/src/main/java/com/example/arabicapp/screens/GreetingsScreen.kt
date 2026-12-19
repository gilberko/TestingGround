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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun GreetingsScreen() {
    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        GrSectionHeader("Terms of Address — يا (ya) and Endearments")
        GrBodyText("يا — ya — vocative particle (\"O\" / \"hey\")")
        GrBodyText("  Used before a name or description when addressing someone directly.")
        GrBodyText("  يا سارة (ya Sara) = \"Hey Sara!\"")
        Spacer(modifier = Modifier.height(8.dp))
        GrBodyText("يا جميل — ya jamil — \"hey handsome / hey beautiful\" (said to a man)")
        GrBodyText("يا جميلة — ya jamile — same, said to a woman")
        GrBodyText("  جميل (jamil) = beautiful, handsome.  يا جميل is a warm, affectionate greeting.")
        Spacer(modifier = Modifier.height(8.dp))
        GrBodyText("حبيبي — 7abibi — \"my love / my dear\" (said to a man or close friend)")
        GrBodyText("حبيبتي — 7abibti — same, said to a woman")
        GrBodyText("  Extremely common in Levantine Arabic — used between friends, family, even strangers in a warm context.")
        Spacer(modifier = Modifier.height(8.dp))
        GrBodyText("يا حبيبي — ya 7abibi — \"oh my dear\" — adds warmth or emphasis")
        Spacer(modifier = Modifier.height(8.dp))
        GrBodyText("How ya works: it goes right before a name, a title or a noun, and that word takes NO il-: **يا ولد — ya walad** (hey boy), not ya il-walad. Like the Hebrew vocative, it's how you call or address someone directly. Most of the titles below are family words used for people who aren't family — it sounds warm and respectful.")

        Spacer(modifier = Modifier.height(12.dp))
        GrBodyText("**Formal and Respectful**")
        GrBodyText("**سيّداتي سادتي — sayyidaati saadati** (also **سيّداتي وسادتي — sayyidaati w-saadati**) — ladies and gentlemen. Formal Arabic (MSA): speeches, TV, announcements.")
        GrBodyText("  Singular, also formal: **سيّدي — sayyidi** — sir  ·  **سيّدتي — sayyidti** — madam (lit. \"my master / my lady\")")
        GrBodyText("  In everyday speech people don't say ya sayyidi. A polite stranger is addressed like this:")
        GrBodyText("  **يا أستاذ — ya 2ustaaz** (Leb **ya estaaz**) — to a man: sir (lit. \"teacher\"; for a man who looks like an office / white-collar worker). To a waiter or a workman, men often say **يا معلّم — ya m3allem** (casual, man to man).")
        GrBodyText("  **يا مدام — ya madaam** — to a (married-looking) woman: madam  ·  **يا آنسة — ya aanse** — to a young unmarried woman: miss  ·  **يا ستّ — ya sitt** — lady (traditional; not confirmed by a source)")
        GrBodyText("  **يا أخي الكريم — ya akhi el-kariim** / **الأخ الكريم — el-akh el-kariim** — \"(my) honourable brother\": a formal-polite way to address a man you don't know — probably what you heard. I didn't find a source describing it, but karim (generous, noble) is the usual polite adjective in such titles.")
        GrBodyText("  e.g. **law samaHt ya 2ustaaz**, wein el-ma7atta? — Excuse me, sir, where's the station?")

        Spacer(modifier = Modifier.height(12.dp))
        GrBodyText("**To Older People**")
        GrBodyText("  **يا عمّو — ya 3ammo** / **يا عمّي — ya 3ammi** — to an older man, even a stranger (a shopkeeper, a neighbour, a taxi driver); lit. \"uncle\". Also **3amm + name**: 3amm Hasan.")
        GrBodyText("  **يا خالة — ya khaale** / **يا خالتو — ya khaalto** — to an older woman you don't know; lit. \"aunt\" (mother's sister).")
        GrBodyText("  **يا حاجّ — ya 7ajj** / **يا حاجّة — ya 7ajje** — to a respected elderly man / woman (lit. someone who made the pilgrimage, but used for any older person — only for people who are clearly older, roughly 50+, or it sounds rude).")
        GrBodyText("  To your own grandparents: **يا سيدو — ya sido** / **يا جدّو — ya jiddo** (grandpa) · **يا تيتا — ya teta** / **يا ستّي — ya sitti** (grandma).")
        GrBodyText("  e.g. **tfaDDal ya 7ajje**, u23odi hoon — Please, ma'am, sit here (offering your seat).")

        Spacer(modifier = Modifier.height(12.dp))
        GrBodyText("**To Friends, Peers and Young People**")
        GrBodyText("  **يا زلمة — ya zalame** — \"man!\" / \"dude!\" — very common, casual, between men; often surprise or disbelief: **la2 ya zalame!** — no way, man!  ·  **shu ya zalame**, wein kunt? — hey man, where were you?")
        GrBodyText("  **يا شباب — ya shabaab** — guys (to a group of young men, or a mixed group)  ·  **يا صبايا — ya Sabaaya** — girls (to young women)")
        GrBodyText("  **يا جماعة — ya jamaa3a** — everyone / folks (any group): **yalla ya jamaa3a!** — come on, everyone!")
        GrBodyText("  **يا أخي — ya akhi** / **يا خيّي — ya khayyi** (Lebanese/Syrian) — bro (to a man)  ·  **يا أختي — ya ukhti** — sis (to a woman)")
        GrBodyText("  **يا حبيبي — ya 7abiibi** / **يا حبيبتي — ya 7abiibti** — my dear (friends, family, often to strangers too)")

        Spacer(modifier = Modifier.height(12.dp))
        GrBodyText("**From Older People to Younger Ones**")
        GrBodyText("  **يا ابني — ya ibni** — my son  ·  **يا بنتي — ya binti** — my daughter — an older person to any young person, not only their own child.")
        GrBodyText("  Reverse address: parents call the child by their OWN title — a mother says **ya mama** to her son, a father says **ya baba** to his daughter. It means \"my dear\", not \"mother\" or \"father\". Grandparents and uncles are also reported to do it (**ya sido**, **ya 3ammo**), but that is less documented.")
        GrBodyText("  e.g. **ta3a la-hoon ya sido** — come here, sweetie (grandpa to a grandchild).")

        GrSectionHeader("Festive and Special Occasion Greetings")
        GrBodyText("سنة حلوة يا جميل — sana 7ilwe ya jamil — Happy New Year, beautiful one")
        GrBodyText("  سنة (sana) = year, حلوة (7ilwe) = sweet/nice, يا جميل = hey beautiful")
        GrBodyText("  (Said to men; يا جميلة (ya jamile) to women.  Some also say سنة حلوة يا جماعة (sane 7ilwe ya jama3a) to a group.)")
        Spacer(modifier = Modifier.height(8.dp))
        GrBodyText("عيد مبارك — 3eid mubarak — Blessed holiday / Happy Eid")
        GrBodyText("  Said for both Eid al-Fitr (end of Ramadan) and Eid al-Adha.")
        GrBodyText("  Response: الله يبارك فيك (Allah yibarak fik = May God bless you)")
        Spacer(modifier = Modifier.height(8.dp))
        GrBodyText("رمضان كريم — Ramadan karim — Generous Ramadan (Happy Ramadan)")
        GrBodyText("مبروك — mabruuk — Congratulations!")
        GrBodyText("  As \"congratulations\" it doesn't change: you say mabruuk to a man, a woman or a group. The person goes in an ending: مبروك عليك — mabruuk 3aleik (to a man) / 3aleiki, Leb. 3alayke (to a woman) / 3aleikon (to a group). Stronger: ألف مبروك — alf mabruuk — a thousand congratulations.")
        GrBodyText("  For a thing: mabruuk el-beit! — congrats on the house · mabruuk es-sayyaara! — congrats on the car.")
        GrBodyText("  Response: الله يبارك فيك — Allah ybaarik fiik (to a man) / fiiki, Leb. fiike (to a woman)")
        Spacer(modifier = Modifier.height(8.dp))
        GrBodyText("مبروكة — mabruuke — blessed / lucky (f)")
        GrBodyText("  This is the feminine of mabruuk as an ADJECTIVE (\"blessed\"), not a different way to congratulate a woman. e.g. هي بنت مبروكة — hiyye bint mabruuke — she's a blessed / good-hearted girl; إيدها مبروكة — iida mabruuke — she has a lucky (blessed) hand.")
        GrBodyText("  Some speakers also make it agree with a feminine thing — es-sayyaara mabruuke — but plain mabruuk is the safe, normal congratulation (commonly heard; not confirmed by a dictionary source).")

        GrSectionHeader("Protecting From the Evil Eye — smallah")
        GrBodyText("Praise in the Levant often comes with a short blessing so the compliment won't \"bring the eye\" (العين — el-3ein, the evil eye = envy).")
        Spacer(modifier = Modifier.height(8.dp))
        GrBodyText("اسم الله — smallah (ism Allah) — \"God's name (be on him / her)\"")
        GrBodyText("  A Lebanese / Levantine contraction of ism Allah (the name of God). Said when praising someone — especially a baby or a child — so the praise is protected from the evil eye: smallah, shu 7ilu! — smallah, how cute he is!")
        GrBodyText("  Fuller: اسم الله عليه — smallah 3alei(h) (on him) / 3aleiha (on her) / 3aleik (on you m) / 3aleiki (on you f).")
        GrBodyText("  Also said when a child falls or gets a fright — like \"God protect you!\" (commonly heard).")
        Spacer(modifier = Modifier.height(8.dp))
        GrBodyText("ما شاء الله — ma shaa2 allah — \"what God has willed\"")
        GrBodyText("  The same idea, more widespread in the whole Arab world. In the Levant both are heard; smallah sounds more homey and is the typical word for babies.")
        Spacer(modifier = Modifier.height(8.dp))
        GrBodyText("الله يبعد عنه ضربة العين — Allah yib3ed 3anno Darbet el-3ein — may God keep the evil eye away from him")
        GrBodyText("  This is most likely the phrase you heard (\"yeb3ed 3anno id-Darbe\"): يبعد yib3ed = keep far away, عنه 3anno = from him (3anha = from her), and ضربة Darbe / Darbet = a blow, a strike — ضربة عين Darbet 3ein = being \"struck\" by the evil eye. So: \"may it be protected\" is a good translation.")
        GrBodyText("  Commonly heard; the exact wording varies by family and region and we couldn't confirm it in a dictionary source.")
        Spacer(modifier = Modifier.height(8.dp))
        GrBodyText("بعيد الشرّ — b3iid esh-sharr — \"far be the evil\" / God forbid")
        GrBodyText("  Said right after someone mentions something bad that might happen to a person: \"what if he gets sick?\" → b3iid esh-sharr! Also: b3iid esh-sharr 3annak (m) / 3annik (f).")

        GrSectionHeader("Morning Greetings")
        GrBodyText("صباح الخير — saba7 el khir — Good morning  (literally: morning of goodness)")
        GrBodyText("  Response: صباح النور (saba7 el nur = morning of light)")
        Spacer(modifier = Modifier.height(8.dp))
        GrBodyText("صباح النور — saba7 el nur — Response to good morning  (morning of light)")
        GrBodyText("  You can also respond: صباح الورد (saba7 el ward = morning of roses) — very warm")

        GrSectionHeader("Evening and Night Greetings")
        GrBodyText("مساء الخير — masa el khir — Good evening  (evening of goodness)")
        GrBodyText("  Response: مساء النور (masa el nur = evening of light)")
        Spacer(modifier = Modifier.height(8.dp))
        GrBodyText("مساء النور — masa el nur — Response to good evening")
        Spacer(modifier = Modifier.height(8.dp))
        GrBodyText("تصبح على خير — tisba7 3ala kheir — Good night  (m / f forms and replies: see Everyday Courtesy below)")

        GrSectionHeader("General Greetings")
        GrBodyText("أهلاً — ahlan — Hi / Welcome")
        GrBodyText("أهلاً وسهلاً — ahlan w-sahlan — Welcome! (fuller form; reply: see Everyday Courtesy below)")
        GrBodyText("هلا — hala — Hi (informal, very common in Levantine)")
        GrBodyText("مرحبا — mar7aba — Hello")
        GrBodyText("  Response: مرحبتين (mar7abtein = double welcome)")
        Spacer(modifier = Modifier.height(8.dp))
        GrBodyText("كيفك — kifak — How are you? (to a man)")
        GrBodyText("كيفك — kifik — How are you? (to a woman)")

        GrSectionHeader("Everyday Courtesy — Greetings and Their Replies")
        GrBodyText("Most of these are call-and-response: a fixed phrase gets a fixed reply. \"to a man\" ends in -ak; \"to a woman\" ends in -ik (Palestinian) or -ek / -e (Lebanese) — both are shown where they differ.")
        Spacer(modifier = Modifier.height(8.dp))

        GrBodyText("نشكر الله — nushkur allah — Thank God  (lit. \"we thank God\")")
        GrBodyText("  When: as an answer to kifak? / shu akhbarak? — \"good, thank God\". Same for a man or a woman (\"we\" doesn't change).")
        GrBodyText("  Note: means almost the same as el-7amdilla, which is more common overall; nushkur allah is commonly heard in Lebanon and Palestine, and many Christian speakers prefer it.")
        Spacer(modifier = Modifier.height(8.dp))

        GrBodyText("أهلا وسهلا — ahla w sahla / ahlan w sahlan — Welcome!")
        GrBodyText("  When: said by the host or shopkeeper when someone arrives — at the door, in a shop, at a table. Same to a man or a woman.")
        GrBodyText("  Reply: أهلا فيك — ahla fiik (to a man) / ahla fiiki, Leb. ahla fike (to a woman) — lit. \"welcome in you\" = welcome to you too")
        GrBodyText("  To a group: ahla fiikon.")
        Spacer(modifier = Modifier.height(8.dp))

        GrBodyText("السلام عليكم — salaamu 3aleikum — Peace be upon you")
        GrBodyText("  When: when entering a place or joining people — a room, a shop, a group. Same to a man, a woman, or a group (3aleikum is plural / respectful).")
        GrBodyText("  Reply: وعليكم السلام — wa 3aleikum es-salaam — and upon you be peace")
        GrBodyText("  Note: a religious-flavored greeting, used mostly by Muslims; Christians more often say mar7aba or ahlan — but everyone understands it and answers it.")
        Spacer(modifier = Modifier.height(8.dp))

        GrBodyText("يعطيك العافية — ya3tiik el-3aafye (to a man) / ya3tiiki, Leb. ya3tike / ta3tike el-3aafye (to a woman) — lit. \"may [God] give you strength / health\"")
        GrBodyText("  Fuller: الله يعطيك العافية — Allah ya3tiik el-3aafye. To a group: ya3tiikon el-3aafye.")
        GrBodyText("  When: (1) to someone working or tired — acknowledging their effort: a builder, a waiter, a cleaner, a friend cooking.")
        GrBodyText("  (2) Yes — also as a greeting when you walk into a shop or office or approach a worker, and as a polite opener before asking something. Some also say it when leaving after being served.")
        GrBodyText("  Reply: الله يعافيك — Allah y3aafiik (to a man) / Allah y3aafiiki, Leb. y3afike (to a woman) — \"and may God give you health\"")
        Spacer(modifier = Modifier.height(8.dp))

        GrBodyText("تصبح على خير — tisba7 3ala kheir (to a man) / تصبحي على خير — tisba7i, Leb. tosba7e 3ala kheir (to a woman) — Good night")
        GrBodyText("  Lit. \"may you wake up to goodness\". To a group: tisb7u 3ala kheir.")
        GrBodyText("  When: at bedtime, or when parting late in the evening / at night.")
        GrBodyText("  Reply: وانت من أهله — w inta min ahlo (to a man) / w inti min ahlo (to a woman) — \"and you are of its people\" = you too — the classic reply")
        GrBodyText("  Also heard: w inta / w inti b-kheir (\"and you in goodness\"), or simply saying tisba7 3ala kheir back.")
        Spacer(modifier = Modifier.height(8.dp))

        GrBodyText("الحمدلله على السلامة — el-7amdilla 3a-s-salaame — Thank God for your safety")
        GrBodyText("  When: to someone who came back from a trip or a long journey, got out of hospital or recovered from an illness, or came through an accident or a scare. Same to a man or a woman.")
        GrBodyText("  Reply: الله يسلمك — Allah ysallmak (to a man) / Allah ysallmik, Leb. ysalmek (to a woman) — may God keep you safe")
        Spacer(modifier = Modifier.height(8.dp))

        GrBodyText("شو أخبارك — shu akhbaarak (to a man) / shu akhbaarik, Leb. akhbarek (to a woman) — What's new? (lit. \"what's your news\")")
        GrBodyText("  When: a casual \"how are you / what's up\", especially with someone you haven't seen for a while.")
        GrBodyText("  Replies: تمام — tamaam / الحمدلله — el-7amdilla / أنا منيح — ana mni7 (m), ana mni7a (f)")
        GrBodyText("  ما في شي جديد — ma fi shi jdiid — nothing new")
        GrBodyText("  And yes — without ma: في شي جديد — fi shi jdiid — there's something new; as a question, fi shi jdiid? = anything new?")
        Spacer(modifier = Modifier.height(8.dp))

        GrBodyText("كيف صحتك — kiif sa77tak (to a man) / kiif sa77tik, Leb. sa77tek (to a woman) — How is your health?")
        GrBodyText("  When: to older people, to someone who was sick, or as a warmer, more caring \"how are you\".")
        GrBodyText("  Reply: الحمدلله — el-7amdilla / منيحة — mnii7a (my health is good) / Allah ysallmak (m) / ysallmik (f) — thanks for caring")
        Spacer(modifier = Modifier.height(8.dp))

        GrBodyText("على راسي — 3ala raasi — Gladly! / At your service!  (lit. \"on my head\")")
        GrBodyText("  When: the answer to a request or a favor you're asked for: \"can you bring me…?\" → \"3ala raasi!\" = with pleasure, consider it done. Same for a man or a woman (it's about \"my\" head).")
        GrBodyText("  Full form: على راسي وعيني — 3ala raasi w 3eini — \"on my head and my eye\" (even warmer). Lebanese often sound it as 3a raase w 3eine.")
        GrBodyText("  Also heard: على عيني — 3ala 3eini — \"on my eye\", and من عيوني — min 3yuuni — \"from my eyes\" = gladly (both affectionate).")
        GrBodyText("  The order can flip: على عيني وراسي — 3ala 3eini w raasi — same meaning. (Lebanese also shorten 3ala to 3a: 3a 3eine w 3a raase.)")
        GrBodyText("  Note: warm and respectful, often said to elders, guests or customers. Save it for real requests; for every tiny thing it loses its charm.")
        Spacer(modifier = Modifier.height(8.dp))

        GrBodyText("شكرا — shukran — Thank you  (same to a man or a woman; Lebanese also say merci)")
        GrBodyText("  Replies, and when to use each:")
        GrBodyText("  تكرم — tikram (to a man) / tikrami, Leb. tikrame (to a woman) — the warm, most typical Levantine \"you're welcome\" (lit. \"be honored\" / for you, anything)")
        GrBodyText("  عفوا — 3afwan / العفو — el-3afu — neutral, pan-Arab, a bit more formal; more common in Palestine and Syria than in Lebanon")
        GrBodyText("  ولو — walaw — \"come on, of course!\" — no need to thank me; between friends and family when the favor was natural. Very Lebanese.")
        GrBodyText("  أهلا وسهلا — ahla w sahla — \"you're welcome here\" — typical from a shopkeeper or host")
        GrBodyText("  أكيد — akiid — \"sure / of course\" — heard casually, but not a standard reply to thanks; tikram or walaw sound more natural")
        Spacer(modifier = Modifier.height(8.dp))

        GrBodyText("يسلمو إيديك — yislamu ideik (to a man) / yislamu ideiki (to a woman) — lit. \"may your hands be safe\"")
        GrBodyText("  Lebanese often sound it as yeslamo idak / idake. Short form: يسلمو — yislamu.")
        GrBodyText("  When: when someone brings or serves you food or a drink, cooked for you, or made or fixed something with their hands — thanking their handiwork.")
        GrBodyText("  Reply: وإيديك — w ideik (to a man) / w ideiki (to a woman) — \"and your hands\"; also Allah ysallmak / ysallmik, or صحتين — sa77tein (\"bon appétit\") if you're eating")
        Spacer(modifier = Modifier.height(8.dp))

        GrBodyText("بخاطرك — bkhaaTrak (to a man) / bkhaaTrik, Leb. bkhaaTrek (to a woman) / bkhaaTerkon (to a group) — Bye  (lit. \"with your leave / permission\")")
        GrBodyText("  When: said by the person LEAVING — e.g. when leaving someone's house or a shop.")
        GrBodyText("  Reply (from the person staying): مع السلامة — ma3 es-salaame, or الله معك — Allah ma3ak (m) / Allah ma3ik (f)")
        Spacer(modifier = Modifier.height(8.dp))

        GrBodyText("مع السلامة — ma3 es-salaame — Goodbye  (lit. \"go with safety\")")
        GrBodyText("  When: said by the person STAYING to the one who is leaving. Same to a man or a woman.")
        GrBodyText("  Reply: الله يسلمك — Allah ysallmak → to a MAN")
        GrBodyText("  الله يسلمك — Allah ysallmik, Leb. Allah ysalmek → to a WOMAN")
        GrBodyText("  الله يسلمكم — Allah ysallimkon → to a group")
        Spacer(modifier = Modifier.height(4.dp))
        GrBodyText("  Typical exit from a house:")
        GrBodyText("    Guest: bkhaaTrak!   Host: ma3 es-salaame / Allah ma3ak.   Guest: Allah ysallmak.")
        Spacer(modifier = Modifier.height(8.dp))

        GrBodyText("بشوفك قريبا — bshuufak (to a man) / bshuufik, Leb. bshuufek (to a woman) 2ariiban — See you soon")
        GrBodyText("  Also: منشوفك — mnshuufak — \"we'll see you\" (Lebanese / Syrian).")
        GrBodyText("  Reply: إن شاء الله — inshalla / w ana kamaan — me too")

        GrSectionHeader("Meeting Someone — Nice to Meet You")
        GrBodyText("تشرّفنا — tsharrafna — Nice to meet you  (lit. \"we've been honored\"; the same to a man or a woman)")
        GrBodyText("تشرّفنا بمعرفتك — tsharrafna bi-ma3riftak — Pleased to make your acquaintance (to a man)")
        GrBodyText("  To a woman: tsharrafna bi-ma3riftik.  Lebanese sound: tsharrafna b-ma3reftak (m) / b-ma3reftek (f).  To a group: bi-ma3rifitkon.")
        GrBodyText("  Formal / MSA: تشرّفت بمعرفتك — tasharraft bi-ma3rifatak — I'm honored to meet you.")
        GrBodyText("  Replies: أنا بالأكتر — ana bil-aktar — \"me more\" (= the pleasure is mine);  نحنا بالأكتر — ni7na bil-aktar (Leb) / i7na bil-aktar (Pal) — \"us more\"")
        GrBodyText("  Also: تشرّفنا فيك — tsharrafna fiik (to m) / fiiki (to f) — nice to meet you too.  Heard: الشرف إلي — esh-sharaf ili — the honor is mine (not confirmed by a source).")
        GrBodyText("  e.g. A: ana Gil, w inti? — B: ana Rana. — A: tsharrafna! — B: ana bil-aktar.")
        GrBodyText("  Note: say it after hearing someone's name, or when saying goodbye after a first meeting (tsharrafna, ma3 es-salame).")

        GrSectionHeader("Saying Goodbye")
        GrBodyText("Goodbye / Bye — مع السلامة — ma3 es-salame  (lit: with safety; who says it and the reply: see Everyday Courtesy above)")
        GrBodyText("  Casual: يلا باي — yalla bye  (very common in everyday speech)")
        GrBodyText("See you — بشوفك — bshufak (to a man) / bshufik, Leb. bshufek (to a woman)")
        GrBodyText("  Also: يلا — yalla — casual farewell / let's go")

        GrSectionHeader("Asking How Someone Is")
        GrBodyText("كيفك — kifak / kifik — How are you? (m/f)")
        GrBodyText("كيف حالك — kif 7alak / kif 7alik — How are you? (m/f, slightly more formal)")
        GrBodyText("كيف تحس — kif tu7iss — How do you feel?")
        Spacer(modifier = Modifier.height(8.dp))
        GrBodyText("منيح — mni7 — I'm fine / good (m)")
        GrBodyText("منيحة — mni7a — I'm fine (f)")
        GrBodyText("أنا منيح — ana mni7 — I'm good / I'm fine (m)")
        GrBodyText("أنا منيحة — ana mni7a — I'm good / I'm fine (f)")
        GrBodyText("تمام — tamaam — Fine / OK  (as an answer to \"how are you?\" it means \"I'm well\")")
        GrBodyText("أنا تمام — ana tamaam — I'm fine  (same for men and women — tamaam doesn't change)")
        GrBodyText("أنا بخير — ana b-kheir — I'm well  (same for men and women; shared Levantine)")
        GrBodyText("الحمد لله — el 7amdu lillah — Praise God / I'm fine, thank God")
        GrBodyText("  In everyday speech it's said el-7amdilla / il-7amdilla (الحمدلله) — this is the \"alhamdellah\" you hear.")
        GrBodyText("  (The most common response to \"how are you?\" — said regardless of how you actually feel)")
        GrBodyText("نشكر الله — nushkur allah — Thank God  (lit. \"we thank God\"; very common, same for men and women)")
        GrBodyText("  e.g. منيح، نشكر الله — mnii7, nushkur allah — Good, thank God.")
        GrBodyText("  el-7amdilla and nushkur allah mean almost the same; el-7amdilla (\"praise be to God\") is the more common of the two.")
        GrBodyText("شكراً على السؤال — shukran 3ala is-su2aal — Thanks for asking")
        Spacer(modifier = Modifier.height(8.dp))
        GrBodyText("مش كتير منيح — mish ktir mni7 — Not too good")
        GrBodyText("تعبان — ta3ban — I'm tired / I don't feel well (m)")
        GrBodyText("تعبانة — ta3bane — I don't feel well (f)")
        GrBodyText("مش بخير — mish b-khir — Not well")

        GrSectionHeader("Polite Expressions")
        GrBodyText("لو سمحت — law sama7t — Please / Excuse me (to a man)")
        GrBodyText("لو سمحتي — law sama7ti — Please / Excuse me (to a woman)")
        Spacer(modifier = Modifier.height(8.dp))
        GrBodyText("تفضّل — tfaDDal (to a man) / تفضّلي — tfaDDali, Leb. tfaDDale (to a woman) / تفضّلوا — tfaDDalu (to a group) — Please / Here you go / Go ahead")
        GrBodyText("  Yes, it's conjugated, and you should do it: it's the command form of the verb tfaDDal (\"be so kind / do (me) the honour\"), so it changes like any command — -i for a woman, -u for a group. tfaDDalu is also the polite way to address a family or guests.")
        GrBodyText("  When: handing something over (here you go) · inviting someone in or to sit (tfaDDal, fuut! / tfaDDal u23od) · letting someone go first (after you) · offering food (tfaDDalu, kulu!) · answering when called, or at a counter: tfaDDal? = yes? / how can I help?")
        GrBodyText("  e.g. tfaDDali ya 7ajje, u23odi hoon — please, ma'am, sit here.  ·  tfaDDalu ma3na! — please join us (to eat)!")
        GrBodyText("  Reply: shukran / yislamu (if you're handed food). Declining an invitation to eat: sa77tein (enjoy) or daayme (Leb, \"may it always be so\").")
        GrBodyText("  Formal Arabic has it too (tafaDDal). Hebrew: like בבקשה when handing something over, or תתכבד / תתכבדי.")
        Spacer(modifier = Modifier.height(8.dp))
        GrBodyText("عفواً — 3afwan — You're welcome / Pardon me / Excuse me")
        GrBodyText("  In Lebanese it often sounds like \"3afoun\" or \"3afwen\" — the same word عفواً. Uses: reply to shukran (you're welcome), \"excuse me\" to get past someone, and \"pardon?\" when you didn't hear. (The exact Lebanese vowel is not confirmed by a source.)")
        GrBodyText("  e.g. shukran! — 3afwan. — Thanks! — You're welcome.  ·  3afwan, shu 2ulet? — Pardon, what did you say?")
        GrBodyText("آسف — asif — Sorry (m)")
        GrBodyText("آسفة — asife — Sorry (f)")
        GrBodyText("مش مشكلة — mish mushkile — No worries / No problem")

        GrSectionHeader("When Someone Sneezes")
        GrBodyText("صحّة — Sa77a — Bless you!  (lit. health; the everyday, non-religious reply)")
        GrBodyText("يرحمكم الله — yar7amkom Allah — Bless you  (lit. may God have mercy on you; Pal. yir7amkum Allah, Leb. yer7amkon Alla)")
        GrBodyText("  To one man also: يرحمك الله — yar7amak Allah;  to a woman: yar7amik Allah. The plural -kom is polite and is used for one person too.")
        GrBodyText("  The full exchange: the sneezer says الحمد لله — el-7amdilla;  the other person says yar7amkom Allah;  the sneezer replies يهديكم الله — yahdiikum Allah (may God guide you) or yar7amna w yar7amkom (may He have mercy on us and you).")
        GrBodyText("  Don't confuse with صحتين — Sa7tein — bon appétit (said about eating and drinking).")

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
private fun GrSectionHeader(text: String) {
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
private fun GrBodyText(text: String) {
    Text(
        text = richText(boldTermLine(text)),
        style = MaterialTheme.typography.bodyMedium,
        modifier = Modifier.padding(vertical = 2.dp)
    )
}
