package com.example.datasource.local.entity

import java.util.UUID
import kotlinx.datetime.LocalDate


data class PaymentInfoEntity(
    val id: UUID? = null,
    val userId: UUID,
    val cardNumber: String,
    val cardHolderName: String,
    val expirationDate: LocalDate,
    val cvvCode: Int,
)