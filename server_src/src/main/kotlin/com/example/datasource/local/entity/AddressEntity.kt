package com.example.datasource.local.entity

import java.util.UUID


data class AddressEntity(
    val id: UUID? = null,
    val country: String,
    val locality: String,
    val street: String,
    val houseNumber: String,
)