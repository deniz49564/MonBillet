package com.example.monbillet.data.remote

import com.example.monbillet.BuildConfig
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object BackendClient {
    private val okHttp: OkHttpClient by lazy {
        val log = HttpLoggingInterceptor().apply { level = HttpLoggingInterceptor.Level.BODY }
        OkHttpClient.Builder()
            .addInterceptor(log)
            .build()
    }

    private val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BuildConfig.BACKEND_BASE_URL) // Örn: http://10.0.2.2:4242/
            .client(okHttp)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    val flights: BackendFlightsApi by lazy { retrofit.create(BackendFlightsApi::class.java) }
    val stripe: BackendStripeApi by lazy { retrofit.create(BackendStripeApi::class.java) }
}
