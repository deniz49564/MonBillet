package com.example.monbillet.ui.screens

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.monbillet.data.model.CreatePaymentIntentRequest
import com.example.monbillet.data.model.CreatePaymentIntentResponse
import com.example.monbillet.data.model.FlightOffer
import com.example.monbillet.data.remote.RetrofitProvider
import com.stripe.android.paymentsheet.PaymentSheet
import com.stripe.android.paymentsheet.PaymentSheetResult
import com.stripe.android.paymentsheet.rememberPaymentSheet
import kotlinx.coroutines.launch
import java.math.RoundingMode
import java.time.*
import java.time.format.DateTimeFormatter
import com.example.monbillet.ui.screens.stripeApi


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CheckoutRoute(
    offer: FlightOffer?,
    onBack: () -> Unit
) {
    val ctx = LocalContext.current
    val scope = rememberCoroutineScope()

    var isPaying by remember { mutableStateOf(false) }
    var lastMessage by remember { mutableStateOf<String?>(null) }

    val paymentSheet = rememberPaymentSheet { result: PaymentSheetResult ->
        isPaying = false
        lastMessage = when (result) {
            is PaymentSheetResult.Completed -> "Payment success ✅"
            is PaymentSheetResult.Canceled  -> "Payment canceled"
            is PaymentSheetResult.Failed    -> "Payment failed: ${result.error.localizedMessage}"
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Paiement") },
                navigationIcon = {
                    Text(
                        "< Retour",
                        modifier = Modifier.padding(horizontal = 16.dp),
                        color = MaterialTheme.colorScheme.primary
                    )
                },
                actions = {
                    TextButton(onClick = onBack) { Text("Close") }
                }
            )
        }
    ) { padding ->
        Column(
            Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalAlignment = Alignment.Start
        ) {
            if (offer == null) {
                Text("Aucune offre sélectionnée")
                return@Column
            }

            // ---- UÇUŞ DETAYLARI (saatler + süre) ----
            val itn = offer.itineraries.firstOrNull()
            val firstSeg = itn?.segments?.firstOrNull()
            val lastSeg  = itn?.segments?.lastOrNull()

            val depCode = readStringAny(firstSeg?.departure, "iataCode", "iata", "code") ?: "?"
            val arrCode = readStringAny(lastSeg?.arrival,    "iataCode", "iata", "code") ?: "?"

            val depAtStr = readStringAny(firstSeg?.departure, "at", "time", "dateTime", "date")
            val arrAtStr = readStringAny(lastSeg?.arrival,    "at", "time", "dateTime", "date")

            val depTime = toHourMinuteFlexible(depAtStr)
            val arrTime = toHourMinuteFlexible(arrAtStr)

            val isoDur  = readStringAny(itn, "duration", "dur")
            val durText = when {
                !isoDur.isNullOrBlank() -> formatIsoDuration(isoDur)
                !depAtStr.isNullOrBlank() && !arrAtStr.isNullOrBlank() ->
                    calcDurationFlexible(depAtStr, arrAtStr)
                else -> "?"
            }

            val priceStr = offer.price?.total ?: "0"
            val currency = offer.price?.currency ?: "EUR"

            Text("Offre #${offer.id}", style = MaterialTheme.typography.titleMedium)
            Text("Trajet: $depCode → $arrCode", style = MaterialTheme.typography.bodyLarge)
            Text("Heures: $depTime → $arrTime   •   Durée: $durText", style = MaterialTheme.typography.bodyMedium)
            Text("Total: $priceStr $currency", style = MaterialTheme.typography.titleLarge)

            Button(
                enabled = !isPaying,
                onClick = {
                    scope.launch {
                        isPaying = true
                        lastMessage = null
                        try {
                            val amountCents = priceStr.toBigDecimal()
                                .multiply("100".toBigDecimal())
                                .setScale(0, RoundingMode.HALF_UP)
                                .toLong()

                            val req = CreatePaymentIntentRequest(
                                amount = amountCents,
                                currency = currency.lowercase(),
                                description = "MonBillet ${depCode}-${arrCode}",
                                receiptEmail = null
                            )

                            val res: CreatePaymentIntentResponse =
                                RetrofitProvider.stripeApi.createPaymentIntent(req)

                            val config = PaymentSheet.Configuration(
                                merchantDisplayName = "MonBillet"
                            )
                            paymentSheet.presentWithPaymentIntent(res.clientSecret, config)
                        } catch (t: Throwable) {
                            isPaying = false
                            lastMessage = "Backend error: ${t.message}"
                            Toast.makeText(ctx, lastMessage, Toast.LENGTH_LONG).show()
                        }
                    }
                }
            ) {
                Text(if (isPaying) "Traitement..." else "Payer")
            }

            lastMessage?.let { Text(it) }
        }
    }
}

/* ---------------- YARDIMCI FONKSIYONLAR ---------------- */

private fun readStringAny(obj: Any?, vararg candidates: String): String? {
    if (obj == null) return null
    for (name in candidates) {
        val v = getFieldValue(obj, name) ?: continue
        when (v) {
            is String -> if (v.isNotBlank()) return v
            else -> runCatching { v.toString() }.getOrNull()?.let { if (it.isNotBlank()) return it }
        }
    }
    return null
}

@Suppress("UNCHECKED_CAST")
private fun getFieldValue(obj: Any?, name: String): Any? {
    if (obj == null) return null
    return try {
        val cls = obj.javaClass
        val f = (cls.declaredFields + (cls.superclass?.declaredFields ?: emptyArray()))
            .firstOrNull { it.name.equals(name, ignoreCase = true) }
        f?.let { it.isAccessible = true; it.get(obj) }
    } catch (_: Throwable) { null }
}

private val HHMM: DateTimeFormatter = DateTimeFormatter.ofPattern("HH:mm")

private fun toHourMinuteFlexible(raw: String?): String = runCatching {
    if (raw.isNullOrBlank()) return "?"
    var s = raw.trim()
    if ('T' !in s && ' ' in s) s = s.replace(' ', 'T') // "2025-10-16 13:05" fix
    // Deneme sırası: Offset/Zoned/Local
    return try {
        OffsetDateTime.parse(s).toLocalTime().format(HHMM)
    } catch (_: Throwable) {
        try {
            ZonedDateTime.parse(s).toLocalTime().format(HHMM)
        } catch (_: Throwable) {
            try {
                LocalDateTime.parse(s).toLocalTime().format(HHMM)
            } catch (_: Throwable) {
                // Son çare: içinden HH:mm çek
                Regex("""\b\d{2}:\d{2}\b""").find(s)?.value ?: "?"
            }
        }
    }
}.getOrElse { "?" }

private fun formatIsoDuration(iso: String?): String = runCatching {
    if (iso.isNullOrBlank()) return "?"
    val d = Duration.parse(iso) // PT4H40M
    val h = d.toHours()
    val m = d.minusHours(h).toMinutes()
    if (h > 0) "${h}sa ${m}dk" else "${m}dk"
}.getOrElse { "?" }

private fun parseInstantFlexible(s: String): Instant? {
    if (s.isBlank()) return null
    var x = s.trim()
    if ('T' !in x && ' ' in x) x = x.replace(' ', 'T')
    return try {
        OffsetDateTime.parse(x).toInstant()
    } catch (_: Throwable) {
        try {
            ZonedDateTime.parse(x).toInstant()
        } catch (_: Throwable) {
            try {
                LocalDateTime.parse(x).atOffset(ZoneOffset.UTC).toInstant()
            } catch (_: Throwable) {
                null
            }
        }
    }
}

private fun calcDurationFlexible(depIso: String, arrIso: String): String = runCatching {
    val start = parseInstantFlexible(depIso) ?: return "?"
    val end   = parseInstantFlexible(arrIso) ?: return "?"
    val d = Duration.between(start, end).abs()
    val h = d.toHours()
    val m = d.minusHours(h).toMinutes()
    if (h > 0) "${h}sa ${m}dk" else "${m}dk"
}.getOrElse { "?" }
