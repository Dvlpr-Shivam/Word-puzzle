package com.example.wordpuzzlegame.ui

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.wordpuzzlegame.data.GameProgressStore
import com.example.wordpuzzlegame.data.Level
import com.example.wordpuzzlegame.data.LevelRepository
import com.example.wordpuzzlegame.domain.CompleteLevelUseCase
import com.example.wordpuzzlegame.domain.GetProgressUseCase
import com.example.wordpuzzlegame.domain.SaveGameUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class GameViewModel @Inject constructor(
//    private val getLevel: GetLevelUseCase,
    private val saveGame: SaveGameUseCase,
    private val getProgress: GetProgressUseCase,
    private val completeLevel: CompleteLevelUseCase,
    private val savedStateHandle: SavedStateHandle

//    private val savedStateHandle: SavedStateHandle,
//    private val progressStore: GameProgressStore

) : ViewModel() {
    private var totalScore = 0
    private val _uiState = MutableStateFlow(
        createState(savedStateHandle.get<Int>("levelId") ?: 1)
    )
    val uiState: StateFlow<GameUiState> = _uiState.asStateFlow()
    init {
        observeSavedProgress()
    }

//    private fun observeSavedProgress() {
//        viewModelScope.launch {
//            getProgress().collect { progress ->
//
//                val currentState = _uiState.value
//
//                if (progress.currentLevel == currentState.levelId) {
//
//                    _uiState.value = currentState.copy(
//                        score = progress.score,
//                        words = currentState.words.map { word ->
//                            word.copy(
//                                solved = word.word in progress.solvedWords
//                            )
//                        },
//                        foundBonusWords = progress.bonusWords
//                    )
//                }
//            }
//        }
//    }
private fun observeSavedProgress() {
    viewModelScope.launch {
        getProgress().collect { progress ->

            totalScore = progress.score

            val currentState = _uiState.value

            if (progress.currentLevel == currentState.levelId) {
                _uiState.value = currentState.copy(
                    score = totalScore,
                    words = currentState.words.map { word ->
                        word.copy(
                            solved = word.word in progress.solvedWords
                        )
                    },
                    foundBonusWords = progress.bonusWords
                )
            }
        }
    }
}
    private fun saveProgress(state: GameUiState) {

        viewModelScope.launch {

            saveGame(
                levelId = state.levelId,
                score = state.score,
                solvedWords = state.words
                    .filter { it.solved }
                    .map { it.word }
                    .toSet(),
                bonusWords = state.foundBonusWords
            )
        }
    }
    /*private fun createState(id: Int): GameUiState {
        val level = LevelRepository.levels.firstOrNull { it.id == id }
            ?: LevelRepository.levels.first()
        return GameUiState(
            levelId = level.id,
            letters = level.letters,
            words = buildGrid(level),
            bonusWords = level.bonusWords
        )
    }*/
    private fun createState(id: Int): GameUiState {
        val level = LevelRepository.levels
            .firstOrNull { it.id == id }
            ?: LevelRepository.levels.first()

        return GameUiState(
            levelId = level.id,
            letters = level.letters,
            words = buildGrid(level),
            bonusWords = level.bonusWords
        )
    }

   /* fun loadLevel(id: Int) {
        savedStateHandle["levelId"] = id
        _uiState.value = createState(id)
    }*/
   fun loadLevel(id: Int) {
       val currentScore = _uiState.value.score

       savedStateHandle["levelId"] = id

       _uiState.value = createState(id).copy(
           score = currentScore
       )
   }

    fun beginGesture(index: Int) {
        val state = _uiState.value
        if (state.isPaused || state.isCompleted) return
        if (index !in state.letters.indices) return
        _uiState.value = state.copy(
            selectedIndexes = listOf(index),
            currentWord = state.letters[index].toString(),
            isInvalid = false
        )
    }

    fun moveGesture(index: Int) {
        val state = _uiState.value
        if (state.isPaused || state.isCompleted) return
        if (index !in state.letters.indices) return
        if (state.selectedIndexes.contains(index)) return

        val next = state.selectedIndexes + index
        _uiState.value = state.copy(
            selectedIndexes = next,
            currentWord = next.joinToString("") { state.letters[it].toString() },
            isInvalid = false
        )
    }

    fun endGesture() {
        val state = _uiState.value
        if (state.currentWord.isBlank()) return

        val normalized = state.currentWord.uppercase()
        val target = state.words.firstOrNull { it.word == normalized && !it.solved }

        when {
            target != null -> {
                val updated = state.words.map {
                    if (it.word == normalized && !it.solved) it.copy(solved = true) else it
                }
                val completed = updated.all { it.solved }
              /*  _uiState.value = state.copy(
                    words = updated,
                    selectedIndexes = emptyList(),
                    currentWord = "",
                    score = state.score + normalized.length * 10,
                    isCompleted = completed,
                    isInvalid = false
                )*/
                val newState = state.copy(
                    words = updated,
                    selectedIndexes = emptyList(),
                    currentWord = "",
                    score = state.score + normalized.length * 10,
                    isCompleted = completed,
                    isInvalid = false
                )
                viewModelScope.launch {

                    completeLevel(
                        state.levelId
                    )
                }

                _uiState.value = newState

                saveProgress(newState)
            }

            normalized in state.bonusWords && normalized !in state.foundBonusWords -> {
               /* _uiState.value = state.copy(
                    selectedIndexes = emptyList(),
                    currentWord = "",
                    foundBonusWords = state.foundBonusWords + normalized,
                    score = state.score + 25,
                    isInvalid = false
                )*/
                val newState = state.copy(
                    selectedIndexes = emptyList(),
                    currentWord = "",
                    foundBonusWords =
                        state.foundBonusWords + normalized,
                    score = state.score + 25,
                    isInvalid = false
                )

                _uiState.value = newState

                saveProgress(newState)
            }

            else -> {
                _uiState.value = state.copy(
                    selectedIndexes = emptyList(),
                    currentWord = "",
                    isInvalid = true
                )
            }
        }
    }

    fun resume() {
        _uiState.value = _uiState.value.copy(isPaused = false)
    }

    fun pause() {
        _uiState.value = _uiState.value.copy(isPaused = true, selectedIndexes = emptyList(), currentWord = "")
    }

    fun resetLevel() = loadLevel(_uiState.value.levelId)

    private fun buildGrid(level: Level): List<GridWord> {
        // A deterministic crossword-like layout: the longest word is centered,
        // remaining words alternate around it. This keeps level data simple while
        // allowing each level to use a compact structured source.
        val sorted = level.words.distinct().sortedWith(compareByDescending<String> { it.length }.thenBy { it })
        val result = mutableListOf<GridWord>()
        val anchor = sorted.first()
        result += GridWord(anchor, 3, maxOf(0, (9 - anchor.length) / 2), true)

        var row = 1
        var col = 0
        var vertical = true
        sorted.drop(1).forEach { word ->
            if (vertical) {
                val cross = anchor.indexOfFirst { it in word }
                val anchorIndex = if (cross >= 0) cross else 0
                val r = maxOf(0, 3 - anchorIndex)
                val c = anchorIndex.coerceIn(0, anchor.length - 1) + maxOf(0, (9 - anchor.length) / 2)
                result += GridWord(word, r, c, false)
            } else {
                result += GridWord(word, row.coerceAtMost(7), col, true)
                row += 1
                col = (col + 2) % 4
            }
            vertical = !vertical
        }
        return result
    }
}
