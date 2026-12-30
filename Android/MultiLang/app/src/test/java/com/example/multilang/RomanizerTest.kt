package com.example.multilang

import com.example.multilang.script.JapaneseRomanizer
import com.example.multilang.script.KoreanRomanizer
import com.example.multilang.script.Script
import org.junit.Assert.assertEquals
import org.junit.Test
import java.io.File

class RomanizerTest {
    private fun korean(vararg pairs: Pair<String, String>) =
        pairs.forEach { (text, latin) -> assertEquals(latin, KoreanRomanizer.romanize(text)) }

    private fun japanese(vararg pairs: Pair<String, String>) =
        pairs.forEach { (text, latin) -> assertEquals(latin, JapaneseRomanizer.romanize(text)) }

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
}
