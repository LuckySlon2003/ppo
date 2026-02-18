package com.example.domain.model

import kotlinx.datetime.LocalDate
import java.util.*


data class Offer(
    val id: UUID? = null,
    val departureDate: LocalDate,
    val returnDate: LocalDate,
    val nightsCount: Int,
    val touristsCount: Int,
    val price: Double,
    val tourId: UUID
)