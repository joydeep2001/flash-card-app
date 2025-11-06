package com.flashcard.app.data.dao

import androidx.room.*
import com.flashcard.app.data.model.Deck
import com.flashcard.app.data.model.DeckWithCards
import kotlinx.coroutines.flow.Flow

@Dao
interface DeckDao {
    @Query("SELECT * FROM decks ORDER BY updatedAt DESC")
    fun getAllDecks(): Flow<List<Deck>>

    @Query("SELECT * FROM decks WHERE id = :deckId")
    fun getDeckById(deckId: Long): Flow<Deck?>

    @Transaction
    @Query("SELECT * FROM decks WHERE id = :deckId")
    fun getDeckWithCards(deckId: Long): Flow<DeckWithCards?>

    @Transaction
    @Query("SELECT * FROM decks ORDER BY updatedAt DESC")
    fun getAllDecksWithCards(): Flow<List<DeckWithCards>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(deck: Deck): Long

    @Update
    suspend fun update(deck: Deck)

    @Delete
    suspend fun delete(deck: Deck)

    @Query("DELETE FROM decks WHERE id = :deckId")
    suspend fun deleteById(deckId: Long)
}
