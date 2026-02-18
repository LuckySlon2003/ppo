package com.example.route.model

import kotlinx.serialization.Contextual
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import java.util.*


@Serializable
data class ResidingPlaceRouteModel(
    @Contextual val id: UUID? = null,
    val name: String,
    val description: String,
    @SerialName("address_id") @Contextual val addressId: UUID,
    val rating: Double
)