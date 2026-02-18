package com.example.domain.model

import java.util.*


data class TourResidingPlace(
    val id: UUID? = null,
    val tourId: UUID,
    val residingPlaceId: UUID
)