package com.example.kmpmain.data.model.request

import kotlinx.serialization.Serializable

@Serializable
data class LoginCredsDTO(
    val email: String,
    val password: String
)
