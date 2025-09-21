package com.example.monbillet.data.model

data class BackendEnvelope<T>(
    val ok: Boolean,
    val data: T? = null,
    val error: String? = null
)
