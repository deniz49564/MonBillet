package com.example.monbillet.data.model

data class Price(val currency: String, val total: String)
data class Endpoint(val iataCode: String)
data class Segment(val departure: Endpoint, val arrival: Endpoint)
data class Itinerary(val segments: List<Segment>)
data class FlightOffer(
    val id: String,
    val price: Price,
    val itineraries: List<Itinerary>
)
