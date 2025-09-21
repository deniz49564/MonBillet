plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    // Kotlin 2.0+ kullanıyorsan bu kalabilir. 1.9.x ise kaldır.
    id("org.jetbrains.kotlin.plugin.compose")
}

android {
    namespace = "com.example.monbillet"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.monbillet"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"

        // ---- BuildConfig alanları (gradle.properties'ten okur) ----
        val backendBaseUrl =
            (project.findProperty("BACKEND_BASE_URL") as String?)
                ?: "https://monbillet-backend.onrender.com/"
        val stripePk =
            (project.findProperty("STRIPE_PUBLISHABLE_KEY") as String?)
                ?: "pk_test_REPLACE_ME"

        buildConfigField("String", "BACKEND_BASE_URL", "\"$backendBaseUrl\"")
        buildConfigField("String", "STRIPE_PUBLISHABLE_KEY", "\"$stripePk\"")
        // Amadeus/secrets uygulamada değil, backend .env içinde olmalı
    }

    buildFeatures {
        buildConfig = true
        compose = true
    }

    // java.time vb. için
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
        isCoreLibraryDesugaringEnabled = true
    }
    kotlinOptions { jvmTarget = "17" }
    kotlin { jvmToolchain(17) }

    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}

dependencies {
    // Desugaring
    coreLibraryDesugaring("com.android.tools:desugar_jdk_libs:2.1.2")

    // Retrofit + OkHttp
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")
    implementation("com.squareup.okhttp3:logging-interceptor:4.12.0")

    // Coroutines + Lifecycle
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.8.1")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.6")
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.8.6")
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.6")
    implementation("androidx.lifecycle:lifecycle-livedata-ktx:2.8.6")

    // Navigation-Compose (tek sürüm)
    implementation("androidx.navigation:navigation-compose:2.8.0")

    // Stripe PaymentSheet
    implementation("com.stripe:stripe-android:20.48.3")

    // Compose BOM (tek kez)
    implementation(platform("androidx.compose:compose-bom:2024.09.02"))
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.foundation:foundation")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.runtime:runtime")
    implementation("androidx.compose.runtime:runtime-livedata")
    implementation("androidx.activity:activity-compose:1.9.2")
    // Opsiyonel: Coil
    implementation("io.coil-kt:coil-compose:2.6.0")
}
