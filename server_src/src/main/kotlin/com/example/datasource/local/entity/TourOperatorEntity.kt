package com.example.datasource.local.entity

import java.util.UUID


data class TourOperatorEntity(
    val id: UUID? = null,
    val name: String,
    val email: String,
    val phone: String,
    val addressId: UUID,
    val profilePicture: String,
    val rating: Double,
)