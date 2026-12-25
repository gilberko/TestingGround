package com.example.app2.data.model

import kotlinx.serialization.Serializable

@Serializable
data class ExplainedVerb(
    val form: String,
    val infinitive: String,
    val tense: String,
    val why: String
)

/** [from] opens up a contraction ("a + o" for "ao"); empty when [form] is not one. */
@Serializable
data class ExplainedWord(
    val form: String,
    val from: String = "",
    val why: String
)

/** In a form, " ... " marks words that are separated in the sentence. */
@Serializable
data class ExplainedSentence(
    val id: Int,
    val level: String,
    val pt: String,
    val en: String,
    val verbs: List<ExplainedVerb> = emptyList(),
    val prepositions: List<ExplainedWord> = emptyList(),
    val conjunctions: List<ExplainedWord> = emptyList(),
    val note: String = ""
)
