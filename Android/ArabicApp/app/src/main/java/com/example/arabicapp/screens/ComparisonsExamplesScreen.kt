package com.example.arabicapp.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// Markup: **x** = bold, __x__ = bold + underline (the comparative / superlative word and "than").

@Composable
fun ComparisonsExamplesScreen() {
    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        ExBody("The comparison word is __underlined__. Two patterns cover almost everything:")
        ExBody("• **af3al + min** = \"-er than\": akbar min — bigger than")
        ExBody("• **af3al + noun** (no el-) = \"the -est\": akbar beit — the biggest house")
        ExBody("The af3al form doesn't change for a man, a woman or a group. Full grammar: Learning → Comparisons.")

        ExSection("Comparative — af3al + min (-er than)")
        ExItem(
            "He is smarter than Jake.",
            "هو __أذكى من__ جايك — huwwe __azka min__ Jake",
            "also: هو __أشطر من__ جايك — huwwe __ashTar min__ Jake",
            note = "zaki (smart) → azka; shaaTir (clever, good at things — the more everyday word) → ashTar. min = than, right after the af3al — like Hebrew חכם יותר מ."
        )
        ExItem(
            "I tasted both cakes and this one is sweeter.",
            "دقت الكيكتين، وهاي __أحلى__ — du2t el-keiktein, w-hai __a7la__  (Leb du2et)",
            note = "No \"than\" here: when it's obvious what you compare with, af3al stands alone. 7ilu (sweet) → a7la, which also means nicer / prettier. keiktein = the dual of keike (two cakes) — Arabic often says \"the two cakes\" for \"both cakes\" (also: et-tintein, both of them)."
        )
        ExItem(
            "I think my house is bigger than yours.",
            "بعتقد إنّه بيتي __أكبر من__ بيتك — ba3ti2id inno beiti __akbar min__ beitak  (to f: beitik)",
            note = "kbiir (big) → akbar. For \"yours\", Arabic repeats the noun with an ending (beitak = your house), or uses taba3ak (yours). \"I think that\" = ba3ti2id inno (also mfakkir / mfakkra inno)."
        )
        ExItem(
            "You are smarter than you look.",
            "إنت __أذكى من ما__ بتبيّن — inta __azka min ma__ btbayyin  (to f: inti azka min ma btbayyni)",
            "also: إنت __أذكى من__ شكلك — inta __azka min__ shaklak  (smarter than your looks)",
            note = "min ma + verb = \"than\" + a whole clause (than you seem). The shaklak version compares with a noun instead. Commonly heard; not confirmed by a source."
        )

        ExSection("Superlative — af3al + noun (the -est)")
        ExItem(
            "He is the tallest person.",
            "هو __أطول__ واحد — huwwe __aTwal__ wa7ad",
            "or: هو __الأطول__ — huwwe __el-aTwal__  (he's the tallest one)",
            note = "Tawiil (tall) → aTwal. af3al + wa7ad (one, person) with no el- = \"the tallest person\". el- + af3al alone = \"the tallest (one)\". Add the group with bi- / fi-: aTwal wa7ad bis-saff — the tallest in the class."
        )
        ExItem(
            "He is the smartest person.",
            "هو __أذكى__ واحد — huwwe __azka__ wa7ad",
            "also: هو __أشطر__ واحد — huwwe __ashTar__ wa7ad",
            note = "For a woman the af3al stays the same; only wa7ad changes: hiyye azka wa7de — she's the smartest."
        )
        ExItem(
            "This is the sweetest cake.",
            "هاي __أحلى__ كيكة — hai __a7la__ keike  (Pal also haadi)",
            note = "af3al + an indefinite noun — not \"el-keike\". keike is feminine, so \"this\" = hai / haadi. a7la keike can also simply mean \"the best / nicest cake\"."
        )
        ExItem(
            "I think this is the most expensive thing I've ever bought.",
            "بعتقد إنّه هاد __أغلى__ إشي اشتريته بحياتي — ba3ti2id inno haad __aghla__ ishi ishtareito b-7ayaati  (Leb: haida aghla shi)",
            note = "ghaali (expensive) → aghla. \"Ever\" = b-7ayaati (in my life). \"(that) I bought\" needs no \"that\" after an indefinite noun: aghla ishi ishtareito — the most expensive thing I bought it."
        )

        ExNote("**Most and least:** \"the least …\" = a2all + noun: **a2all wa7ad bi7ki** — the one who talks the least. Often people just use the opposite af3al instead: **arkhaS ishi** — the cheapest (= least expensive) thing. When an adjective has no af3al form, use aktar (most) + the word: **aktar wa7ad mashghuul** — the busiest person.")

        Spacer(modifier = Modifier.height(24.dp))
    }
}
