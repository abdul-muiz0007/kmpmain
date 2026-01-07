package com.example.kmpmain.domain.usecase

import com.example.kmpmain.domain.model.wrapper.Resource
import com.example.kmpmain.domain.repository.LeadsRepository
import com.example.kmpmain.domain.repository.UserRepository

class UpdateUserUseCase(
    private val userRepository: UserRepository
) {

    suspend fun execute(id: String, role: String?, manager: String?, isWeb: Boolean): Resource<Boolean> {
        return try {
            val result = userRepository.updateUser(id, role, manager, isWeb)
            Resource.Success(result)
        } catch (e: Throwable) {
            Resource.Fail(e)
        }
    }

}