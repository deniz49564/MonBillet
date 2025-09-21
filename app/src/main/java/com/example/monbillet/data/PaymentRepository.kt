package com.example.monbillet.data

import com.example.monbillet.data.remote.BackendStripeApi
import com.example.monbillet.data.remote.RetrofitProvider
import com.google.gson.JsonObject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class PaymentRepository(
    private val api: BackendStripeApi = RetrofitProvider.backendApi
) {
    // Başarılıysa clientSecret döndürür
    suspend fun createPaymentIntent(
        amount: Int,
        currency: String = "eur",
        description: String? = null,
        receiptEmail: String? = null
    ): Result<String> = withContext(Dispatchers.IO) {
        try {
            val body = JsonObject().apply {
                addProperty("amount", amount)
                addProperty("currency", currency)
                if (!description.isNullOrBlank()) addProperty("description", description)
                if (!receiptEmail.isNullOrBlank()) addProperty("receiptEmail", receiptEmail)
            }
            val resp = api.createPaymentIntent(body)
            val ok = resp.get("ok")?.asBoolean ?: false
            if (!ok) {
                val err = resp.get("error")?.asString ?: "Unknown error"
                return@withContext Result.failure(IllegalStateException(err))
            }
            val clientSecret = resp.get("clientSecret")?.asString
            if (clientSecret.isNullOrBlank()) {
                return@withContext Result.failure(IllegalStateException("clientSecret missing"))
            }
            Result.success(clientSecret)
        } catch (t: Throwable) {
            Result.failure(t)
        }
    }
}
