# FlashCard Android App

A modern Android flashcard application built with Kotlin and Jetpack Compose.

## Features

- **Deck Management**: Create and organize flashcard decks with custom names and descriptions
- **Card Creation**: Add flashcards with questions and answers to your decks
- **Study Mode**: Interactive study session with card flipping animations
- **Progress Tracking**: Track how many times you've studied each card and your success rate
- **Material Design 3**: Clean, modern UI following Material Design guidelines
- **Local Storage**: All data persists locally using Room database

## Tech Stack

- **Language**: Kotlin
- **UI Framework**: Jetpack Compose
- **Architecture**: MVVM (Model-View-ViewModel)
- **Database**: Room (SQLite)
- **Navigation**: Jetpack Navigation Compose
- **Minimum SDK**: 24 (Android 7.0)
- **Target SDK**: 34 (Android 14)

## Project Structure

```
app/src/main/java/com/flashcard/app/
├── data/
│   ├── dao/              # Database access objects
│   ├── database/         # Room database configuration
│   ├── model/            # Data models
│   └── repository/       # Repository pattern implementation
├── ui/
│   ├── navigation/       # Navigation configuration
│   ├── screen/           # Compose screens
│   ├── theme/            # App theming
│   └── viewmodel/        # ViewModels for business logic
└── MainActivity.kt       # App entry point
```

## How to Build & Run

### Prerequisites
- Android Studio (Hedgehog 2023.1.1 or newer)
- JDK 17 or newer
- Android SDK with API level 34

### Steps

1. **Clone or download this project**

2. **Open in Android Studio**
   - Launch Android Studio
   - Select "Open an Existing Project"
   - Navigate to the project folder and click "OK"

3. **Sync Gradle**
   - Android Studio will automatically sync Gradle
   - Wait for the sync to complete

4. **Run the app**
   - Connect an Android device via USB (with USB debugging enabled)
   - OR start an Android emulator
   - Click the "Run" button (green play icon)
   - Select your device/emulator

## Usage Guide

### Creating a Deck
1. On the main screen, tap the "+" floating action button
2. Enter a deck name and optional description
3. Tap "Create"

### Adding Cards
1. Tap on a deck to open it
2. Tap the "+" floating action button
3. Enter the question and answer
4. Tap "Create"

### Studying Cards
1. Open a deck with cards
2. Tap the "Play" button (triangle icon)
3. Read the question and tap the card to reveal the answer
4. Mark your answer as correct or incorrect
5. Use "Next" and "Previous" buttons to navigate

### Deleting Items
- Tap the delete icon on any deck or card to remove it
- Deleting a deck will also delete all its cards

## Database Schema

### Decks Table
- `id`: Primary key (auto-generated)
- `name`: Deck name
- `description`: Optional description
- `createdAt`: Creation timestamp
- `updatedAt`: Last modification timestamp

### Flashcards Table
- `id`: Primary key (auto-generated)
- `deckId`: Foreign key to Decks table
- `question`: Card question
- `answer`: Card answer
- `createdAt`: Creation timestamp
- `timesStudied`: Number of times studied
- `timesCorrect`: Number of correct answers

## Customization

### Changing Colors
Edit `app/src/main/java/com/flashcard/app/ui/theme/Theme.kt` to customize the color scheme.

### Adding Features
Some ideas for future enhancements:
- Import/export decks as JSON
- Spaced repetition algorithm
- Card images and multimedia
- Search functionality
- Deck categories
- Study statistics and charts
- Cloud sync

## License

This project is open source and available for personal and educational use.

## Support

For issues or questions, please refer to the code documentation or Android development resources.
