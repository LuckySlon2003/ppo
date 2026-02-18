package com.example.domain.model

import java.util.*


data class TourOperator(
    val id: UUID? = null,
    val name: String,
    val email: String,
    val phone: String,
    val addressId: UUID,
    val profilePicture: String,
    val rating: Double,
)