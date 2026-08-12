package com.example.wordpuzzlegame.data

data class Level(
    val id: Int,
    val letters: List<Char>,
    val words: List<String>,
    val bonusWords: Set<String> = emptySet()
)
