package com.example.domain.model

import kotlinx.datetime.LocalDate
import java.util.*


data class History(
    val id: UUID? = null,
    val userId: UUID,
    val description: String,
    val departureDate: LocalDate,
    val returnDate: LocalDate
)