package com.example.wordpuzzlegame.domain

import javax.inject.Inject

class CompleteLevelUseCase @Inject constructor(
    private val repository: GameRepository
) {

    suspend operator fun invoke(
        levelId: Int
    ) {
        repository.completeLevel(levelId)
    }
}