package com.flashcard.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.flashcard.app.data.model.Flashcard
import com.flashcard.app.data.repository.FlashcardRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class FlashcardViewModel(private val repository: FlashcardRepository) : ViewModel() {

    private val _flashcards = MutableStateFlow<List<Flashcard>>(emptyList())
    val flashcards: StateFlow<List<Flashcard>> = _flashcards

    private val _currentCardIndex = MutableStateFlow(0)
    val currentCardIndex: StateFlow<Int> = _currentCardIndex

    private val _isFlipped = MutableStateFlow(false)
    val isFlipped: StateFlow<Boolean> = _isFlipped

    fun loadFlashcards(deckId: Long) {
        viewModelScope.launch {
            repository.getFlashcardsByDeck(deckId).collect { cards ->
                _flashcards.value = cards
                _currentCardIndex.value = 0
                _isFlipped.value = false
            }
        }
    }

    fun createFlashcard(deckId: Long, question: String, answer: String) {
        viewModelScope.launch {
            val flashcard = Flashcard(deckId = deckId, question = question, answer = answer)
            repository.insertFlashcard(flashcard)
        }
    }

    fun updateFlashcard(flashcard: Flashcard) {
        viewModelScope.launch {
            repository.updateFlashcard(flashcard)
        }
    }

    fun deleteFlashcard(flashcard: Flashcard) {
        viewModelScope.launch {
            repository.deleteFlashcard(flashcard)
        }
    }

    fun flipCard() {
        _isFlipped.value = !_isFlipped.value
    }

    fun nextCard() {
        if (_currentCardIndex.value < _flashcards.value.size - 1) {
            _currentCardIndex.value += 1
            _isFlipped.value = false
        }
    }

    fun previousCard() {
        if (_currentCardIndex.value > 0) {
            _currentCardIndex.value -= 1
            _isFlipped.value = false
        }
    }

    fun markCardCorrect() {
        val cards = _flashcards.value
        if (cards.isNotEmpty() && _currentCardIndex.value < cards.size) {
            val currentCard = cards[_currentCardIndex.value]
            val updated = currentCard.copy(
                timesStudied = currentCard.timesStudied + 1,
                timesCorrect = currentCard.timesCorrect + 1
            )
            updateFlashcard(updated)
        }
    }

    fun markCardIncorrect() {
        val cards = _flashcards.value
        if (cards.isNotEmpty() && _currentCardIndex.value < cards.size) {
            val currentCard = cards[_currentCardIndex.value]
            val updated = currentCard.copy(timesStudied = currentCard.timesStudied + 1)
            updateFlashcard(updated)
        }
    }
}
