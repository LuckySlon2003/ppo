package com.example.route.model

import kotlinx.serialization.Contextual
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import java.util.*


@Serializable
data class BookingRouteModel(
    @Contextual val id: UUID? = null,
    @SerialName("user_id") @Contextual val userId: UUID,
    @SerialName("offer_id") @Contextual val offerId: UUID,
    @SerialName("payment_id") @Contextual val paymentId: UUID,
    val status: String,
    val dateCreated: String
)