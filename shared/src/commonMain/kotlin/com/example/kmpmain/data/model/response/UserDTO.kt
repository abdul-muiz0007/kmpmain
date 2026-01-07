package com.example.kmpmain.data.model.response

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UserDTO(
    @SerialName("_id")
    val id: String?,
    @SerialName("name")
    val name: String?,
    @SerialName("email")
    val email: String?,
    @SerialName("password")
    val password: String?,
    @SerialName("role")
    val role: String?,
    @SerialName("manager")
    val manager: String?
)
