package com.example.test.main.settings

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "settings_prefs")

/**
 * Object responsible for managing user preferences using Jetpack DataStore.
 * Stores and retrieves settings related to notifications, sound, and vibration.
 **/
object SettingsDataStore {
    private val NOTIFICATIONS_ENABLED_KEY = booleanPreferencesKey("notifications_enabled")
    private val SOUND_KEY = booleanPreferencesKey("notification_sound_enabled")
    private val VIBRATION_KEY = booleanPreferencesKey("notification_vibration_enabled")

    fun getNotificationsEnabled(context: Context): Flow<Boolean> {
        return context.dataStore.data.map { preferences ->
            preferences[NOTIFICATIONS_ENABLED_KEY] ?: false
        }
    }

    suspend fun setNotificationsEnabled(context: Context, enabled: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[NOTIFICATIONS_ENABLED_KEY] = enabled
        }
    }

    fun getSoundPreference(context: Context): Flow<Boolean> {
        return context.dataStore.data.map { preferences ->
            preferences[SOUND_KEY] ?: true
        }
    }

    suspend fun setSoundPreference(context: Context, enabled: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[SOUND_KEY] = enabled
        }
    }

    fun getVibrationPreference(context: Context): Flow<Boolean> {
        return context.dataStore.data.map { preferences ->
            preferences[VIBRATION_KEY] ?: true
        }
    }

    suspend fun setVibrationPreference(context: Context, enabled: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[VIBRATION_KEY] = enabled
        }
    }
}
