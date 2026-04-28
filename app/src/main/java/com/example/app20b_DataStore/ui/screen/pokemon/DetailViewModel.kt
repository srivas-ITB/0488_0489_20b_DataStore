package com.example.app20b_DataStore.ui.screen.pokemon

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.app20b_DataStore.preferences.SettingsViewModel
import com.example.myapplication.data.Pokemon
import com.example.myapplication.domain.PokemonProvider
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class DetailViewModel(pokemonId: Int, sr: SettingsRepository) : ViewModel() {
    private val _pokemon = MutableStateFlow<Pokemon?>(null)
    val pokemon: StateFlow<Pokemon?> = _pokemon.asStateFlow()

    private val _pokemonAnterior = MutableStateFlow<Pokemon?>(null)
    val pokemonAnterior: StateFlow<Pokemon?> = _pokemonAnterior.asStateFlow()

    init {

        _pokemonAnterior.value = provider.getPokemon(sr.getSettingValue("pokemonId", 0))

        _pokemon.value = provider.getPokemon(pokemonId)

        //Actualiza el pokemon
        sr.saveSettingValue("pokemonId", pokemonId);

    }



    var isDarkMode by mutableStateOf(false)
        private set

    init {
        viewModelScope.launch {
            isDarkMode = repository.getDarkMode()
        }
    }
    fun onThemeChanged(enabled: Boolean) {
        isDarkMode = enabled
        viewModelScope.launch {
            repository.saveDarkMode(enabled)
        }
    }



}