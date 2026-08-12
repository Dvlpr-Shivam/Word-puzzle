package com.example.wordpuzzlegame.domain

import javax.inject.Inject

class SaveGameUseCase @Inject constructor(
    private val repository: GameRepository
) {
    suspend operator fun invoke(
        levelId: Int,
        score: Int,
        solvedWords: Set<String>,
        bonusWords: Set<String>
    ) {
        repository.saveProgress(
            levelId,
            score,
            solvedWords,
            bonusWords
        )
    }
}