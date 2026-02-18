package com.example.datasource.local.entity

import java.util.UUID


data class TourEntity(
    val id: UUID? = null,
    val tourOperatorId: UUID,
    val description: String,
)