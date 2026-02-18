package com.example.datasource.local.entity

import java.util.UUID
import kotlinx.datetime.LocalDate


data class OfferEntity(
    val id: UUID? = null,
    val departureDate: LocalDate,
    val returnDate: LocalDate,
    val nightsCount: Int,
    val touristsCount: Int,
    val price: Double,
    val tourId: UUID,
)