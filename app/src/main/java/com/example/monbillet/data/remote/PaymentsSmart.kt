import com.example.monbillet.data.remote.StripeApi
// ...

suspend fun createPaymentIntentSmart(req: CreatePaymentIntentRequest) =
    StripeApi.service.createPaymentIntent(req)
