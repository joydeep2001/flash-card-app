package com.flashcard.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.flashcard.app.data.database.FlashcardDatabase
import com.flashcard.app.data.repository.FlashcardRepository
import com.flashcard.app.ui.navigation.FlashcardNavigation
import com.flashcard.app.ui.theme.FlashCardAppTheme
import com.flashcard.app.ui.viewmodel.DeckViewModel
import com.flashcard.app.ui.viewmodel.FlashcardViewModel
import com.flashcard.app.ui.viewmodel.ViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val database = FlashcardDatabase.getDatabase(applicationContext)
        val repository = FlashcardRepository(
            deckDao = database.deckDao(),
            flashcardDao = database.flashcardDao()
        )
        val viewModelFactory = ViewModelFactory(repository)

        setContent {
            FlashCardAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    val deckViewModel: DeckViewModel = viewModel(factory = viewModelFactory)
                    val flashcardViewModel: FlashcardViewModel = viewModel(factory = viewModelFactory)

                    FlashcardNavigation(
                        navController = navController,
                        deckViewModel = deckViewModel,
                        flashcardViewModel = flashcardViewModel
                    )
                }
            }
        }
    }
}
