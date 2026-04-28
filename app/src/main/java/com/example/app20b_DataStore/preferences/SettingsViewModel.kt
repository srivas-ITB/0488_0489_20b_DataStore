package com.example.app20b_DataStore.preferences

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.app20b_DataStore.data.preferences.SettingsRepository
import com.example.app20b_DataStore.data.preferences.UserSettings
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SettingsViewModel(context: Context) : ViewModel() {

    private val repository = SettingsRepository(UserSettings(context))

    val isDarkMode: StateFlow<Boolean> = repository.darkModeFlow
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = false)

    val getLastPokenomName: StateFlow<String> = repository.lastPokemonUsedFlow
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = "No pokemon")

    fun onThemeChanged(enabled: Boolean) {
        viewModelScope.launch { repository.saveDarkMode(enabled) }
    }


}
