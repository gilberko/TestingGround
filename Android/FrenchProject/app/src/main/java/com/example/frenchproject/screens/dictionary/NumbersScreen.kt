package com.example.frenchproject.screens.dictionary

import androidx.compose.runtime.Composable
import com.example.frenchproject.screens.learning.PhraseEntry
import com.example.frenchproject.screens.learning.PhraseListScreen
import com.example.frenchproject.screens.learning.PhraseSection

private val numbersSections = listOf(
    PhraseSection(
        "Digits 0–9",
        listOf(
            PhraseEntry("zéro", "0 — zero"),
            PhraseEntry("un / une", "1 — one (m. / f.)"),
            PhraseEntry("deux", "2 — two"),
            PhraseEntry("trois", "3 — three"),
            PhraseEntry("quatre", "4 — four"),
            PhraseEntry("cinq", "5 — five"),
            PhraseEntry("six", "6 — six"),
            PhraseEntry("sept", "7 — seven"),
            PhraseEntry("huit", "8 — eight"),
            PhraseEntry("neuf", "9 — nine")
        )
    ),
    PhraseSection(
        "Teens 10–19",
        listOf(
            PhraseEntry("dix", "10 — ten"),
            PhraseEntry("onze", "11 — eleven"),
            PhraseEntry("douze", "12 — twelve"),
            PhraseEntry("treize", "13 — thirteen"),
            PhraseEntry("quatorze", "14 — fourteen"),
            PhraseEntry("quinze", "15 — fifteen"),
            PhraseEntry("seize", "16 — sixteen"),
            PhraseEntry("dix-sept", "17 — seventeen"),
            PhraseEntry("dix-huit", "18 — eighteen"),
            PhraseEntry("dix-neuf", "19 — nineteen")
        )
    ),
    PhraseSection(
        "Tens 20–69",
        listOf(
            PhraseEntry("vingt", "20 — twenty"),
            PhraseEntry("trente", "30 — thirty"),
            PhraseEntry("quarante", "40 — forty"),
            PhraseEntry("cinquante", "50 — fifty"),
            PhraseEntry("soixante", "60 — sixty")
        ),
        outro = "Forming numbers 21–69\n" +
            "For most numbers, join the ten and the unit with a hyphen:\n" +
            "vingt-deux (22), trente-trois (33), quarante-quatre (44)\n\n" +
            "Exception — use et (and) before un and onze:\n" +
            "vingt et un (21), trente et un (31), quarante et un (41),\n" +
            "cinquante et un (51), soixante et un (61)\n\n" +
            "There is no et before any other number in this range."
    ),
    PhraseSection(
        "The 70s — soixante-dix series",
        listOf(
            PhraseEntry("soixante-dix", "70 — seventy (lit. sixty-ten)"),
            PhraseEntry("soixante et onze", "71 — seventy-one"),
            PhraseEntry("soixante-douze", "72 — seventy-two"),
            PhraseEntry("soixante-treize", "73 — seventy-three"),
            PhraseEntry("soixante-quatorze", "74 — seventy-four"),
            PhraseEntry("soixante-quinze", "75 — seventy-five"),
            PhraseEntry("soixante-seize", "76 — seventy-six"),
            PhraseEntry("soixante-dix-sept", "77 — seventy-seven"),
            PhraseEntry("soixante-dix-huit", "78 — seventy-eight"),
            PhraseEntry("soixante-dix-neuf", "79 — seventy-nine")
        ),
        intro = "Why no septante?\n" +
            "Standard French has no word for 70. Instead it counts upward from 60:\n" +
            "70 = soixante-dix (sixty-ten)\n" +
            "71 = soixante et onze (sixty and eleven) ← only 70s number with et\n" +
            "72–79 = soixante-douze … soixante-dix-neuf (hyphen, no et)"
    ),
    PhraseSection(
        "The 80s & 90s — quatre-vingt series",
        listOf(
            PhraseEntry("quatre-vingts", "80 — eighty (lit. four-twenties)"),
            PhraseEntry("quatre-vingt-un", "81 — eighty-one"),
            PhraseEntry("quatre-vingt-deux", "82 — eighty-two"),
            PhraseEntry("quatre-vingt-dix", "90 — ninety"),
            PhraseEntry("quatre-vingt-onze", "91 — ninety-one"),
            PhraseEntry("quatre-vingt-quinze", "95 — ninety-five"),
            PhraseEntry("quatre-vingt-dix-neuf", "99 — ninety-nine")
        ),
        intro = "quatre-vingts — the s rule\n" +
            "80 = quatre-vingts (four-twenties). The s is present when the number stands alone.\n\n" +
            "The s drops when followed by another digit:\n" +
            "81 = quatre-vingt-un (no s, no et)\n" +
            "82 = quatre-vingt-deux (no s, no et)\n\n" +
            "90 counts on from 80:\n" +
            "90 = quatre-vingt-dix (80+10)\n" +
            "91 = quatre-vingt-onze, 95 = quatre-vingt-quinze\n\n" +
            "There is no et anywhere in the 80s or 90s."
    ),
    PhraseSection(
        "Hundreds & Beyond",
        listOf(
            PhraseEntry("cent", "100 — one hundred"),
            PhraseEntry("deux cents", "200 — two hundred"),
            PhraseEntry("deux cent cinq", "205 — two hundred and five"),
            PhraseEntry("mille", "1 000 — one thousand"),
            PhraseEntry("dix mille", "10 000 — ten thousand"),
            PhraseEntry("cent mille", "100 000 — one hundred thousand"),
            PhraseEntry("un million", "1 000 000 — one million")
        ),
        outro = "The s on cents\n" +
            "deux cents (200) — s is present when cent stands alone.\n" +
            "deux cent cinq (205) — s drops when followed by more digits.\n\n" +
            "mille is invariable — never adds an s:\n" +
            "deux mille (2 000), not deux milles."
    ),
    PhraseSection(
        "Ordinal Numbers",
        listOf(
            PhraseEntry("premier / première", "1st — first (m. / f.)"),
            PhraseEntry("deuxième", "2nd — second"),
            PhraseEntry("troisième", "3rd — third"),
            PhraseEntry("quatrième", "4th — fourth"),
            PhraseEntry("cinquième", "5th — fifth"),
            PhraseEntry("sixième", "6th — sixth"),
            PhraseEntry("septième", "7th — seventh"),
            PhraseEntry("huitième", "8th — eighth"),
            PhraseEntry("neuvième", "9th — ninth"),
            PhraseEntry("dixième", "10th — tenth")
        ),
        intro = "How ordinals are formed\n" +
            "Add the suffix -ième to the cardinal number:\n" +
            "deux → deuxième, trois → troisième\n\n" +
            "Spelling adjustments:\n" +
            "• neuf → neuvième (f becomes v before -ième)\n" +
            "• cinq → cinquième (add u before -ième)\n\n" +
            "premier / première (1st) is the only irregular ordinal — it has distinct masculine and feminine forms. All others ending in -ième are the same for both genders."
    )
)

@Composable
fun NumbersScreen(onBack: () -> Unit) {
    PhraseListScreen(
        title = "Numbers",
        intro = "French numbers follow regular patterns for most of the range, but the 70s, 80s, and 90s have unique structures rooted in an old base-20 (vigesimal) counting system.",
        sections = numbersSections,
        onBack = onBack
    )
}
