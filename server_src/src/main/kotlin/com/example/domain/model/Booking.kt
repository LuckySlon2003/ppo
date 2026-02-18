package com.example.domain.model

import kotlinx.datetime.LocalDate
import java.util.*


data class Booking(
    val id: UUID? = null,
    val userId: UUID,
    val offerId: UUID,
    val paymentId: UUID,
    val status: String,
    val dateCreated: LocalDate
)