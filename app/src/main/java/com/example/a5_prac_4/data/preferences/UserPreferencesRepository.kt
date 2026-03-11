package com.example.a5_prac_4.data.preferences

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "user_settings")

class UserPreferencesRepository(
    private val context: Context
) {
    companion object {
        private val COMPLETED_COLOR_ENABLED =
            booleanPreferencesKey("completed_color_enabled")
    }

    val completedColorEnabledFlow: Flow<Boolean> = context.dataStore.data.map { preferences ->
        preferences[COMPLETED_COLOR_ENABLED] ?: true
    }

    suspend fun setCompletedColorEnabled(enabled: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[COMPLETED_COLOR_ENABLED] = enabled
        }
    }
}