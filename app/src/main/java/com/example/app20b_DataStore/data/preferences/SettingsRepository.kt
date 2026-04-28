package com.example.app20b_DataStore.data.preferences

import kotlinx.coroutines.flow.Flow

class SettingsRepository(private val userSettings: UserSettings) {
    val darkModeFlow: Flow<Boolean> = userSettings.isDarkMode
    val lastPokemonUsedFlow: Flow<String> = userSettings.getLastPokemonName

    suspend fun saveDarkMode(enabled: Boolean) = userSettings.toggleDarkMode(enabled)
    suspend fun saveLastPokemonUsed(name: String) = userSettings.setLastPokemonName(name)
}