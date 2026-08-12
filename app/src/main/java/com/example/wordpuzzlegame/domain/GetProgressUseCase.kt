package com.example.wordpuzzlegame.domain

import javax.inject.Inject

class GetProgressUseCase @Inject constructor(
    private val repository: GameRepository
) {
    operator fun invoke() =
        repository.observeProgress()
}