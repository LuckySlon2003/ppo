package com.example.datasource.local.entity

import java.util.UUID


data class TourResidingPlaceEntity(
    val id: UUID? = null,
    val tourId: UUID,
    val residingPlaceId: UUID,
)