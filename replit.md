# FlashCard Android Application

## Project Overview

This is a complete Android flashcard application built with Kotlin and Jetpack Compose. The app allows users to create flashcard decks, add cards with questions and answers, and study them with an interactive flip animation interface.

## Current State

The project is fully implemented and ready to be imported into Android Studio for building and running on Android devices or emulators. The codebase includes:

- Complete Room database implementation with Deck and Flashcard entities
- MVVM architecture with ViewModels and Repository pattern
- Three main screens: Deck List, Card List, and Study Mode
- Material Design 3 theming
- Navigation using Jetpack Navigation Compose
- Full CRUD operations for decks and flashcards
- Study progress tracking

## Recent Changes (November 6, 2025)

### Architecture & Project Setup
- Created Android project structure with Gradle build configuration
- Set up build.gradle.kts files for Android SDK 34 with Kotlin 1.9.0
- Configured Jetpack Compose with Material Design 3
- Added Room database dependencies with KSP for code generation
- Created proper AndroidManifest.xml and resource files

### Data Layer
- Implemented `Deck` entity with name, description, and timestamps
- Implemented `Flashcard` entity with foreign key to Deck, question/answer fields, and study statistics
- Created `DeckWithCards` relation for joining decks with their flashcards
- Built `DeckDao` and `FlashcardDao` with Flow-based reactive queries
- Set up `FlashcardDatabase` with singleton pattern
- Created `FlashcardRepository` for data access abstraction

### Business Logic
- Implemented `DeckViewModel` for deck management operations
- Implemented `FlashcardViewModel` for card management and study session state
- Created `ViewModelFactory` for dependency injection
- Added card flipping state management
- Implemented progress tracking (correct/incorrect answers)

### UI Layer
- Built `DeckListScreen` with deck creation dialog and deck cards display
- Built `CardListScreen` with card management and navigation to study mode
- Built `StudyScreen` with animated card flipping and progress tracking
- Implemented Material Design 3 theme with light and dark color schemes
- Created navigation graph with type-safe navigation arguments
- Added floating action buttons, dialogs, and card interactions

### Configuration
- Created .gitignore for Android projects
- Added comprehensive README.md with setup instructions
- Documented project structure and usage guide
- Added this replit.md for project memory

## Project Architecture

### Technology Stack
- **Language**: Kotlin
- **UI**: Jetpack Compose with Material Design 3
- **Architecture**: MVVM (Model-View-ViewModel)
- **Database**: Room (SQLite) with Kotlin Coroutines Flow
- **Navigation**: Jetpack Navigation Compose
- **Build**: Gradle with KSP for annotation processing

### Key Components

1. **Data Layer** (`data/`)
   - Models: Deck, Flashcard, DeckWithCards
   - DAOs: DeckDao, FlashcardDao
   - Database: FlashcardDatabase (Room)
   - Repository: FlashcardRepository

2. **UI Layer** (`ui/`)
   - Screens: DeckListScreen, CardListScreen, StudyScreen
   - ViewModels: DeckViewModel, FlashcardViewModel
   - Navigation: FlashcardNavigation with sealed Screen class
   - Theme: Material Design 3 color schemes

3. **Main Entry** (`MainActivity.kt`)
   - Sets up Compose, database, repository, and ViewModels
   - Initializes navigation

## How to Use This Project

Since Android apps cannot run directly in Replit (they require Android SDK and an emulator or device), follow these steps:

1. **Download/Clone the Project**: Get all the files from this Replit project

2. **Open in Android Studio**:
   - Install Android Studio (latest version)
   - Open the project folder
   - Let Gradle sync automatically

3. **Run the App**:
   - Connect an Android device with USB debugging enabled
   - OR create an Android emulator in Android Studio
   - Click "Run" to build and install the app

## User Preferences

- None specified yet

## Future Enhancement Ideas

- Spaced repetition algorithm for optimized learning
- Import/export decks (JSON/CSV)
- Images on flashcards
- Deck search and filtering
- Statistics dashboard
- Cloud backup/sync
- Multiple choice study mode
- Card shuffling option
