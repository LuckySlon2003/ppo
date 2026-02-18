package com.example.datasource.local.entity

import java.util.UUID


data class UserEntity(
    val id: UUID? = null,
    val name: String,
    val surname: String,
    val email: String,
    val phone: String,
    val password: String,
    val profilePicture: String,
)