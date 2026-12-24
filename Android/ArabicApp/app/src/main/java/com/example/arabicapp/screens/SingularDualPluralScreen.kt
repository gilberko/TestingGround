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
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.unit.dp

// Each form: "Arabic — arabizi — English"
private class SDPWord(
    val title: String, val gender: String,
    val one: String, val two: String, val many: String, val count: String,
    val note: String? = null
)

private val SDP_WORDS = listOf(
    SDPWord(
        "person", "m",
        "شخص — shakhS — a person",
        "شخصين — shakhSein — two people",
        "أشخاص — ashkhaaS — people",
        "تلت أشخاص — tlat ashkhaaS — three people",
        "In everyday speech \"people\" in general is **ناس — naas**; ashkhaaS is used when counting: kaam shakhS? — how many people?"
    ),
    SDPWord(
        "chair", "m",
        "كرسي — kirsi · Leb kersi — a chair",
        "كرسيين — kirsiyyein · Leb kersiyyein — two chairs",
        "كراسي — karaasi — chairs",
        "أربع كراسي — arba3 karaasi — four chairs"
    ),
    SDPWord(
        "table", "f",
        "طاولة — Taawle — a table",
        "طاولتين — Taawiltein — two tables",
        "طاولات — Taawlaat — tables",
        "تلت طاولات — tlat Taawlaat — three tables",
        "Feminine -e / -a nouns put a **t** back before the dual ending: Taawle → Taawiltein."
    ),
    SDPWord(
        "knife", "f (often m)",
        "سكّينة — sikkiine · also سكّين sikkiin — a knife",
        "سكّينتين — sikkiintein — two knives",
        "سكاكين — sakaakiin — knives",
        "خمس سكاكين — khams sakaakiin — five knives"
    ),
    SDPWord(
        "fork", "f",
        "شوكة — shooke — a fork",
        "شوكتين — shooktein — two forks",
        "شوك — shuwak — forks",
        "ستّ شوكات — sitt shookaat — six forks",
        "When counting, many speakers use the regular -aat plural: sitt shookaat."
    ),
    SDPWord(
        "spoon", "f",
        "ملعقة — mal3a2a — a spoon",
        "ملعقتين — mal3a2tein — two spoons",
        "ملاعق — malaa3i2 — spoons",
        "تلت ملاعق — tlat malaa3i2 — three spoons",
        "Lebanese also says **معلقة — ma3la2a** (letters swapped) — both are heard."
    ),
    SDPWord(
        "cup (coffee cup)", "m",
        "فنجان — finjaan · Leb fenjeen — a cup",
        "فنجانين — finjaanein · Leb fenjeenein — two cups",
        "فناجين — fanaajiin — cups",
        "تلت فناجين قهوة — tlat fanaajiin 2ahwe — three cups of coffee",
        "Two coffees, please: **finjaanein 2ahwe, iza bitriid**."
    ),
    SDPWord(
        "glass", "f",
        "كاسة — kaase · also كاس kaas — a glass",
        "كاستين — kaastein — two glasses",
        "كاسات — kaasaat — glasses",
        "أربع كاسات مي — arba3 kaasaat mayy — four glasses of water"
    ),
    SDPWord(
        "bottle", "f",
        "قنّينة — 2anniine — a bottle",
        "قنّينتين — 2anniintein — two bottles",
        "قناني — 2anaani — bottles",
        "تلت قناني مي — tlat 2anaani mayy — three bottles of water"
    ),
    SDPWord(
        "jug / pitcher / teapot", "m",
        "إبريق — ibrii2 · Leb ebrii2 — a jug / teapot",
        "إبريقين — ibrii2ein — two jugs",
        "أباريق — abaarii2 — jugs",
        "تلت أباريق — tlat abaarii2 — three jugs",
        "A teapot: **ibrii2 shaay**; a water jug: **ibrii2 mayy**."
    ),
    SDPWord(
        "plate", "m",
        "صحن — Sa7n · Leb Sa7en — a plate",
        "صحنين — Sa7nein — two plates",
        "صحون — S7uun — plates",
        "خمس صحون — khams S7uun — five plates"
    ),
    SDPWord(
        "bag (plastic / paper)", "m",
        "كيس — kiis · Leb kees — a bag",
        "كيسين — kiisein — two bags",
        "أكياس — akyaas — bags",
        "تلت أكياس — tlat akyaas — three bags",
        "A plastic bag: **kiis naylon**. (A handbag / suitcase is **شنطة — shanTa**.) Plural forms like kyaas are heard too."
    ),
    SDPWord(
        "Arabic-coffee pot (rakwe)", "f",
        "ركوة — rakwe — a coffee pot",
        "ركوتين — rakwtein — two coffee pots",
        "ركوات — rakwaat — coffee pots",
        "تلت ركوات — tlat rakwaat — three coffee pots",
        "The small long-handled pot for Arabic / Turkish coffee (cezve). Palestinians also call it **غلّاية — ghallaaye**. Plural rakwaat is the regular form; not confirmed by a source."
    )
)

@Composable
fun SingularDualPluralScreen() {
    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        ExSection("How It Works")
        ExBody("• **Singular** — 1: the plain noun.")
        ExBody("• **Dual** — exactly 2: add **-ein** (m) or **-tein** (f, the ة turns back into t). No need for the word \"two\".")
        ExBody("• **Plural** — 3 to 10: number + plural: **tlat karaasi** (3 chairs).")
        ExBody("• From **11 up** the noun goes back to the singular: **11 kirsi**, **20 shakhS**.")
        ExNote("Many plurals are \"broken\" plurals (the inside of the word changes: kirsi → karaasi, Sa7n → S7uun). Hebrew mostly just adds -ים / -ות; Arabic often reshapes the word, so these have to be learned one by one.")

        SDP_WORDS.forEach { w ->
            Spacer(modifier = Modifier.height(10.dp))
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(
                        text = richText("**${w.title}** · ${w.gender}"),
                        style = MaterialTheme.typography.titleMedium
                    )
                    SDPLine("1", w.one)
                    SDPLine("2", w.two)
                    SDPLine("3+", w.many)
                    SDPLine("e.g.", w.count)
                    if (w.note != null) {
                        Text(
                            text = richText(w.note),
                            style = MaterialTheme.typography.bodySmall,
                            fontStyle = FontStyle.Italic,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(top = 4.dp)
                        )
                    }
                }
            }
        }
        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
private fun SDPLine(tag: String, line: String) {
    // Bold the Arabic and the arabizi (the first two parts), English stays regular.
    val parts = line.split(" — ")
    val text = if (parts.size >= 3)
        "**$tag**   **${parts[0]}** — **${parts[1]}** — ${parts.drop(2).joinToString(" — ")}"
    else "**$tag**   $line"
    Text(
        text = richText(text),
        style = MaterialTheme.typography.bodyMedium,
        modifier = Modifier.padding(top = 2.dp)
    )
}
