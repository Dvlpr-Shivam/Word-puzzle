# Word Puzzle Game

A production-style Wordscapes-inspired Android assessment project built with Kotlin and Jetpack Compose.

## Stack

- Kotlin 2.3.21
- Jetpack Compose
- Material 3
- MVVM
- StateFlow
- SavedStateHandle
- Navigation Compose 2.9.8
- Custom Canvas + pointer input for the letter wheel
- 20 structured levels
- Android API 24+ / compileSdk 37
- Java 17

## Architecture

The project keeps gameplay state inside `GameViewModel` and exposes one immutable `GameUiState` through `StateFlow`.

UI responsibilities:
- Draw the crossword area.
- Draw the circular wheel.
- Track continuous touch movement.
- Animate visual state.

ViewModel responsibilities:
- Validate words.
- Mark solved words.
- Track score and bonus words.
- Handle pause/resume.
- Handle level completion.
- Restore the active level through `SavedStateHandle`.

## Gesture handling

The wheel uses Compose `pointerInput` and `Canvas`.

1. Finger down finds the closest letter.
2. Pointer movement continuously checks the nearest wheel position.
3. New letters are appended only once.
4. Selected letters are connected by a dynamic line.
5. Finger up sends the generated word to the ViewModel.
6. The ViewModel validates the word and updates UI state.

This separation keeps gesture mechanics in the UI layer while keeping game rules testable and independent.

## Level data

All 20 levels are stored as structured Kotlin data in:

`data/LevelRepository.kt`

Each level contains:
- level ID
- wheel letters
- target words
- bonus words

This can later be replaced by JSON, Room, or a remote content service without changing the game UI.

## Navigation

The app has three destinations:

`Home -> Level Select -> Gameplay`

Pause and completion are overlays inside Gameplay instead of separate destinations. This prevents duplicate Gameplay destinations from accumulating on the back stack.

System back from Gameplay returns to Level Select, and state remains owned by the ViewModel.

## Run

Open the project in a recent Android Studio with JDK 17 and let Gradle sync.

Then run:

`./gradlew assembleDebug`

The debug APK will be generated under:

`app/build/outputs/apk/debug/app-debug.apk`
