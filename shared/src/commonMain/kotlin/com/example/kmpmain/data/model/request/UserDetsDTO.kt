package com.example.kmpmain.data.model.request

import kotlinx.serialization.Serializable

@Serializable
data class UserDetsDTO(
    val name: String?,
    val email: String?,
    val password: String?,
    val role: String?
)
