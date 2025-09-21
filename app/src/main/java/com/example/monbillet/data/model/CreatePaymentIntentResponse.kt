package com.example.monbillet.data.model

import com.google.gson.annotations.SerializedName

data class CreatePaymentIntentResponse(
    @SerializedName(
        value = "clientSecret",
        alternate = ["client_secret"]
    )
    val clientSecret: String
)
