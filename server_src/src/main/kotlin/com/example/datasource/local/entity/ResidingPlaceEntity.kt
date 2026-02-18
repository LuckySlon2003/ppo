package com.example.datasource.local.entity

import java.util.UUID


data class ResidingPlaceEntity(
    var id: UUID? = null,
    val name: String,
    val description: String,
    val addressId: UUID,
    val rating: Double,
)