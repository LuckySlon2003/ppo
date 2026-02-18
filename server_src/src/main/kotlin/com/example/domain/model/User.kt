package com.example.domain.model

import java.util.*


data class User(
    val id: UUID? = null,
    val name: String,
    val surname: String,
    val email: String,
    val phone: String,
    val password: String,
    val profilePicture: String
)