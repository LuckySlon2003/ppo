package com.example.domain.model

import kotlinx.datetime.LocalDate
import java.util.*


data class PaymentInfo(
    val id: UUID? = null,
    val cardNumber: String,
    val expirationDate: LocalDate,
    val cardHolderName: String,
    val cvvCode: Int,
    val userId: UUID
)