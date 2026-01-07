package com.example.kmpmain.data.mapper

import com.example.kmpmain.data.model.response.UserDTO
import com.example.kmpmain.data.model.response.UserLoginDTO
import com.example.kmpmain.domain.model.User

object UserMapper {

    fun UserLoginDTO.UserDTO.toDomainModel(): User {
        return User(id, name, email, null, role, null)
    }

    fun List<UserDTO>?.toDomainModel(): List<User> {
        this ?: return emptyList()
        return map {
            User(
                it.id,
                it.name,
                it.email,
                it.password,
                it.role,
                it.manager,
            )
        }
    }

}