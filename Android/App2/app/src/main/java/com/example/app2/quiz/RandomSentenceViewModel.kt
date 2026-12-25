package com.example.app2.quiz

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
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

    /** Null while the sentences are loading. */
    private val _deck = MutableStateFlow<SentenceDeck?>(null)
    val deck: StateFlow<SentenceDeck?> = _deck.asStateFlow()

    init {
        viewModelScope.launch {
            _deck.value = withContext(Dispatchers.IO) { SentenceDeck.of(repository.sentences) }
        }
    }

    fun another() = _deck.update { it?.another() }

    fun showExplanation() = _deck.update { it?.showExplanation() }
}
