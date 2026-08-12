package com.example.wordpuzzlegame.domain

import com.example.wordpuzzlegame.data.GameProgress
import com.example.wordpuzzlegame.data.GameProgressStore
import com.example.wordpuzzlegame.data.Level
import com.example.wordpuzzlegame.data.LevelRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

/*
class GameRepositoryImpl @Inject constructor(
    private val progressStore: GameProgressStore,
) : GameRepository {

    override fun observeProgress() =
        progressStore.progress

    override suspend fun saveProgress(
        levelId: Int,
        score: Int,
        solvedWords: Set<String>,
        bonusWords: Set<String>
    ) {
        progressStore.saveProgress(
            levelId,
            score,
            solvedWords,
            bonusWords
        )
    }

    override suspend fun unlockLevel(levelId: Int) {
        progressStore.unlockNextLevel(levelId)
    }

    override fun getLevel(levelId: Int): Level {
        return  LevelRepository.levels.firstOrNull { it.id == levelId }
            ?: LevelRepository.levels.first()
    }
}*/



class GameRepositoryImpl @Inject constructor(
    private val progressStore: GameProgressStore
) : GameRepository {

    override fun observeProgress(): Flow<GameProgress> {
        return progressStore.progress
    }

    override suspend fun saveProgress(
        levelId: Int,
        score: Int,
        solvedWords: Set<String>,
        bonusWords: Set<String>
    ) {
        progressStore.saveProgress(
            levelId = levelId,
            score = score,
            solvedWords = solvedWords,
            bonusWords = bonusWords
        )
    }

   /* override suspend fun unlockLevel(levelId: Int) {
        progressStore.unlockNextLevel(levelId)
    }
*/
    override fun getLevel(levelId: Int): Level {
        return  LevelRepository.levels.firstOrNull { it.id == levelId }
            ?: LevelRepository.levels.first()
    }

    override suspend fun completeLevel(
        levelId: Int
    ) {
        progressStore.completeLevel(levelId)
    }
}