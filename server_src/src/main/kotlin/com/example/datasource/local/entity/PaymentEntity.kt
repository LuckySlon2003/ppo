package com.example.datasource.local.entity

import java.util.UUID


data class PaymentEntity(
    val id: UUID? = null,
    val status: String,
    val price: Double,
)