package com.example.route.model

import kotlinx.serialization.Contextual
import kotlinx.serialization.Serializable
import java.util.*


@Serializable
data class UserRouteModel(
    @Contextual val id: UUID? = null,
    val name: String,
    val surname: String,
    val email: String,
    val phone: String,
    val password: String,
    val profilePicture: String
)