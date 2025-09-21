package com.example.monbillet.data.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object StripeApi {
    // Backend URL’in: sonda mutlaka / olsun
    private const val BASE_URL = "https://monbillet-backend.onrender.com/"

    val service: PaymentsApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(PaymentsApi::class.java)
    }
}
