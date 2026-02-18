package com.example.domain.model

import kotlinx.datetime.LocalDate
import java.util.*


data class ResidingPlaceCharacteristics(
    val id: UUID? = null,
    val checkInDate: LocalDate,
    val checkOutDate: LocalDate,
    val roomCategory: String,
    val mealsType: String,
    val conveniences: String,
    val residingPlaceId: UUID,
    val offerId: UUID
)