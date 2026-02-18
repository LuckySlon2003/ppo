package com.example.route.model

import kotlinx.serialization.Serializable


@Serializable
data class AuthRouteModel(
    val email: String,
    val password: String
)