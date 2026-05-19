package com.eldevazteca.bobsburguers.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.eldevazteca.bobsburguers.data.model.Character
import com.eldevazteca.bobsburguers.data.repository.CharacterRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class CharactersUiState(
    val characters: List<Character> = emptyList(),
    val isLoading: Boolean = false,
    val isLoadingMore: Boolean = false,
    val error: String? = null,
    val hasMore: Boolean = true
)

class CharactersViewModel : ViewModel() {
    private val repository = CharacterRepository()
    private val _uiState = MutableStateFlow(CharactersUiState())
    val uiState: StateFlow<CharactersUiState> = _uiState.asStateFlow()

    private var currentSkip = 0
    private val pageSize = 20

    init {
        loadCharacters()
    }

    fun loadCharacters() {
        _uiState.update { it.copy(isLoading = true, error = null, characters = emptyList()) }
        currentSkip = 0

        viewModelScope.launch {
            val result = repository.getCharacters(pageSize, 0)
            result.fold(
                onSuccess = { characters ->
                    _uiState.update {
                        it.copy(
                            characters = characters,
                            isLoading = false,
                            hasMore = characters.size == pageSize
                        )
                    }
                    currentSkip = characters.size
                },
                onFailure = { error ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            error = error.message ?: "Error al cargar personajes"
                        )
                    }
                }
            )
        }
    }

    fun loadMore() {
        if (_uiState.value.isLoadingMore || !_uiState.value.hasMore) return

        _uiState.update { it.copy(isLoadingMore = true) }

        viewModelScope.launch {
            val result = repository.getCharacters(pageSize, currentSkip)
            result.fold(
                onSuccess = { characters ->
                    _uiState.update {
                        it.copy(
                            characters = it.characters + characters,
                            isLoadingMore = false,
                            hasMore = characters.size == pageSize
                        )
                    }
                    currentSkip += characters.size
                },
                onFailure = {
                    _uiState.update { it.copy(isLoadingMore = false) }
                }
            )
        }
    }
}
