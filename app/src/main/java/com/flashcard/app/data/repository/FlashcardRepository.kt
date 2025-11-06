package com.flashcard.app.data.repository

import com.flashcard.app.data.dao.DeckDao
import com.flashcard.app.data.dao.FlashcardDao
import com.flashcard.app.data.model.Deck
import com.flashcard.app.data.model.DeckWithCards
import com.flashcard.app.data.model.Flashcard
import kotlinx.coroutines.flow.Flow

class FlashcardRepository(
    private val deckDao: DeckDao,
    private val flashcardDao: FlashcardDao
) {
    fun getAllDecks(): Flow<List<Deck>> = deckDao.getAllDecks()

    fun getAllDecksWithCards(): Flow<List<DeckWithCards>> = deckDao.getAllDecksWithCards()

    fun getDeckWithCards(deckId: Long): Flow<DeckWithCards?> = deckDao.getDeckWithCards(deckId)

    fun getFlashcardsByDeck(deckId: Long): Flow<List<Flashcard>> = flashcardDao.getFlashcardsByDeck(deckId)

    fun getCardCount(deckId: Long): Flow<Int> = flashcardDao.getCardCount(deckId)

    suspend fun insertDeck(deck: Deck): Long = deckDao.insert(deck)

    suspend fun updateDeck(deck: Deck) = deckDao.update(deck)

    suspend fun deleteDeck(deck: Deck) = deckDao.delete(deck)

    suspend fun insertFlashcard(flashcard: Flashcard): Long = flashcardDao.insert(flashcard)

    suspend fun updateFlashcard(flashcard: Flashcard) = flashcardDao.update(flashcard)

    suspend fun deleteFlashcard(flashcard: Flashcard) = flashcardDao.delete(flashcard)
}
