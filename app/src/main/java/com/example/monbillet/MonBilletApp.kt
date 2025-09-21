package com.example.monbillet

import android.app.Application
import com.stripe.android.PaymentConfiguration

class MonBilletApp : Application() {
    override fun onCreate() {
        super.onCreate()
        // Stripe publishable key'i BuildConfig'ten al
        PaymentConfiguration.init(
            applicationContext,
            BuildConfig.STRIPE_PUBLISHABLE_KEY
        )
    }
}
