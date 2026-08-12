package com.example.wordpuzzlegame.ui


data class LevelSelectUiState(
    val unlockedLevel: Int = 1,
    val completedLevels: Set<Int> = emptySet(),
    val score: Int = 0
)