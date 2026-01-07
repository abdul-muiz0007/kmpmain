package com.example.kmpmain.domain.usecase

import com.example.kmpmain.domain.model.User
import com.example.kmpmain.domain.model.wrapper.Resource
import com.example.kmpmain.domain.repository.UserRepository

class GetAllUsersUseCase(
    private val userRepository: UserRepository
) {

    suspend fun execute(isWeb: Boolean): Resource<List<User>> {
        return try {
            val result = userRepository.getAllUsers(isWeb)
            Resource.Success(result)
        } catch (e: Throwable) {
            Resource.Fail(e)
        }
    }

}