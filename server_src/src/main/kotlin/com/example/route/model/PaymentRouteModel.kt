package com.example.route.model

import kotlinx.serialization.Contextual
import kotlinx.serialization.Serializable
import java.util.*


@Serializable
data class PaymentRouteModel(
    @Contextual val id: UUID? = null,
    val status: String,
    val price: Double
)