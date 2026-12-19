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
fun NegationScreen() {
    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        NegSectionHeader("Saying No")
        NegBodyText("The word for \"no\" in Palestinian Arabic is:")
        Spacer(modifier = Modifier.height(4.dp))
        NegBodyText("**لا — la / la2 — no**")
        Spacer(modifier = Modifier.height(8.dp))
        NegBodyText("Examples:")
        NegBodyText("• Do you want tea? — **la, shukran — no, thank you**")
        NegBodyText("• Is this the market? — **la, mish hawn — no, not here**")

        NegSectionHeader("Negating Nouns and Adjectives — مش (mish)")
        NegBodyText("To say something is NOT a noun or NOT an adjective, use **مش (mish)** before it.")
        Spacer(modifier = Modifier.height(4.dp))
        NegBodyText("Pattern: مش (mish) + noun/adjective")
        Spacer(modifier = Modifier.height(8.dp))
        NegBodyText("Examples:")
        NegBodyText("• **مش كتاب — mish ktab — not a book**")
        NegBodyText("• **مش كبير — mish kbir — not big**")
        NegBodyText("• **أنا مش تعبان — ana mish ta3ban — I am not tired**")
        NegBodyText("• **هاد مش بيتنا — had mish betna — this is not our house**")
        NegBodyText("• **هي مش طالبة — hiyye mish talbe — she is not a student**")
        Spacer(modifier = Modifier.height(8.dp))
        NegBodyText("مش (mish) can also appear at the end for emphasis:")
        NegBodyText("• **هاد صح مش — had sa7 mish — this is correct, isn't it?** (tag question)")
        Spacer(modifier = Modifier.height(8.dp))
        NegBodyText("**Variations of mish:**")
        NegBodyText("• **mesh** — the same word مش, just spelled with e. Common in Lebanese arabizi (and Egyptian). Your teacher's spelling: **ana mesh ta3baane — I'm not tired** (f).")
        NegBodyText("• **مو — mu / muu** — Syrian (Damascus), also Iraqi and Gulf; some Lebanese use it too. Works exactly like mish (before nouns, adjectives, places): **ana mu ta3baan — I'm not tired** · **haada mu ktaabi — this isn't my book** · **mu hon — not here**.")

        NegSectionHeader("Negating Verbs — the ما...ش (ma...sh) Circumfix")
        NegBodyText("In Palestinian Arabic, verbs are negated using a two-part circumfix: ما (ma) before the verb and ش (-sh) attached at the end.")
        Spacer(modifier = Modifier.height(4.dp))
        NegBodyText("Pattern: ما (ma) + verb + ش (sh)")
        Spacer(modifier = Modifier.height(8.dp))
        NegBodyText("Present tense examples:")
        NegBodyText("• بحكي (b7ki, I speak) → **ما بحكيش — ma b7kish — I don't speak**")
        NegBodyText("• بعرف (ba3ref, I know) → **ما بعرفش — ma ba3refsh — I don't know**")
        NegBodyText("• بدّي (baddi, I want) → **ما بدّيش — ma baddish — I don't want**")
        NegBodyText("• بياكل (biyakel, he eats) → **ما بياكلش — ma biyakelsh — he doesn't eat**")
        NegBodyText("• بتفهم (btifham, you understand) → **ما بتفهمش — ma btifhamsh — you don't understand**")
        Spacer(modifier = Modifier.height(8.dp))
        NegBodyText("Past tense examples:")
        NegBodyText("• رحت (ru7t, I went) → **ما رحتش — ma ru7tish — I didn't go**")
        NegBodyText("• أكل (akal, he ate) → **ما أكلش — ma akalsh — he didn't eat**")
        NegBodyText("• شفت (shift, I saw) → **ما شفتش — ma shiftish — I didn't see**")
        NegBodyText("• جيت (jiit, you came) → **ما جيتش — ma jiitish — you didn't come**")
        Spacer(modifier = Modifier.height(8.dp))
        NegBodyText("Note: the ما...ش circumfix is the standard colloquial form in Palestinian (and Jordanian) Arabic. ما alone is normal in Lebanese and Syrian — see the next section.")

        NegSectionHeader("Lebanese and Syrian: ma Without -sh")
        NegBodyText("Yes — what your teacher does is the norm in Lebanese (Beirut and most of Lebanon) and Syrian: just **ما ma** + the regular verb, no ش at the end. The -sh ending is Palestinian/Jordanian (also heard in some southern and rural Lebanese areas).")
        Spacer(modifier = Modifier.height(4.dp))
        NegBodyText("Pattern (Lebanese/Syrian): ما (ma) + verb")
        Spacer(modifier = Modifier.height(8.dp))
        NegBodyText("Palestinian → Lebanese:")
        NegBodyText("• ma ba3refsh → **ما بعرف — ma ba3ref — I don't know**")
        NegBodyText("• ma baddish → **ما بدّي — ma baddi — I don't want**")
        NegBodyText("• ma fhimtish → **ما فهمت — ma fhemet — I didn't understand**")
        NegBodyText("• ma akalsh → **ما أكل — ma 2akal — he didn't eat**")
        NegBodyText("• ma shuftish → **ما شفت — ma shefet — I didn't see**")
        NegBodyText("• ma 3indish → **ما عندي — ma 3endi — I don't have**")
        Spacer(modifier = Modifier.height(8.dp))
        NegBodyText("With participles Lebanese use mish/mesh: **mesh faahem — I don't get it** (m). With the future both are heard: **mesh ra7 rou7 / ma ra7 rou7 — I'm not going to go**.")

        NegSectionHeader("Still / Still Not — ba3dni, lissa")
        NegBodyText("**بعدني — ba3dni** (Lebanese often **ba3dne**) **— I'm still**. It's بعد ba3d + a pronoun ending, like Hebrew עוד/עודני:")
        NegBodyText("**ba3dni** (I) · **ba3dak** (you m) · **ba3dik** (you f) · **ba3do** (he) · **ba3da** (she) · **ba3dna** (we) · **ba3dkon** (you pl) · **ba3don** (they)")
        Spacer(modifier = Modifier.height(4.dp))
        NegBodyText("• **بعدني هون — ba3dni hon — I'm still here**")
        NegBodyText("• **بعدو نايم — ba3do naayem — he's still asleep**")
        NegBodyText("• **بعدها عم تشتّي — ba3da 3am tshatte — it's still raining** (Leb; ba3da = she, because ed-dinya, the weather, is feminine)")
        Spacer(modifier = Modifier.height(8.dp))
        NegBodyText("Still + negation = not yet / still haven't:")
        NegBodyText("• **بعدني ما شفت هالفيلم — ba3dni ma shefet hal-film — I still haven't seen this film** (Lebanese)")
        NegBodyText("• **لسّه ما شفتش هالفيلم — lissa ma shuftish hal-film** — same, Palestinian (لسّه lissa = still / not yet)")
        NegBodyText("• Palestinian also: **ba3dni ma shuftish hal-film**")
        Spacer(modifier = Modifier.height(8.dp))

        NegBodyText("**ba3d vs ba3dni — what's the difference?**")
        NegBodyText("**بعد — ba3d** (no ending) is an adverb, \"yet / still\". It never changes and usually comes at the END, or alone as an answer (mainly Lebanese/Syrian):")
        NegBodyText("• **ما أكلت الغدا بعد — ma akalt el-ghada ba3d — I haven't eaten lunch yet**")
        NegBodyText("• **أكلت الغدا ولّا بعد؟ — akalt el-ghada walla ba3d? — Have you eaten lunch yet?** (lit. \"…or still not?\") — your example is right")
        NegBodyText("• Answer: **لأ، بعد — la2, ba3d — No, not yet.**  (Palestinian: akalt willa **lissa**? — la2, **lissa**)")
        Spacer(modifier = Modifier.height(4.dp))
        NegBodyText("**بعدني — ba3dni** = ba3d + -ni, \"I am still\". Here the PERSON is the subject, so it takes a pronoun ending (ba3dak, ba3da, ba3don…) and comes at the START:")
        NegBodyText("• **بعدني ما أكلت الغدا — ba3dni ma akalt el-ghada — I still haven't eaten lunch** (stress on \"I'm still…\")")
        NegBodyText("• **بعدني جوعان — ba3dni joo3aan — I'm still hungry**  ·  **بعدها بالشغل — ba3da bish-shughl — she's still at work**")
        NegBodyText("ba3d alone can't say WHO is still — for that you need the ending: ba3dni, ba3do, ba3dna…")
        Spacer(modifier = Modifier.height(4.dp))
        NegBodyText("\"I still haven't eaten lunch\" — four natural ways:")
        NegBodyText("• Lebanese: **ba3dni ma akalt el-ghada** / **ma akalt el-ghada ba3d**")
        NegBodyText("• Palestinian: **lissa ma akaltish el-ghada** / **ba3dni ma akaltish el-ghada**")
        NegBodyText("Hebrew: ba3d at the end ≈ עוד לא אכלתי / \"…עדיין?\"; ba3dni ≈ אני עדיין (לא אכלתי).")
        NegBodyText("Don't mix it up with the other meanings of بعد ba3d: **after** — **ba3d el-ghada — after lunch**; **more / else** — **ba3d shi? — anything else?**")
        Spacer(modifier = Modifier.height(4.dp))
        NegBodyText("Careful: بعد ما ba3d ma + verb can also mean \"after (doing)\": **ba3d ma 2akalna — after we ate**. Context tells them apart.")

        NegSectionHeader("Nothing, No One, Never, At All")
        NegBodyText("NOTHING")
        NegBodyText("• **ولا شي — wala shi — nothing** (literally \"not a thing\")")
        NegBodyText("• **ما شفت ولا شي — ma shift wala shi — I didn't see anything**")
        Spacer(modifier = Modifier.height(8.dp))
        NegBodyText("NO ONE")
        NegBodyText("• **محدّ — ma7ad — no one / nobody**")
        NegBodyText("• **ولا حدا — wala 7ada — no one** (emphatic)")
        NegBodyText("• **محدّ هون — ma7ad hawn — there's no one here**")
        Spacer(modifier = Modifier.height(8.dp))
        NegBodyText("NOWHERE / ANYWHERE")
        NegBodyText("• **ولا محلّ — wala ma7all — nowhere** (literally \"not a place\"); Lebanese also **ولا مطرح — wala maTra7**")
        NegBodyText("• Wein raayi7? — **wala ma7all** — Where are you going? — Nowhere.")
        NegBodyText("• **ما رحتش ولا محلّ — ma ru7tish wala ma7all — I didn't go anywhere** (Leb: **ma re7et wala maTra7**)")
        NegBodyText("  With a negative verb, \"anywhere\" = wala ma7all — the same double negation as wala shi and wala 7ada.")
        NegBodyText("• Neutral, less emphatic: **ما رحتش على أيّ محلّ — ma ru7tish 3ala ayy ma7all — I didn't go anywhere**")
        NegBodyText("• Without a negative, \"anywhere\" = **أيّ محلّ — ayy ma7all** (any place): **bruu7 ma3ak 3ala ayy ma7all — I'll go with you anywhere**")
        NegBodyText("• **وين ما كان — wein ma kaan — anywhere / wherever**: **u23od wein ma kaan — sit anywhere**")
        NegBodyText("Compare: **كل محلّ — kull ma7all — everywhere**  ·  **شي محلّ — shi ma7all — somewhere**. Commonly heard; dictionary confirmation for these phrases was thin.")
        Spacer(modifier = Modifier.height(8.dp))
        NegBodyText("NEVER")
        NegBodyText("• **أبداً — abadan — never / not at all**")
        NegBodyText("• **ما رحتش أبداً — ma ru7tish abadan — I never went**")
        NegBodyText("• **مش أبداً — mish abadan — not at all**")
        NegBodyText("• **قطّ — qaTT / 2aTT — ever, never** (after a negative; formal / MSA-flavoured, also heard in speech): **ma shefto 2aTT — I've never seen him**. Don't confuse with **قطّة — 2aTTa — cat**.")
        Spacer(modifier = Modifier.height(8.dp))
        NegBodyText("AT ALL — بالمرّة (bil-marra)")
        NegBodyText("• **بالمرّة — bil-marra** (Leb **bel-marra**) **— at all** (with a negative) / **completely, totally** (without one)")
        NegBodyText("• **ما بحبّه بالمرّة — ma b7ebbo bel-marra — I don't like it at all** (Leb; Pal: ma b7ibbuush bil-marra)")
        NegBodyText("• **مش منيح بالمرّة — mish mnii7 bil-marra — not good at all**")
        NegBodyText("• **ما فهمت شي بالمرّة — ma fhemet shi bel-marra — I didn't understand anything at all**")
        NegBodyText("• Without a negative: **نسيت بالمرّة — nsiit bil-marra — I completely forgot**")
        NegBodyText("bil-marra = bi + el-marra (\"in the one time / all at once\"). It works like abadan after a negative, but sounds more everyday, especially in Lebanese and Syrian. Common usage, not confirmed by a dictionary source.")

        NegSectionHeader("Double Negation")
        NegBodyText("Palestinian Arabic (like many spoken dialects) uses double negation naturally — it is grammatically correct and does not cancel out.")
        Spacer(modifier = Modifier.height(4.dp))
        NegBodyText("• **ما شفتش ولا حدا — ma shiftish wala 7ada — I didn't see anyone**")
        NegBodyText("• **ما عندي ولا شي — ma 3indi wala shi — I don't have anything**")
        NegBodyText("• **ما بحكيش أبداً — ma b7kish abadan — I never speak / I don't speak at all**")
        NegBodyText("• **ما بدّي ولا شي بالمرّة — ma baddi wala shi bel-marra — I don't want anything at all** (Leb)")

        NegSectionHeader("Quick Reference")
        NegBodyText("**لا (la)** — No")
        NegBodyText("**مش (mish / mesh)** — Not (before nouns/adjectives); Syrian: **مو (mu)**")
        NegBodyText("**ما...ش (ma...sh)** — Verb negation circumfix (Palestinian); Lebanese/Syrian: **ما (ma)** alone")
        NegBodyText("**بعدني ما... (ba3dni ma...)** / **لسّه ما... (lissa ma...)** — Still haven't / not yet")
        NegBodyText("**ما ... بعد (ma ... ba3d)** — not ... yet  ·  **لأ، بعد (la2, ba3d)** — not yet! (Leb/Syr answer)")
        NegBodyText("**ولا شي (wala shi)** — Nothing")
        NegBodyText("**محدّ (ma7ad)** — No one")
        NegBodyText("**ولا محلّ (wala ma7all)** — Nowhere / not anywhere  ·  **أيّ محلّ / وين ما كان (ayy ma7all / wein ma kaan)** — Anywhere")
        NegBodyText("**أبداً (abadan)** — Never")
        NegBodyText("**بالمرّة (bil-marra / bel-marra)** — At all (with a negative) / completely")
        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
private fun NegSectionHeader(text: String) {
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
private fun NegBodyText(text: String) {
    Text(
        text = richText(text),
        style = MaterialTheme.typography.bodyMedium,
        modifier = Modifier.padding(vertical = 2.dp)
    )
}
