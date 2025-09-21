package com.example.monbillet.ui.screens

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.example.monbillet.data.model.FlightOffer

object SelectedOfferHolder {
    var selected: FlightOffer? by mutableStateOf(null)
}
