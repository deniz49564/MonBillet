package com.example.monbillet.data.remote

import com.google.gson.JsonObject
import retrofit2.http.Body
import retrofit2.http.POST

interface BackendStripeApi {
    // Backend: /create-payment-intent (diğer alias’lar da açık ama ana path bu)
    @POST("create-payment-intent")
    suspend fun createPaymentIntent(@Body body: JsonObject): JsonObject
}
