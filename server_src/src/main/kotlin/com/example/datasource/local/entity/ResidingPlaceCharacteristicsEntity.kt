package com.example.datasource.local.entity

import java.util.UUID
import kotlinx.datetime.LocalDate


data class ResidingPlaceCharacteristicsEntity(
    val id: UUID? = null,
    val checkInDate: LocalDate,
    val checkOutDate: LocalDate,
    val roomCategory: String,
    val mealsType: String,
    val conveniences: String,
    val residingPlaceId: UUID,
    val offerId: UUID,
)