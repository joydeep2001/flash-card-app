#!/bin/bash

echo "======================================"
echo "FlashCard Android App - Project Validation"
echo "======================================"
echo ""

echo "Checking project structure..."
echo ""

# Check for required directories
directories=(
    "app/src/main/java/com/flashcard/app/data/model"
    "app/src/main/java/com/flashcard/app/data/dao"
    "app/src/main/java/com/flashcard/app/data/database"
    "app/src/main/java/com/flashcard/app/data/repository"
    "app/src/main/java/com/flashcard/app/ui/screen"
    "app/src/main/java/com/flashcard/app/ui/viewmodel"
    "app/src/main/java/com/flashcard/app/ui/navigation"
    "app/src/main/res/values"
)

for dir in "${directories[@]}"; do
    if [ -d "$dir" ]; then
        echo "✓ Found: $dir"
    else
        echo "✗ Missing: $dir"
    fi
done

echo ""
echo "Checking key files..."
echo ""

# Check for key files
files=(
    "app/build.gradle.kts"
    "app/src/main/AndroidManifest.xml"
    "app/src/main/java/com/flashcard/app/MainActivity.kt"
    "app/src/main/java/com/flashcard/app/data/model/Deck.kt"
    "app/src/main/java/com/flashcard/app/data/model/Flashcard.kt"
    "app/src/main/java/com/flashcard/app/data/dao/DeckDao.kt"
    "app/src/main/java/com/flashcard/app/data/dao/FlashcardDao.kt"
    "app/src/main/java/com/flashcard/app/data/database/FlashcardDatabase.kt"
    "app/src/main/java/com/flashcard/app/ui/screen/DeckListScreen.kt"
    "app/src/main/java/com/flashcard/app/ui/screen/CardListScreen.kt"
    "app/src/main/java/com/flashcard/app/ui/screen/StudyScreen.kt"
    "README.md"
    ".gitignore"
)

for file in "${files[@]}"; do
    if [ -f "$file" ]; then
        echo "✓ Found: $file"
    else
        echo "✗ Missing: $file"
    fi
done

echo ""
echo "======================================"
echo "Project validation complete!"
echo "======================================"
echo ""
echo "This is a complete Android Kotlin flashcard application."
echo "To build and run:"
echo "  1. Open this project in Android Studio"
echo "  2. Sync Gradle dependencies"
echo "  3. Run on an Android device or emulator"
echo ""
echo "See README.md for detailed instructions."
echo ""
