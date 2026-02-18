package com.example.route.model

import kotlinx.serialization.Contextual
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import java.util.*


@Serializable
data class ResidingPlaceCharacteristicsRouteModel(
    @Contextual val id: UUID? = null,
    val checkInDate: String,
    val checkOutDate: String,
    val roomCategory: String,
    val mealsType: String,
    val conveniences: String,
    @SerialName("residing_place_id") @Contextual val residingPlaceId: UUID,
    @SerialName("offer_id") @Contextual val offerId: UUID
)