package com.example.monbillet.data.remote

import retrofit2.http.Body
import retrofit2.http.POST
import com.example.monbillet.data.remote.paymentintent.CreatePaymentIntentRequest
import com.example.monbillet.data.remote.paymentintent.CreatePaymentIntentResponse

interface PaymentsApi {
    @POST("create-payment-intent")
    suspend fun createPaymentIntent(
        @Body body: CreatePaymentIntentRequest
    ): CreatePaymentIntentResponse
}
