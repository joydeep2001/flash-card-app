package com.flashcard.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.flashcard.app.data.model.Deck
import com.flashcard.app.data.model.DeckWithCards
import com.flashcard.app.data.repository.FlashcardRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class DeckViewModel(private val repository: FlashcardRepository) : ViewModel() {

    val decksWithCards: StateFlow<List<DeckWithCards>> = repository.getAllDecksWithCards()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    private val _selectedDeck = MutableStateFlow<DeckWithCards?>(null)
    val selectedDeck: StateFlow<DeckWithCards?> = _selectedDeck

    fun loadDeck(deckId: Long) {
        viewModelScope.launch {
            repository.getDeckWithCards(deckId).collect { deck ->
                _selectedDeck.value = deck
            }
        }
    }

    fun createDeck(name: String, description: String = "") {
        viewModelScope.launch {
            val deck = Deck(name = name, description = description)
            repository.insertDeck(deck)
        }
    }

    fun updateDeck(deck: Deck) {
        viewModelScope.launch {
            repository.updateDeck(deck.copy(updatedAt = System.currentTimeMillis()))
        }
    }

    fun deleteDeck(deck: Deck) {
        viewModelScope.launch {
            repository.deleteDeck(deck)
        }
    }
}
