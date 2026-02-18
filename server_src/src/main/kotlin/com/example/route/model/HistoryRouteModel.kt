package com.example.route.model

import kotlinx.serialization.Contextual
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import java.util.*


@Serializable
data class HistoryRouteModel(
    @Contextual val id: UUID? = null,
    @SerialName("user_id") @Contextual val userId: UUID,
    val description: String,
    val departureDate: String,
    val returnDate: String
)