package com.example.kmpmain.domain.repository

import com.example.kmpmain.domain.model.User

interface UserRepository {

    suspend fun registerUser(user: User, isWeb: Boolean): Boolean
    suspend fun getUser(email: String, password: String, isWeb: Boolean): User
    suspend fun getAllUsers(isWeb: Boolean): List<User>
    suspend fun updateUser(id: String, role: String?, manager: String?, isWeb: Boolean): Boolean

}