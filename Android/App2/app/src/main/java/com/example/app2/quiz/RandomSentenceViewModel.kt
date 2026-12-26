package com.example.app2.quiz

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.app2.data.model.ExplainedSentence
import com.example.app2.data.repository.SentenceRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class RandomSentenceViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = SentenceRepository(application)

    /** Empty while the sentences are loading. */
    private val _sentences = MutableStateFlow<List<ExplainedSentence>>(emptyList())
    val sentences: StateFlow<List<ExplainedSentence>> = _sentences.asStateFlow()

    private val _levels = MutableStateFlow(SentenceDeck.LEVELS.toSet())
    val levels: StateFlow<Set<String>> = _levels.asStateFlow()

    /** Null while the levels are being chosen. */
    private val _deck = MutableStateFlow<SentenceDeck?>(null)
    val deck: StateFlow<SentenceDeck?> = _deck.asStateFlow()

    init {
        viewModelScope.launch {
            _sentences.value = withContext(Dispatchers.IO) { repository.sentences }
        }
    }

    fun toggleLevel(level: String) = _levels.update { if (level in it) it - level else it + level }

    fun start() {
        if (_levels.value.isEmpty() || _sentences.value.isEmpty()) return
        _deck.value = SentenceDeck.ofLevels(_sentences.value, _levels.value)
    }

    fun chooseLevels() {
        _deck.value = null
    }

    fun another() = _deck.update { it?.another() }

    fun showExplanation() = _deck.update { it?.showExplanation() }
}
