package com.example.monbillet.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.monbillet.data.model.FlightOffer

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ResultsScreen(
    offers: List<FlightOffer>,
    isLoading: Boolean,
    onBack: () -> Unit,
    onChoose: (FlightOffer) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Résultats") },
                navigationIcon = {
                    Text(
                        "< Retour",
                        modifier = Modifier
                            .padding(horizontal = 16.dp)
                            .clickable { onBack() }
                    )
                }
            )
        }
    ) { padding ->
        Column(
            Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            if (isLoading) {
                LinearProgressIndicator(Modifier.fillMaxWidth())
            }
            LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(12.dp)) {
                items(offers.size) { i ->
                    val o = offers[i]
                    val seg0 = o.itineraries.firstOrNull()?.segments?.firstOrNull()
                    val dep = seg0?.departure?.iataCode ?: "?"
                    val arr = seg0?.arrival?.iataCode ?: "?"
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp)
                            .clickable { onChoose(o) }
                    ) {
                        Column(Modifier.padding(16.dp)) {
                            Text("$dep → $arr")
                            Text("Prix: ${o.price.total} ${o.price.currency}", style = MaterialTheme.typography.titleMedium)
                            Text("Offre #${o.id}")
                            Text("Touchez pour choisir")
                        }
                    }
                }
            }
        }
    }
}
