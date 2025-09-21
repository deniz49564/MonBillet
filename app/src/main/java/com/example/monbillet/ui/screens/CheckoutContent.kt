package com.example.monbillet.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.monbillet.data.model.FlightOffer

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CheckoutContent(
    offer: FlightOffer?,
    isPaying: State<Boolean>,
    lastMessage: State<String?>,
    onPay: () -> Unit,
    onBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Paiement") },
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
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (offer == null) {
                Text("Aucune offre sélectionnée")
                return@Column
            }

            val seg0 = offer.itineraries.firstOrNull()?.segments?.firstOrNull()
            Text("Offre #${offer.id}")
            Text("Trajet: ${seg0?.departure?.iataCode} → ${seg0?.arrival?.iataCode}")
            Text(
                "Total: ${offer.price.total} ${offer.price.currency}",
                style = MaterialTheme.typography.titleLarge
            )

            Button(onClick = onPay, enabled = !isPaying.value) {
                Text(if (isPaying.value) "Traitement..." else "Payer")
            }

            lastMessage.value?.let { Text(it) }
        }
    }
}
