package com.example.wordpuzzlegame.data


import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.gameDataStore by preferencesDataStore(
    name = "game_progress"
)

data class GameProgress(
    val currentLevel: Int = 1,
    val score: Int = 0,
    val unlockedLevel: Int = 1,
    val solvedWords: Set<String> = emptySet(),
    val bonusWords: Set<String> = emptySet(),
    val completedLevels: Set<Int> = emptySet()
)

/*
@Singleton
class GameProgressStore @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private object Keys {
        val CURRENT_LEVEL = intPreferencesKey("current_level")
        val SCORE = intPreferencesKey("score")
        val UNLOCKED_LEVEL = intPreferencesKey("unlocked_level")

        val SOLVED_WORDS = stringPreferencesKey("solved_words")
        val BONUS_WORDS = stringPreferencesKey("bonus_words")
    }

    val progress: Flow<GameProgress> =
        context.gameDataStore.data.map { preferences ->

            GameProgress(
                currentLevel =
                    preferences[Keys.CURRENT_LEVEL] ?: 1,

                score =
                    preferences[Keys.SCORE] ?: 0,

                unlockedLevel =
                    preferences[Keys.UNLOCKED_LEVEL] ?: 1,

                solvedWords =
                    preferences[Keys.SOLVED_WORDS]
                        ?.split("|")
                        ?.filter { it.isNotBlank() }
                        ?.toSet()
                        ?: emptySet(),

                bonusWords =
                    preferences[Keys.BONUS_WORDS]
                        ?.split("|")
                        ?.filter { it.isNotBlank() }
                        ?.toSet()
                        ?: emptySet()
            )
        }

    suspend fun saveProgress(
        level: Int,
        score: Int,
        solvedWords: Set<String>,
        bonusWords: Set<String>
    ) {
        context.gameDataStore.edit { preferences ->

            val oldUnlocked =
                preferences[Keys.UNLOCKED_LEVEL] ?: 1

            preferences[Keys.CURRENT_LEVEL] = level
            preferences[Keys.SCORE] = score

            preferences[Keys.UNLOCKED_LEVEL] =
                maxOf(oldUnlocked, level)

            preferences[Keys.SOLVED_WORDS] =
                solvedWords.joinToString("|")

            preferences[Keys.BONUS_WORDS] =
                bonusWords.joinToString("|")
        }
    }

    suspend fun unlockNextLevel(nextLevel: Int) {
        context.gameDataStore.edit { preferences ->

            val current =
                preferences[Keys.UNLOCKED_LEVEL] ?: 1

            preferences[Keys.UNLOCKED_LEVEL] =
                maxOf(current, nextLevel)
        }
    }

    suspend fun clearProgress() {
        context.gameDataStore.edit {
            it.clear()
        }
    }
}*/


@Singleton
class GameProgressStore @Inject constructor(
    @ApplicationContext val context: Context
) {

    private object Keys {

        val CURRENT_LEVEL =
            intPreferencesKey("current_level")

        val SCORE =
            intPreferencesKey("score")

        val UNLOCKED_LEVEL =
            intPreferencesKey("unlocked_level")

        val COMPLETED_LEVELS =
            stringPreferencesKey("completed_levels")

        val SOLVED_WORDS =
            stringPreferencesKey("solved_words")

        val BONUS_WORDS =
            stringPreferencesKey("bonus_words")
    }

    val progress: Flow<GameProgress> =
        context.gameDataStore.data.map { preferences ->

            GameProgress(
                currentLevel =
                    preferences[Keys.CURRENT_LEVEL] ?: 1,

                score =
                    preferences[Keys.SCORE] ?: 0,

                unlockedLevel =
                    preferences[Keys.UNLOCKED_LEVEL] ?: 1,

                completedLevels =
                    preferences[Keys.COMPLETED_LEVELS]
                        ?.split(",")
                        ?.filter { it.isNotBlank() }
                        ?.mapNotNull { it.toIntOrNull() }
                        ?.toSet()
                        ?: emptySet(),

                solvedWords =
                    preferences[Keys.SOLVED_WORDS]
                        ?.split("|")
                        ?.filter { it.isNotBlank() }
                        ?.toSet()
                        ?: emptySet(),

                bonusWords =
                    preferences[Keys.BONUS_WORDS]
                        ?.split("|")
                        ?.filter { it.isNotBlank() }
                        ?.toSet()
                        ?: emptySet()
            )
        }

    suspend fun completeLevel(levelId: Int) {

        context.gameDataStore.edit { preferences ->

            val completedLevels =
                preferences[Keys.COMPLETED_LEVELS]
                    ?.split(",")
                    ?.filter { it.isNotBlank() }
                    ?.mapNotNull { it.toIntOrNull() }
                    ?.toMutableSet()
                    ?: mutableSetOf()

            completedLevels.add(levelId)

            preferences[Keys.COMPLETED_LEVELS] =
                completedLevels.joinToString(",")

            val currentUnlocked =
                preferences[Keys.UNLOCKED_LEVEL] ?: 1

            val nextLevel = levelId + 1

            if (nextLevel <= 20) {

                preferences[Keys.UNLOCKED_LEVEL] =
                    maxOf(
                        currentUnlocked,
                        nextLevel
                    )
            }
        }
    }

    suspend fun saveProgress(
        levelId: Int,
        score: Int,
        solvedWords: Set<String>,
        bonusWords: Set<String>
    ) {

        context.gameDataStore.edit { preferences ->

            preferences[Keys.CURRENT_LEVEL] =
                levelId

            preferences[Keys.SCORE] =
                score

            preferences[Keys.SOLVED_WORDS] =
                solvedWords.joinToString("|")

            preferences[Keys.BONUS_WORDS] =
                bonusWords.joinToString("|")
        }
    }
}