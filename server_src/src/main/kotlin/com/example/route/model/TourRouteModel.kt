package com.example.route.model

import kotlinx.serialization.Contextual
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import java.util.*


@Serializable
data class TourRouteModel(
    @Contextual val id: UUID? = null,
    val description: String,
    @SerialName("tour_operator_id") @Contextual val tourOperatorId: UUID
)