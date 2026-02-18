package com.example.route.model

import kotlinx.serialization.Contextual
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import java.util.*


@Serializable
data class PaymentInfoRouteModel(
    @Contextual val id: UUID? = null,
    val cardNumber: String,
    val expirationDate: String,
    val cardHolderName: String,
    val cvvCode: Int,
    @SerialName("user_id") @Contextual val userId: UUID
)