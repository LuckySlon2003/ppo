package com.example.datasource.local.entity

import java.util.UUID
import kotlinx.datetime.LocalDate


data class BookingEntity(
    val id: UUID? = null,
    val userId: UUID,
    val offerId: UUID,
    val paymentId: UUID,
    val status: String,
    val dateCreated: LocalDate,
)