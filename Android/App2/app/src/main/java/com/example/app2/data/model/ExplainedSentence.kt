package com.example.app2.data.model

import kotlinx.serialization.Serializable

@Serializable
data class ExplainedVerb(
    val form: String,
    val infinitive: String,
    val meaning: String,
    val tense: String,
    val why: String
)

/** [singular] includes the article, which shows the gender: "o livro", "a casa". */
@Serializable
data class ExplainedNoun(
    val form: String,
    val singular: String,
    val gender: String,
    val meaning: String
)

/** [masculine] is the masculine singular, the form given in dictionaries. */
@Serializable
data class ExplainedAdjective(
    val form: String,
    val masculine: String,
    val meaning: String,
    val why: String
)

@Serializable
data class ExplainedAdverb(
    val form: String,
    val type: String,
    val meaning: String
)

@Serializable
data class ExplainedConjunction(
    val form: String,
    val meaning: String,
    val type: String,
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
    val nouns: List<ExplainedNoun> = emptyList(),
    val adjectives: List<ExplainedAdjective> = emptyList(),
    val adverbs: List<ExplainedAdverb> = emptyList(),
    val prepositions: List<ExplainedWord> = emptyList(),
    val conjunctions: List<ExplainedConjunction> = emptyList(),
    val note: String = ""
)
