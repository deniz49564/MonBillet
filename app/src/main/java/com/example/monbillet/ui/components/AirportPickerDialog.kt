package com.example.monbillet.ui.components
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.monbillet.data.Airport
import com.example.monbillet.data.MajorAirports

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AirportPickerDialog(
    title: String,
    onDismiss: () -> Unit,
    onPick: (Airport) -> Unit
) {
    var query by remember { mutableStateOf("") }
    val list by remember(query) {
        mutableStateOf(
            MajorAirports.filter {
                val q = query.trim().lowercase()
                q.isEmpty() ||
                        it.iata.lowercase().startsWith(q) ||
                        it.city.lowercase().contains(q) ||
                        it.name.lowercase().contains(q) ||
                        it.country.lowercase().contains(q)
            }
        )
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        confirmButton = {},
        title = { Text(title) },
        text = {
            Column(Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = query,
                    onValueChange = { query = it },
                    label = { Text("Rechercher (code, ville, aéroport)") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions.Default,
                    modifier = Modifier.fillMaxWidth()
                )
                Divider()
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 200.dp, max = 480.dp)
                ) {
                    items(list) { ap ->
                        ListItem(
                            headlineContent = { Text("${ap.city} (${ap.iata})") },
                            supportingContent = { Text("${ap.name} – ${ap.country}") },
                            modifier = Modifier
                                .clickable {
                                    onPick(ap); onDismiss()
                                }
                                .padding(vertical = 4.dp)
                        )
                    }
                }
                if (list.isEmpty()) {
                    Text("Aucun résultat", style = MaterialTheme.typography.bodyMedium)
                }
            }
        }
    )
}
