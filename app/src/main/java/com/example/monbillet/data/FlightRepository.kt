package com.example.monbillet.data

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

data class FlightOffer(
    val from: String,
    val to: String,
    val date: String,          // YYYY-MM-DD
    val airline: String,
    val priceCents: Int,
    val departureTime: String, // HH:mm
    val arrivalTime: String,   // HH:mm
    val duration: String       // örn: "1h 25m"
)

class FlightRepository {
    // Şimdilik mock; Amadeus hazır olunca buraya gerçek istekleri bağlarız.
    suspend fun searchOffers(from: String, to: String, date: String): List<FlightOffer> =
        withContext(Dispatchers.IO) {
            listOf(
                FlightOffer(from, to, date, "Air Mon",   21044, "09:20", "10:45", "1h 25m"),
                FlightOffer(from, to, date, "BilletAir", 22600, "14:10", "15:35", "1h 25m"),
                FlightOffer(from, to, date, "ExpressJet",19999, "19:05", "20:30", "1h 25m"),
            )
        }
}
