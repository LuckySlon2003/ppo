package com.example.domain.model

import java.util.*


data class Payment(
    val id: UUID? = null,
    val status: String,
    val price: Double
)