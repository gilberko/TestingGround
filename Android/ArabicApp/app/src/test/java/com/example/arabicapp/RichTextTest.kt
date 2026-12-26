package com.example.arabicapp

import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import com.example.arabicapp.screens.boldEnglishHeads
import com.example.arabicapp.screens.boldExampleLine
import com.example.arabicapp.screens.boldHeadwordLine
import com.example.arabicapp.screens.boldInfoLine
import com.example.arabicapp.screens.boldTermLine
import com.example.arabicapp.screens.richText
import org.junit.Assert.assertEquals
import org.junit.Test

class RichTextTest {
    @Test fun boldAndUnderlineMarkup() {
        val t = richText("I was __at__ work **from** 8")
        assertEquals("I was at work from 8", t.text)
        val spans = t.spanStyles.sortedBy { it.start }
        assertEquals(2, spans.size)
        assertEquals("at", t.text.substring(spans[0].start, spans[0].end))
        assertEquals(TextDecoration.Underline, spans[0].item.textDecoration)
        assertEquals("from", t.text.substring(spans[1].start, spans[1].end))
        assertEquals(FontWeight.Bold, spans[1].item.fontWeight)
    }

    @Test fun unmatchedMarkerIsKeptLiterally() = assertEquals("a ** b", richText("a ** b").text)

    @Test fun topLevelLineBoldsArabicAndArabizi() = assertEquals(
        "**مبروك** — **mabruk** — Congratulations!",
        boldTermLine("مبروك — mabruk — Congratulations!")
    )

    @Test fun indentedReplyBoldsPairsOnly() = assertEquals(
        "  Reply: **الله يسلمك** — **Allah ysallmak** (to a man) / x",
        boldTermLine("  Reply: الله يسلمك — Allah ysallmak (to a man) / x")
    )

    @Test fun headwordAdjectiveFormat() = assertEquals(
        "**كبير / كبيرة (kbir / kbiire)** — big / large",
        boldHeadwordLine("كبير / كبيرة (kbir / kbiire) — big / large")
    )

    @Test fun headwordArabicArabiziFormat() = assertEquals(
        "**كتير** — **ktiir** — very (מאוד)",
        boldHeadwordLine("كتير — ktiir — very (מאוד)")
    )

    @Test fun headwordEnglishFirstFormat() = assertEquals(
        "wife — **مرة** — **mara**  (my wife: **مرتي** — **marti**);  boyfriend — **صاحب** — **saa7ib**",
        boldHeadwordLine("wife — مرة — mara  (my wife: مرتي — marti);  boyfriend — صاحب — saa7ib")
    )

    @Test fun headwordSlashArabizi() = assertEquals(
        "father — **أبو / بابا** — **abu / baba**",
        boldHeadwordLine("father — أبو / بابا — abu / baba")
    )

    @Test fun headwordIndentedUntouched() {
        val s = "    m · 2: رجّالين rajjalein · pl: رجال rjaal"
        assertEquals(s, boldHeadwordLine(s))
    }

    @Test fun englishOnlyLineUntouched() {
        val s = "Most of these are call-and-response — a fixed reply."
        assertEquals(s, boldTermLine(s))
    }

    @Test fun infoLineBoldsDualAndPlural() = assertEquals(
        "    f · 2: **بنايتين** **binaytein** · pl: **بنايات** **binayaat**",
        boldInfoLine("    f · 2: بنايتين binaytein · pl: بنايات binayaat")
    )

    @Test fun infoLineMultiWordAndParens() = assertEquals(
        "    m · 2: **يومين** **yomein** · pl: **أيام** **ayyaam** (after 3–10: tlatt iyyaam)",
        boldInfoLine("    m · 2: يومين yomein · pl: أيام ayyaam (after 3–10: tlatt iyyaam)")
    )

    @Test fun infoLinePairAndEquals() = assertEquals(
        "    my husband: **جوزي** — **joozi** · pl **أزواج** **azwaaj** (formal)",
        boldInfoLine("    my husband: جوزي — joozi · pl أزواج azwaaj (formal)")
    )

    @Test fun infoLineForms() = assertEquals(
        "    forms: **صاحبي** **saa7bi** = my friend · **صاحبك** **saa7bak** = your (m) friend",
        boldInfoLine("    forms: صاحبي saa7bi = my friend · صاحبك saa7bak = your (m) friend")
    )

    @Test fun exampleLineArabiziFirst() = assertEquals(
        "**kull yoom bashrab 2ahwe** — **كل يوم بشرب قهوة** — Every day I drink coffee.",
        boldExampleLine("kull yoom bashrab 2ahwe — كل يوم بشرب قهوة — Every day I drink coffee.")
    )

    @Test fun exampleLineKeepsUnderlineAndBullet() = assertEquals(
        "• __leish__ **ma jiit?** — __ليش__ **ما جيت؟** — Why didn't you come?",
        boldExampleLine("• __leish__ ma jiit? — __ليش__ ما جيت؟ — Why didn't you come?")
    )

    @Test fun exampleLineStripsPartialBold() = assertEquals(
        "**ez-zalame illi 3emel hek** — **الزلمة اللي عمل هيك** — the man who did this",
        boldExampleLine("ez-zalame **illi** 3emel hek — الزلمة اللي عمل هيك — the man who did this")
    )

    @Test fun exampleLineLabelAndJoined() = assertEquals(
        "nothing — wala ishi: **ma akalt wala ishi** — **ما أكلت ولا إشي** — I ate nothing.  ·  **el-kull ija** — **الكل إجا** — Everyone came.",
        boldExampleLine("nothing — wala ishi: ma akalt wala ishi — ما أكلت ولا إشي — I ate nothing.  ·  el-kull ija — الكل إجا — Everyone came.")
    )

    private fun commonWord(s: String) = boldEnglishHeads(boldInfoLine(s))

    @Test fun commonWordBoldsEnglish() = assertEquals(
        "**man** — **رجّال** — **rajjal**", commonWord("man — رجّال — rajjal")
    )

    @Test fun commonWordBoldsEveryEnglishWordInLine() = assertEquals(
        "**widower** — **أرمل** — **armal**;  **widow** — **أرملة** — **armale**",
        commonWord("widower — أرمل — armal;  widow — أرملة — armale")
    )

    @Test fun commonWordKeepsBracketNoteRegular() = assertEquals(
        "**pepper** (spice) — **فلفل** — **filfil**", commonWord("pepper (spice) — فلفل — filfil")
    )

    @Test fun commonWordKeepsLabelRegular() = assertEquals(
        "**husband** — **جوز** — **jooz**;  formal: **زوج** — **zooj**",
        commonWord("husband — جوز — jooz;  formal: زوج — zooj")
    )

    @Test fun commonWordLeavesProseAndInfoEnglishRegular() {
        val prose = "Lebanese spelling first (as in class) — that's called imaale"
        assertEquals(prose, commonWord(prose))
        assertEquals("    f · pl: **بنات** **banaat**", commonWord("    f · pl: بنات banaat"))
    }
}
