package com.example.datasource.local.entity

import java.util.UUID
import kotlinx.datetime.LocalDate


data class HistoryEntity(
    val id: UUID? = null,
    val userId: UUID,
    val description: String,
    val departureDate: LocalDate,
    val returnDate: LocalDate
)