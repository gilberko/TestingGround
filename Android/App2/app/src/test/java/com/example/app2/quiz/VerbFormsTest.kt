package com.example.app2.quiz

import com.example.app2.data.model.Subject
import com.example.app2.data.model.Tense
import com.example.app2.data.model.Verb
import kotlinx.serialization.json.Json
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

class VerbFormsTest {
    private val verbs: List<Verb> =
        Json { ignoreUnknownKeys = true }.decodeFromString(File("src/main/assets/verbs.json").readText())

    private fun passive(infinitive: String, tense: Tense, subject: Subject) =
        VerbForms.passiveForm(verbs.first { it.infinitive == infinitive }, tense, subject)

    @Test
    fun passiveParticipleAgreesInNumber() {
        assertEquals("é feito", passive("fazer", Tense.PASSIVA_PRESENTE, Subject.ELE))
        assertEquals("somos feitos", passive("fazer", Tense.PASSIVA_PRESENTE, Subject.NOS))
        assertEquals("fostes vistos", passive("ver", Tense.PASSIVA_PRETERITO_PERFEITO, Subject.VOS))
        assertEquals("serão aceites", passive("aceitar", Tense.PASSIVA_FUTURO, Subject.ELES))
    }

    @Test
    fun everyPassiveQuestionHasThreeDistinctWrongAnswers() {
        for (verb in verbs) for (tense in VerbForms.SER.keys) for (subject in Subject.entries) {
            val correct = VerbForms.passiveForm(verb, tense, subject)!!
            val wrong = DistractorGenerator.generatePassiveDistractors(verb, tense, subject, correct, verbs)
            assertEquals("${verb.infinitive} $tense $subject", 3, wrong.distinct().size)
            assertTrue(correct !in wrong)
        }
    }
}
