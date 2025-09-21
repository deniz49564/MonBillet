package com.example.monbillet.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.monbillet.data.PaymentRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed interface PaymentUiState {
    data object Idle : PaymentUiState
    data object Loading : PaymentUiState
    data class Success(val clientSecret: String) : PaymentUiState
    data class Error(val message: String) : PaymentUiState
}

class CheckoutViewModel(
    private val repo: PaymentRepository = PaymentRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow<PaymentUiState>(PaymentUiState.Idle)
    val uiState: StateFlow<PaymentUiState> = _uiState

    fun pay(
        amountCents: Int,
        currency: String = "eur",
        description: String? = null,
        receiptEmail: String? = null
    ) {
        _uiState.value = PaymentUiState.Loading
        viewModelScope.launch {
            val result = repo.createPaymentIntent(amountCents, currency, description, receiptEmail)
            _uiState.value = result.fold(
                onSuccess = { PaymentUiState.Success(it) },
                onFailure = { PaymentUiState.Error(it.message ?: "Payment failed") }
            )
        }
    }

    fun reset() {
        _uiState.value = PaymentUiState.Idle
    }
}
