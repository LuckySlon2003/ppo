package com.example.route.model

import kotlinx.serialization.Contextual
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import java.util.*


@Serializable
data class OfferRouteModel(
    @Contextual val id: UUID? = null,
    val departureDate: String,
    val returnDate: String,
    val nightsCount: Int,
    val touristsCount: Int,
    val price: Double,
    @SerialName("tour_id") @Contextual val tourId: UUID
)