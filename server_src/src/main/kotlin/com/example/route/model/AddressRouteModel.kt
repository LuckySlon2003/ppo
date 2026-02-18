package com.example.route.model

import kotlinx.serialization.Contextual
import kotlinx.serialization.Serializable
import java.util.UUID


@Serializable
data class AddressRouteModel(
    @Contextual val id: UUID? = null,
    val country: String,
    val locality: String,
    val street: String,
    val houseNumber: String
)