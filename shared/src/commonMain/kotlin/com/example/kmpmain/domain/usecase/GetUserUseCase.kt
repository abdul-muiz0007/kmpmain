package com.example.kmpmain.domain.usecase

import com.example.kmpmain.domain.model.User
import com.example.kmpmain.domain.model.wrapper.Resource
import com.example.kmpmain.domain.repository.UserRepository

class GetUserUseCase(
    private val userRepository: UserRepository
) {

    suspend fun execute(email: String, password: String, isWeb: Boolean): Resource<User> {
        return try {
            val result = userRepository.getUser(email, password, isWeb)
            Resource.Success(result)
        } catch (e: Throwable) {
            Resource.Fail(e)
        }
    }

}