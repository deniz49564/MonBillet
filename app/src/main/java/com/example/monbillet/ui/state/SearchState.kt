package com.example.monbillet.ui.state

import com.example.monbillet.data.model.FlightOffer

data class SearchState(
    val loading: Boolean = false,
    val error: String? = null,
    val data: List<FlightOffer> = emptyList()
)
