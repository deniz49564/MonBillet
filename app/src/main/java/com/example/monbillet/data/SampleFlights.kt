package com.example.monbillet.data

import com.example.monbillet.data.model.Flight
import java.time.LocalDateTime

object SampleFlights {
    // Demo verileri — saatler dolu
    val flights: List<Flight> = listOf(
        Flight(
            id = "CDG-TLS-1",
            from = "CDG",
            to = "TLS",
            departAt = LocalDateTime.of(2025, 9, 19, 8, 15),
            arriveAt = LocalDateTime.of(2025, 9, 19, 9, 55),
            priceCents = 22600,
            airline = "Air France",
            flightNo = "AF6102"
        ),
        Flight(
            id = "CDG-TLS-2",
            from = "CDG",
            to = "TLS",
            departAt = LocalDateTime.of(2025, 9, 19, 14, 30),
            arriveAt = LocalDateTime.of(2025, 9, 19, 16, 10),
            priceCents = 19800,
            airline = "easyJet",
            flightNo = "U24021"
        ),
        Flight(
            id = "CDG-MRS-1",
            from = "CDG",
            to = "MRS",
            departAt = LocalDateTime.of(2025, 9, 19, 11, 45),
            arriveAt = LocalDateTime.of(2025, 9, 19, 13, 20),
            priceCents = 21044,
            airline = "Air France",
            flightNo = "AF7654"
        )
    )
}
