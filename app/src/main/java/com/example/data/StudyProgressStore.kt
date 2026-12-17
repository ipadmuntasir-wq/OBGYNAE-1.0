package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.studyDataStore: DataStore<Preferences> by preferencesDataStore(name = "obs_gyn_study_prefs")

data class StudyProgressState(
    val tickedBoxCardIds: Set<String> = emptySet(),
    val masteredQuestionIds: Set<String> = emptySet(),
    val bookmarkedQuestionIds: Set<String> = emptySet(),
    val checkedChecklistIds: Set<String> = emptySet(),
    val safeTrapIds: Set<String> = emptySet(),
    val darkModeOverride: Boolean? = null
)

class StudyProgressStore(private val context: Context) {

    private object Keys {
        val TICKED_BOX_CARDS = stringSetPreferencesKey("ticked_box_cards")
        val MASTERED_QUESTIONS = stringSetPreferencesKey("mastered_questions")
        val BOOKMARKED_QUESTIONS = stringSetPreferencesKey("bookmarked_questions")
        val CHECKED_CHECKLISTS = stringSetPreferencesKey("checked_checklists")
        val SAFE_TRAPS = stringSetPreferencesKey("safe_traps")
        val DARK_MODE_SET = booleanPreferencesKey("dark_mode_set")
        val DARK_MODE_VALUE = booleanPreferencesKey("dark_mode_value")
    }

    val progressFlow: Flow<StudyProgressState> = context.studyDataStore.data.map { prefs ->
        val darkOverride = if (prefs[Keys.DARK_MODE_SET] == true) {
            prefs[Keys.DARK_MODE_VALUE] ?: false
        } else {
            null
        }
        StudyProgressState(
            tickedBoxCardIds = prefs[Keys.TICKED_BOX_CARDS] ?: emptySet(),
            masteredQuestionIds = prefs[Keys.MASTERED_QUESTIONS] ?: emptySet(),
            bookmarkedQuestionIds = prefs[Keys.BOOKMARKED_QUESTIONS] ?: emptySet(),
            checkedChecklistIds = prefs[Keys.CHECKED_CHECKLISTS] ?: emptySet(),
            safeTrapIds = prefs[Keys.SAFE_TRAPS] ?: emptySet(),
            darkModeOverride = darkOverride
        )
    }

    suspend fun toggleBoxCard(id: String) = toggleSetKey(Keys.TICKED_BOX_CARDS, id)
    suspend fun toggleMasteredQuestion(id: String) = toggleSetKey(Keys.MASTERED_QUESTIONS, id)
    suspend fun toggleBookmarkedQuestion(id: String) = toggleSetKey(Keys.BOOKMARKED_QUESTIONS, id)
    suspend fun toggleChecklistItem(id: String) = toggleSetKey(Keys.CHECKED_CHECKLISTS, id)
    suspend fun toggleSafeTrap(id: String) = toggleSetKey(Keys.SAFE_TRAPS, id)

    suspend fun markQuestionMastered(id: String, mastered: Boolean) {
        context.studyDataStore.edit { prefs ->
            val current = prefs[Keys.MASTERED_QUESTIONS] ?: emptySet()
            prefs[Keys.MASTERED_QUESTIONS] = if (mastered) current + id else current - id
        }
    }

    suspend fun setDarkModeOverride(enabled: Boolean?) {
        context.studyDataStore.edit { prefs ->
            if (enabled == null) {
                prefs[Keys.DARK_MODE_SET] = false
            } else {
                prefs[Keys.DARK_MODE_SET] = true
                prefs[Keys.DARK_MODE_VALUE] = enabled
            }
        }
    }

    private suspend fun toggleSetKey(key: Preferences.Key<Set<String>>, id: String) {
        context.studyDataStore.edit { prefs ->
            val current = prefs[key] ?: emptySet()
            prefs[key] = if (id in current) current - id else current + id
        }
    }
}
