package com.example.monbillet.data.model

import java.time.Duration
import java.time.LocalDateTime

data class Flight(
    val id: String,
    val from: String,
    val to: String,
    val departAt: LocalDateTime,
    val arriveAt: LocalDateTime,
    val priceCents: Int,
    val airline: String,
    val flightNo: String
) {
    val durationMinutes: Long
        get() = Duration.between(departAt, arriveAt).toMinutes()
}
