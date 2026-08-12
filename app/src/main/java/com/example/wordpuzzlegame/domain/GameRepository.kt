package com.example.wordpuzzlegame.domain

import com.example.wordpuzzlegame.data.GameProgress
import com.example.wordpuzzlegame.data.Level
import kotlinx.coroutines.flow.Flow


interface GameRepository {

    fun observeProgress(): Flow<GameProgress>

    suspend fun saveProgress(
        levelId: Int,
        score: Int,
        solvedWords: Set<String>,
        bonusWords: Set<String>
    )


    fun getLevel(levelId: Int): Level
    suspend fun completeLevel(
        levelId: Int
    )
}