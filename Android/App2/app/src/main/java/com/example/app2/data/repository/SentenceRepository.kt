package com.example.app2.data.repository

import android.content.Context
import com.example.app2.data.model.ExplainedSentence
import kotlinx.serialization.json.Json

class SentenceRepository(private val context: Context) {
    private val json = Json { ignoreUnknownKeys = true }

    val sentences: List<ExplainedSentence> by lazy {
        val text = context.assets.open("sentences.json").bufferedReader().use { it.readText() }
        json.decodeFromString(text)
    }
}
