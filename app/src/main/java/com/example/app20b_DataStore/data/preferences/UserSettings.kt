package com.example.app20b_DataStore.data.preferences

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

val Context.dataStore by preferencesDataStore(name = "settings")

class UserSettings(private val context: Context) {
    companion object {
        val DARK_MODE_KEY = booleanPreferencesKey("dark_mode")
        val LAST_POKEMON = stringPreferencesKey(name = "last_pokemon")
    }

    val isDarkMode: Flow<Boolean> = context.dataStore.data.map { prefs ->
        prefs[DARK_MODE_KEY] ?: false
    }

    val getLastPokemonName: Flow<String> = context.dataStore.data.map { prefs ->
        prefs[LAST_POKEMON] ?: "No pokemon"
    }


    suspend fun toggleDarkMode(enabled: Boolean) {
        context.dataStore.edit { prefs -> prefs[DARK_MODE_KEY] = enabled }
    }

    suspend fun setLastPokemonName(name: String) {
        context.dataStore.edit { prefs -> prefs[LAST_POKEMON] = name }
    }


}
