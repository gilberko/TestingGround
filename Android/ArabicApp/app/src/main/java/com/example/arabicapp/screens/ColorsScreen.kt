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
fun ColorsScreen() {
    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        ColSectionHeader("How Colors Work as Adjectives")
        ColBodyText("In Arabic, a color adjective comes AFTER the noun it describes and must agree with it in gender and number.")
        Spacer(modifier = Modifier.height(8.dp))
        ColBodyText("Masculine singular: **أبيض** (**abyad**)")
        ColBodyText("Feminine singular: **بيضا** (**bayda**)  — most colors add an 'a' sound")
        ColBodyText("Plural (for things): **بيض** (**bid**)  — shorter, different vowel pattern")
        Spacer(modifier = Modifier.height(8.dp))
        ColBodyText("Note: the \"classic\" masculine color form in Arabic has the pattern أَفْعَل (like أبيض، أحمر، أسود). The feminine drops the أ- prefix and adds -ا at the end. The plural uses a different vowel pattern. Colors ending in -i (like بني، زهري) behave differently — they just add -ة for feminine.")

        ColSectionHeader("Black")
        ColBodyText("masculine: أسود — aswad")
        ColBodyText("feminine: سودا — soda")
        ColBodyText("plural: سود — sud")
        ColBodyText("Example: شعر أسود (sha3r aswad = black hair)")

        ColSectionHeader("White")
        ColBodyText("masculine: أبيض — abyad")
        ColBodyText("feminine: بيضا — bayda")
        ColBodyText("plural: بيض — bid")
        ColBodyText("Example: بيت أبيض (beit abyad = white house), سيارة بيضا (sayyara bayda = white car)")

        ColSectionHeader("Red")
        ColBodyText("masculine: أحمر — a7mar")
        ColBodyText("feminine: حمرا — 7amra")
        ColBodyText("plural: حمر — 7umur")
        ColBodyText("Example: تفاحة حمرا (tuffa7a 7amra = red apple)")

        ColSectionHeader("Blue")
        ColBodyText("masculine: أزرق — azra2")
        ColBodyText("feminine: زرقا — zar2a")
        ColBodyText("plural: زرق — zur2")
        ColBodyText("Example: سما زرقا (sama zar2a = blue sky)")

        ColSectionHeader("Yellow")
        ColBodyText("masculine: أصفر — asfar")
        ColBodyText("feminine: صفرا — safra")
        ColBodyText("plural: صفر — sufur")
        ColBodyText("Example: ليمون أصفر (lemon asfar = yellow lemon)")

        ColSectionHeader("Green")
        ColBodyText("masculine: أخضر — akhdar")
        ColBodyText("feminine: خضرا — khadra")
        ColBodyText("plural: خضر — khudr")
        ColBodyText("Example: ورقة خضرا (war2a khadra = green leaf)")

        ColSectionHeader("Orange")
        ColBodyText("masculine: برتقالي — burtu2ali")
        ColBodyText("feminine: برتقالية — burtu2aliyye")
        ColBodyText("(This type of color — ending in -i — uses -iyye for feminine and -iyyin for plural)")
        ColBodyText("Example: برتقالة برتقالية (burtu2ale burtu2aliyye = orange orange — the fruit and color share the name!)")

        ColSectionHeader("Brown")
        ColBodyText("masculine: بني — bunni")
        ColBodyText("feminine: بنية — buniyye")
        ColBodyText("Example: خبز بني (khubz bunni = brown bread)")

        ColSectionHeader("Pink")
        ColBodyText("masculine: زهري — zahri  (from زهر = flower)")
        ColBodyText("feminine: زهرية — zahriyye")
        ColBodyText("Example: فستان زهري (fustan zahri = pink dress)")

        ColSectionHeader("Purple")
        ColBodyText("masculine: بنفسجي — banafsaji  (from بنفسج = violet flower)")
        ColBodyText("feminine: بنفسجية — banafsajiyye")
        ColBodyText("Example: عنب بنفسجي (3inab banafsaji = purple grapes)")
        ColBodyText("Lebanese: **موف** — **moov**  (from French \"mauve\"; banafsaji is understood and used too)")
        ColBodyText("moov never changes: the same word for masculine, feminine and plural.")
        ColBodyText("Example: فستان موف (fustaan moov = purple dress), سيارة موف (sayyara moov = purple car)")
        ColBodyText("lilac / light purple: **ليلكي** — **leelaki** (m) / **ليلكية** — **leelakiyye** (f)")

        ColSectionHeader("Turquoise")
        ColBodyText("**تركواز** — **turkwaz**")
        ColBodyText("(Borrowed word — often used without inflection for both genders)")
        ColBodyText("Example: فيروزي (firuzi) is also used, from فيروز (firuz = turquoise stone)")

        ColSectionHeader("Gray")
        ColBodyText("masculine: رمادي — ramadi  (from رماد = ash)")
        ColBodyText("feminine: رمادية — ramadiyye")
        ColBodyText("Example: سحاب رمادي (sa7ab ramadi = gray cloud)")

        ColSectionHeader("Gold, Silver and Bronze")
        ColBodyText("These are made from the metal's name + -i (like بنّي bunni from bunn). Feminine adds -iyye, and they don't have the short af3al plural.")
        ColBodyText("gold (color): ذهبي — dahabi (m) / ذهبية — dahabiyye (f) · plural: dahabiyye")
        ColBodyText("   the metal: **ذهب** — **dahab**")
        ColBodyText("silver (color): فضّي — fuDDi (m) / فضّية — fuDDiyye (f) · plural: fuDDiyye")
        ColBodyText("   the metal: **فضّة** — **fuDDa**")
        ColBodyText("bronze (color): برونزي — bronzi (m) / برونزية — bronziyye (f) · plural: bronziyye")
        ColBodyText("   the metal: **برونز** — **bronz**")
        ColBodyText("Examples: سيارة فضّية (sayyara fuDDiyye = silver car), ساعة ذهب (saa3a dahab = gold watch, made of gold) vs ساعة ذهبية (saa3a dahabiyye = gold-colored watch)")
        ColBodyText("Medals: ميدالية ذهبية (midaaliyye dahabiyye = gold medal), فضّية (fuDDiyye = silver), برونزية (bronziyye = bronze)")

        ColSectionHeader("Examples in Context")
        ColBodyText("بيت أبيض — beit abyad — white house")
        ColBodyText("سيارة حمرا — sayyara 7amra — red car")
        ColBodyText("قميص أزرق — 2amis azra2 — blue shirt")
        ColBodyText("عيون خضر — 3yun khudr — green eyes")
        ColBodyText("شعر أسود — sha3r aswad — black hair")
        ColBodyText("كلب بني — kalb bunni — brown dog")
        ColBodyText("ورد زهري — ward zahri — pink roses")

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
private fun ColSectionHeader(text: String) {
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
private fun ColBodyText(text: String) {
    Text(
        text = richText(boldHeadwordLine(text)),
        style = MaterialTheme.typography.bodyMedium,
        modifier = Modifier.padding(vertical = 2.dp)
    )
}
