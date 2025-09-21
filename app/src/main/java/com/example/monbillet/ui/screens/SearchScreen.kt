package com.example.monbillet.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.monbillet.viewmodel.SearchUiState
import com.example.monbillet.viewmodel.SearchViewModel
import com.example.monbillet.data.model.FlightOffer  // <-- FlightOffer paketiniz farklıysa importu buna göre düzeltin.

@Composable
fun SearchScreen(
    vm: SearchViewModel = viewModel(),
    onSelect: (FlightOffer) -> Unit = {}
) {
    // Flow -> Compose
    val ui by vm.ui.collectAsState()

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        when (val s = ui) {
            is SearchUiState.Idle -> Text("Uçuş aramak için bilgileri girin.")
            is SearchUiState.Loading -> CircularProgressIndicator()
            is SearchUiState.Error -> Text("Hata: ${s.message}")
            is SearchUiState.Success -> FlightList(items = s.items, onSelect = onSelect)
        }
    }
}

@Composable
private fun FlightList(items: List<FlightOffer>, onSelect: (FlightOffer) -> Unit) {
    LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        items(items) { offer ->
            FlightRow(offer = offer, onClick = { onSelect(offer) })
        }
    }
}

@Composable
private fun FlightRow(offer: FlightOffer, onClick: () -> Unit) {
    ElevatedCard(onClick = onClick) {
        Column(Modifier.padding(16.dp)) {
            // Model alan isimleri projenizde farklı olabilir; güvenli taraf:
            // Şimdilik sadece toString() gösterelim (derlemeyi kırmaz).
            Text(text = offer.toString())
        }
    }
}
