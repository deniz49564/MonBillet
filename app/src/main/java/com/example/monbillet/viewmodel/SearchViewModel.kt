package com.example.monbillet.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.monbillet.data.FlightOffer
import com.example.monbillet.data.FlightRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed interface SearchUiState {
    object Idle : SearchUiState
    object Loading : SearchUiState
    data class Success(val items: List<FlightOffer>) : SearchUiState
    data class Error(val message: String) : SearchUiState
}

class SearchViewModel : ViewModel() {
    private val repo = FlightRepository()

    private val _ui = MutableStateFlow<SearchUiState>(SearchUiState.Idle)
    val ui: StateFlow<SearchUiState> = _ui

    // ESKİ ekranda 'state' kullanıldığı için geriye dönük takma ad:
    val state: StateFlow<SearchUiState> get() = ui

    fun search(from: String, to: String, date: String) {
        _ui.value = SearchUiState.Loading
        viewModelScope.launch {
            try {
                val res = repo.searchOffers(from.trim(), to.trim(), date.trim())
                _ui.value = SearchUiState.Success(res)
            } catch (t: Throwable) {
                _ui.value = SearchUiState.Error(t.message ?: "Bilinmeyen hata")
            }
        }
    }
}
