package com.flashcard.app.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.flashcard.app.ui.screen.CardListScreen
import com.flashcard.app.ui.screen.DeckListScreen
import com.flashcard.app.ui.screen.StudyScreen
import com.flashcard.app.ui.viewmodel.DeckViewModel
import com.flashcard.app.ui.viewmodel.FlashcardViewModel

sealed class Screen(val route: String) {
    object DeckList : Screen("deck_list")
    object CardList : Screen("card_list/{deckId}") {
        fun createRoute(deckId: Long) = "card_list/$deckId"
    }
    object Study : Screen("study/{deckId}") {
        fun createRoute(deckId: Long) = "study/$deckId"
    }
}

@Composable
fun FlashcardNavigation(
    navController: NavHostController,
    deckViewModel: DeckViewModel,
    flashcardViewModel: FlashcardViewModel
) {
    NavHost(navController = navController, startDestination = Screen.DeckList.route) {
        composable(Screen.DeckList.route) {
            val decksWithCards by deckViewModel.decksWithCards.collectAsState()

            DeckListScreen(
                decks = decksWithCards,
                onDeckClick = { deckId ->
                    deckViewModel.loadDeck(deckId)
                    navController.navigate(Screen.CardList.createRoute(deckId))
                },
                onCreateDeck = { name, description ->
                    deckViewModel.createDeck(name, description)
                },
                onDeleteDeck = { deckId ->
                    decksWithCards.find { it.deck.id == deckId }?.let { deckWithCards ->
                        deckViewModel.deleteDeck(deckWithCards.deck)
                    }
                }
            )
        }

        composable(
            route = Screen.CardList.route,
            arguments = listOf(navArgument("deckId") { type = NavType.LongType })
        ) { backStackEntry ->
            val deckId = backStackEntry.arguments?.getLong("deckId") ?: return@composable
            val selectedDeck by deckViewModel.selectedDeck.collectAsState()

            CardListScreen(
                deckWithCards = selectedDeck,
                onBackClick = { navController.popBackStack() },
                onStudyClick = { studyDeckId ->
                    flashcardViewModel.loadFlashcards(studyDeckId)
                    navController.navigate(Screen.Study.createRoute(studyDeckId))
                },
                onCreateCard = { cardDeckId, question, answer ->
                    flashcardViewModel.createFlashcard(cardDeckId, question, answer)
                },
                onDeleteCard = { flashcard ->
                    flashcardViewModel.deleteFlashcard(flashcard)
                }
            )
        }

        composable(
            route = Screen.Study.route,
            arguments = listOf(navArgument("deckId") { type = NavType.LongType })
        ) {
            val flashcards by flashcardViewModel.flashcards.collectAsState()
            val currentIndex by flashcardViewModel.currentCardIndex.collectAsState()
            val isFlipped by flashcardViewModel.isFlipped.collectAsState()

            StudyScreen(
                flashcards = flashcards,
                currentIndex = currentIndex,
                isFlipped = isFlipped,
                onBackClick = { navController.popBackStack() },
                onFlipCard = { flashcardViewModel.flipCard() },
                onNextCard = { flashcardViewModel.nextCard() },
                onPreviousCard = { flashcardViewModel.previousCard() },
                onMarkCorrect = { flashcardViewModel.markCardCorrect() },
                onMarkIncorrect = { flashcardViewModel.markCardIncorrect() }
            )
        }
    }
}
