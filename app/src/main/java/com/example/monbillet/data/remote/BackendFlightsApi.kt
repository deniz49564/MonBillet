package com.example.monbillet.data.remote

import com.example.monbillet.data.model.BackendEnvelope
import com.example.monbillet.data.model.FlightOffer
import retrofit2.http.GET
import retrofit2.http.Query

interface BackendFlightsApi {
    @GET("amadeus/flight-offers")
    suspend fun search(
        @Query("origin") origin: String,
        @Query("destination") destination: String,
        @Query("date") date: String,
        @Query("adults") adults: Int = 1,
        @Query("max") max: Int = 10,
        @Query("currency") currency: String = "EUR"
    ): BackendEnvelope<List<FlightOffer>>
}
