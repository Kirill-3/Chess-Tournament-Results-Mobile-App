package com.example.test.main.home

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "TournamentPrefs")

/**
 * Object responsible for managing tournament-related preferences using Jetpack DataStore.
 * Stores and retrieves the last tournament ID to maintain state across app sessions.
 **/
object TournamentDataStore {
    private val LAST_TOURNAMENT_ID = stringPreferencesKey("lastTournamentId")

    suspend fun saveLastTournamentId(context: Context, tournamentId: String) {
        context.dataStore.edit { preferences ->
            preferences[LAST_TOURNAMENT_ID] = tournamentId
        }
    }

    suspend fun getLastTournamentId(context: Context): String? {
        return context.dataStore.data.map { preferences ->
            preferences[LAST_TOURNAMENT_ID]
        }.first()
    }
}
