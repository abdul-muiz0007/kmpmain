package com.example.kmpmain.domain.usecase

import com.example.kmpmain.domain.model.User
import com.example.kmpmain.domain.model.wrapper.Resource
import com.example.kmpmain.domain.repository.UserRepository

class RegisterUserUseCase(
    private val userRepository: UserRepository
) {

    suspend fun execute(user: User, isWeb: Boolean): Resource<Boolean> {
        return try {
            val result = userRepository.registerUser(user, isWeb)
            Resource.Success(result)
        } catch (e: Throwable) {
            Resource.Fail(e)
        }
    }

}