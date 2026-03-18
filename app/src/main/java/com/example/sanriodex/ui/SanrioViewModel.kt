package com.example.sanriodex.ui

import androidx.lifecycle.ViewModel
import com.example.sanriodex.data.repository.SanrioRepository
import com.example.sanriodex.domain.model.CharacterItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class SanrioViewModel : ViewModel() {

    private val repository = SanrioRepository()

    private val _uiState =
        MutableStateFlow<List<CharacterItem>>(emptyList())
    val uiState: StateFlow<List<CharacterItem>> = _uiState

    private val _search = MutableStateFlow("")
    val search: StateFlow<String> = _search

    init {
        loadCharacters()
    }

    private fun loadCharacters() {
        _uiState.value = repository.getCharacterList()
    }

    fun onSearch(query: String) {
        _search.value = query

        val filtered = repository.getCharacterList().filter {
            it.name.contains(query, ignoreCase = true)
        }

        _uiState.value = filtered
    }
}
