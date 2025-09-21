package com.example.monbillet.data.model

data class CreatePaymentIntentRequest(
    val amount: Long,
    val currency: String,
    val description: String? = null,
    val receiptEmail: String? = null
)
