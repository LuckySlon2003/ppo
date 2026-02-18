package com.example.route.model

import kotlinx.serialization.Contextual
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import java.util.*


@Serializable
data class TourOperatorRouteModel(
    @Contextual val id: UUID? = null,
    val name: String,
    val email: String,
    val phone: String,
    @SerialName("address_id") @Contextual val addressId: UUID,
    val profilePicture: String,
    val rating: Double
)