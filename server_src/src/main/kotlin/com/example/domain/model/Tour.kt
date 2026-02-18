package com.example.domain.model

import java.util.*


data class Tour(
    val id: UUID? = null,
    val description: String,
    val tourOperatorId: UUID
)