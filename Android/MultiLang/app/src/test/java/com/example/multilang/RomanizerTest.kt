package com.example.multilang

import com.example.multilang.script.JapaneseRomanizer
import com.example.multilang.script.KoreanRomanizer
import androidx.compose.ui.text.font.FontWeight
import com.example.multilang.script.Script
import org.junit.Assert.assertEquals
import org.junit.Test
import java.io.File

class RomanizerTest {
    private fun korean(vararg pairs: Pair<String, String>) =
        pairs.forEach { (text, latin) -> assertEquals(latin, KoreanRomanizer.romanize(text)) }

    private fun japanese(vararg pairs: Pair<String, String>) =
        pairs.forEach { (text, latin) -> assertEquals(latin, JapaneseRomanizer.romanize(text)) }

    @Test
    fun russianLetters() = listOf(
        "Я вижу мальчика." to "Ya vizhu mal'chika.", "объект" to "ob\"ekt", "Ёлка" to "Yolka", "борщ" to "borshch",
        "мой" to "moj", "хлеб" to "khleb", "вода\u0301" to "voda\u0301", "моя\u0301" to "moya\u0301",
        "ЩИ, ЦЕНТР" to "SHCHI, TSENTR", "ВХОДЯ" to "VKHODYA", "Это" to "Eto",
    ).forEach { (text, latin) -> assertEquals(latin, Script.RUSSIAN.romanize(text)) }

    @Test
    fun bulgarianLetters() = listOf(
        "Ще му я дам." to "Shte mu ya dam.", "Аз съм студент." to "Az sam student.", "мой" to "moy",
        "шофьор" to "shofyor", "Казах ѝ." to "Kazah i.", "ЩАСТИЕ" to "SHTASTIE", "къ\u0301ща" to "ka\u0301shta",
    ).forEach { (text, latin) -> assertEquals(latin, Script.BULGARIAN.romanize(text)) }

    @Test
    fun yiddishLetters() = listOf(
        "אַ גוטן מאָרגן!" to "A gutn morgn!", "ייִנגל" to "yingl", "יאָר" to "yor", "איר" to "ir", "נייַע" to "naye",
        "צוויי" to "tsvey", "וווּ" to "vu", "וווינען" to "voynen", "װאָס" to "vos", "אױף" to "oyf", "אײַך" to "aykh",
        "מענטש" to "mentsh", "אויפֿשטיין" to "oyfshteyn", "ס'איז שבת《shabes》." to "S'iz shabes.", "גייען" to "geyen",
        "משה《Moyshe》 קומט" to "Moyshe kumt", "רויִק" to "ruik", "טוען" to "tuen", "מיליאָן" to "milyon",
    ).forEach { (text, latin) -> assertEquals(latin, Script.YIDDISH.romanize(text)) }

    @Test
    fun chinesePinyin() = listOf(
        "你好！" to "Nǐ hǎo!", "我是学生。" to "Wǒ shì xuésheng.", "我喝过这种茶。" to "Wǒ hēguo zhè zhǒng chá.",
        "如果有时间，我就喝茶。" to "Rúguǒ yǒu shíjiān, wǒ jiù hē chá.", "你有时间吗？" to "Nǐ yǒu shíjiān ma?",
        "一百零八" to "yībǎi líng bā", "二十五" to "èrshíwǔ", "二零二六年" to "èr líng èr liù nián",
        "第一天" to "dì-yī tiān", "两千三百" to "liǎngqiān sānbǎi", "十二月" to "shí'èryuè", "看一看" to "kàn yi kàn",
        "你去不去？" to "Nǐ qù bu qù?", "还《huán》书" to "huán shū", "这是“水”。" to "Zhè shì \"shuǐ\".",
        "**茶**，咖啡" to "**chá**, kāfēi", "你___什么？" to "Nǐ ___ shénme?", "孩子们" to "háizimen",
    ).forEach { (text, latin) -> assertEquals(latin, Script.CHINESE.romanize(text)) }

    /** The stress mark belongs to the word, also at its end, but is not read aloud. */
    @Test
    fun russianStressMark() {
        val text = "say **вода\u0301** now"
        assertEquals(listOf("вода\u0301"), Script.RUSSIAN.stretches(text).map { text.substring(it) })
        assertEquals("вода", Script.RUSSIAN.spoken("вода\u0301"))
    }

    /** The three-column samples in the Korean syllabus. */
    @Test
    fun koreanSyllabusSamples() {
        val samples = File("../CoursesMarkdown/Korean_Mini_Grammar_Course.md").readLines()
            .map { it.trim().split(Regex(" {2,}")) }
            .filter { it.size == 3 && it[0].any(KoreanRomanizer::isBlock) }
        assertEquals(12, samples.size)
        samples.forEach { assertEquals(it[1].trimEnd('.'), KoreanRomanizer.romanize(it[0]).trimEnd('.')) }
    }

    @Test
    fun koreanSoundChanges() = korean(
        "감사합니다" to "gamsahamnida", "한국어" to "hangugeo", "같이" to "gachi", "굳이" to "guji",
        "독립" to "dongnip", "신라" to "silla", "설날" to "seollal", "종로" to "jongno", "좋아요" to "joayo",
        "좋고" to "joko", "많이" to "mani", "않아요" to "anayo", "않고" to "anko", "싫어요" to "sireoyo",
        "없어요" to "eopseoyo", "없는" to "eomneun", "읽는" to "ingneun", "앉아요" to "anjayo",
        "축하해요" to "chukhahaeyo", "못해요" to "motaeyo", "잡혀요" to "japyeoyo", "닫혀요" to "dachyeoyo",
        "꽃이" to "kkochi", "꽃" to "kkot", "밖에" to "bakke", "있어요" to "isseoyo", "있는" to "inneun",
        "고양이" to "goyang-i", "맛있어요" to "masisseoyo", "맛없어요" to "madeopseoyo", "십육" to "simnyuk",
        "어떻게" to "eotteoke", "따뜻해요" to "ttatteutaeyo", "좋습니다" to "joseumnida", "앞문" to "ammun",
        "빨리" to "ppalli", "물냉면" to "mullaengmyeon", "여덟" to "yeodeol", "값이" to "gapsi",
        "ㄹ 거예요" to "l geoyeyo", "ㅂ니다" to "mnida",
    )

    @Test
    fun japaneseWords() = japanese(
        "こんにちは" to "konnichiwa", "わたし は がくせい です。" to "watashi wa gakusei desu.",
        "コーヒー を のみます。" to "kōhī o nomimasu.", "ほん を よんで います。" to "hon o yonde imasu.",
        "じかん が あれば、ほん を よみます。" to "jikan ga areba, hon o yomimasu.",
        "がっこう へ いきます" to "gakkō e ikimasu", "まっちゃ" to "matcha", "しんぶん" to "shinbun",
        "きんえん" to "kin'en", "おかあさん" to "okāsan", "おにいさん" to "oniisan", "おねえさん" to "onēsan",
        "とうきょう" to "tōkyō", "おおきい" to "ōkii", "せんせい" to "sensei", "おもう" to "omou",
        "おも^う" to "omou", "みずうみ" to "mizuumi", "^は" to "ha", "ファン" to "fan", "パーティー" to "pātī",
        "本《ほん》 を 読《よ》みます" to "hon o yomimasu", "きって" to "kitte", "ざっし" to "zasshi",
        "いきましょう" to "ikimashō", "うち に は" to "uchi ni wa", "いう" to "iu", "でんわ" to "denwa",
        "ゆうびんきょく" to "yūbinkyoku", "コンピューター" to "konpyūtā", "チェック" to "chekku",
    )

    @Test
    fun japaneseDisplay() {
        assertEquals("わたしは がくせいです。", JapaneseRomanizer.display("わたし は がくせい です。"))
        assertEquals("ほんを よんでいます。", JapaneseRomanizer.display("ほん を よんで います。"))
        assertEquals("うちには ねこが います。", JapaneseRomanizer.display("うち に は ねこ が います。"))
        assertEquals("本（ほん）を", JapaneseRomanizer.display("本《ほん》 を"))
        assertEquals("がっこうに はいる", JapaneseRomanizer.display("がっこう に はいる"))
    }

    @Test
    fun stretchesOfScript() {
        fun pieces(script: Script, text: String) = script.stretches(text).map { text.substring(it) }
        assertEquals(listOf("(으)로"), pieces(Script.KOREAN, "Use (으)로 for direction."))
        assertEquals(listOf("저", "나"), pieces(Script.KOREAN, "저 (humble) and 나."))
        assertEquals(emptyList<String>(), pieces(Script.KOREAN, "The letter ㄱ."))
        assertEquals(listOf("은/는"), pieces(Script.KOREAN, "Topic 은/는."))
        assertEquals(listOf("가다", "가요", "먹다"), pieces(Script.KOREAN, "가다 to 가요, 먹다."))
        assertEquals(listOf("あ、い"), pieces(Script.JAPANESE, "The vowels あ、い."))
        assertEquals(listOf("わたし は"), pieces(Script.JAPANESE, "Say わたし は (I)."))
    }

    @Test
    fun koreanFinalsInTheLessons() {
        mapOf(
            "서울역" to "seoullyeok", "꽃잎" to "kkonnip", "십육" to "simnyuk", "여덟" to "yeodeol", "닭" to "dak",
            "값" to "gap", "삶" to "sam", "꽃이" to "kkochi", "맛있어요" to "masisseoyo", "부엌" to "bueok",
            "시월" to "siwol", "월요일" to "woryoil", "앞" to "ap", "끝" to "kkeut", "한국어" to "hangugeo",
        ).forEach { (hangul, latin) -> assertEquals(latin, Script.KOREAN.romanize(hangul).replace("-", "")) }
    }

    @Test
    fun greekSounds() {
        assertEquals("Kaliméra!", Script.GREEK.romanize("Καλημέρα!"))
        assertEquals("Íme fititís.", Script.GREEK.romanize("Είμαι φοιτητής."))
        assertEquals("An ícha chróno, tha tu to édhina.", Script.GREEK.romanize("Αν είχα χρόνο, θα του το έδινα."))
        assertEquals("Ya su! Ti kánis?", Script.GREEK.romanize("Γεια σου! Τι κάνεις;"))
        assertEquals("Efcharistó, ávrio to aftokínito", Script.GREEK.romanize("Ευχαριστώ, αύριο το αυτοκίνητο"))
        assertEquals("éfkolos, avghó, evró, aftós", Script.GREEK.romanize("εύκολος, αυγό, ευρώ, αυτός"))
        assertEquals("bambás, pénde, domáta, gol", Script.GREEK.romanize("μπαμπάς, πέντε, ντομάτα, γκολ"))
        assertEquals("angliká, sighnómi, ánchos", Script.GREEK.romanize("αγγλικά, συγγνώμη, άγχος"))
        assertEquals("yatí, ya, yinéka, gháta, yayá", Script.GREEK.romanize("γιατί, για, γυναίκα, γάτα, γιαγιά"))
        assertEquals("Eládha, thálasa, kózmos", Script.GREEK.romanize("Ελλάδα, θάλασσα, κόσμος"))
        assertEquals("maimú, Máios, rolói, proión", Script.GREEK.romanize("μαϊμού, Μάιος, ρολόι, προϊόν"))
        assertEquals("TAXI, THEATRO, Theós, Psomí", Script.GREEK.romanize("ΤΑΞΙ, ΘΕΑΤΡΟ, Θεός, Ψωμί"))
        assertEquals("dzámi, tsánda, pedhiá, iyía", Script.GREEK.romanize("τζάμι, τσάντα, παιδιά, υγεία"))
    }

    /** Bold ends where the ** ends, also when script and romanization come in between. */
    @Test
    fun arabicReadings() {
        listOf(
            "بيت《bayt》" to "bēt", "يوم《yawm》" to "yōm", "أو《aw》" to "aw", "ميّ《mayy》" to "mayy",
            "أولاد《a^wlaad》" to "awlād", "أيوه《a^ywa》" to "aywa", "قهوة《2ahwe》" to "ʾahwe", "خمسة《5amse》" to "khamse",
            "طويل《Taweel》" to "ṭawīl", "أسهل《as^hal》" to "ashal", "جاي《jaay》" to "jāy",
        ).forEach { (text, sound) -> assertEquals(sound, Script.ARABIC.phonetic(text)) }
        assertEquals("awlaad", Script.ARABIC.romanize("أولاد《a^wlaad》"))
        assertEquals("أولاد", Script.ARABIC.display("أولاد《a^wlaad》"))
        val text = "Say **أنا بشوف《ana bshoof》**, not ب."
        assertEquals(
            listOf("أنا بشوف《ana bshoof》", "ب"),
            Script.ARABIC.stretches(text).map { text.substring(it) },
        )
        assertEquals("Say \u2068أنا بشوف\u2069 ana bshoof · ana bshūf, not \u2068ب\u2069.", inline(text, Script.ARABIC, true).text)
    }

    @Test
    fun boldStaysOnTheMarkedWords() {
        val text = inline("**Я иду.** (I go) **дом** and **no** more", Script.RUSSIAN, showRomanization = true)
        val bold = text.spanStyles.filter { it.item.fontWeight == FontWeight.Bold }
            .map { text.text.substring(it.start, it.end) }.filter { it.isNotEmpty() }
        assertEquals(listOf("Я иду", ".", "дом", "no"), bold)
    }
}
