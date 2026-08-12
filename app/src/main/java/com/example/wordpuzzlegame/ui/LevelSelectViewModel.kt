package com.example.wordpuzzlegame.ui


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.wordpuzzlegame.domain.GetProgressUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class LevelSelectViewModel @Inject constructor(
    private val getProgress: GetProgressUseCase
) : ViewModel() {

    private val _uiState =
        MutableStateFlow(LevelSelectUiState())

    val uiState: StateFlow<LevelSelectUiState> =
        _uiState.asStateFlow()

    init {
        observeProgress()
    }

    private fun observeProgress() {

        viewModelScope.launch {

            getProgress().collect { progress ->

                _uiState.value =
                    LevelSelectUiState(
                        unlockedLevel =
                            progress.unlockedLevel,

                        completedLevels =
                            progress.completedLevels,

                        score =
                            progress.score
                    )
            }
        }
    }
}