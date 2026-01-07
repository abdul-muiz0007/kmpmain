package com.example.kmpmain.data.model.response

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UserLoginDTO(
    @SerialName("token")
    val token: String,
    @SerialName("user")
    val user: UserDTO
) {

    @Serializable
    data class UserDTO(
        @SerialName("id")
        val id: String,
        @SerialName("email")
        val email: String,
        @SerialName("name")
        val name: String,
        @SerialName("role")
        val role: String
    )

}
