package com.example.wordpuzzlegame.ui

data class GridWord(
    val word: String,
    val row: Int,
    val col: Int,
    val horizontal: Boolean,
    val solved: Boolean = false
)

/*data class GameUiState(
    val levelId: Int = 1,
    val letters: List<Char> = emptyList(),
    val words: List<GridWord> = emptyList(),
    val selectedIndexes: List<Int> = emptyList(),
    val currentWord: String = "",
    val bonusWords: Set<String> = emptySet(),
    val foundBonusWords: Set<String> = emptySet(),
    val score: Int = 0,
    val isInvalid: Boolean = false,
    val isCompleted: Boolean = false,
    val isPaused: Boolean = false
)*/
data class GameUiState(
    val levelId: Int = 1,
    val unlockedLevel: Int = 1,
    val completedLevels: Set<Int> = emptySet(),
    val letters: List<Char> = emptyList(),
    val words: List<GridWord> = emptyList(),
    val selectedIndexes: List<Int> = emptyList(),
    val currentWord: String = "",
    val bonusWords: Set<String> = emptySet(),
    val foundBonusWords: Set<String> = emptySet(),
    val score: Int = 0,
    val isInvalid: Boolean = false,
    val isCompleted: Boolean = false,
    val isPaused: Boolean = false
)
