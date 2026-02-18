package com.example.domain.model

import java.util.UUID


data class Address (
    val id: UUID? = null,
    val country: String,
    val locality: String,
    val street: String,
    val houseNumber: String
)