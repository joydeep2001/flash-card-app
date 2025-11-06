package com.flashcard.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.flashcard.app.data.repository.FlashcardRepository

class ViewModelFactory(
    private val repository: FlashcardRepository
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {
            modelClass.isAssignableFrom(DeckViewModel::class.java) -> {
                DeckViewModel(repository) as T
            }
            modelClass.isAssignableFrom(FlashcardViewModel::class.java) -> {
                FlashcardViewModel(repository) as T
            }
            else -> throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}
