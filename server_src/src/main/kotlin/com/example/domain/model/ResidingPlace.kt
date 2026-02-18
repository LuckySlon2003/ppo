package com.example.domain.model

import java.util.*


data class ResidingPlace(
    val id: UUID? = null,
    val name: String,
    val description: String,
    val addressId: UUID,
    val rating: Double
)