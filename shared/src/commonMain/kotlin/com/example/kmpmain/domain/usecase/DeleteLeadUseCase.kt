package com.example.kmpmain.domain.usecase

import com.example.kmpmain.domain.model.wrapper.Resource
import com.example.kmpmain.domain.repository.LeadsRepository

class DeleteLeadUseCase(
    private val leadsRepository: LeadsRepository
) {

    suspend fun execute(id: String, isWeb: Boolean): Resource<Boolean> {
        return try {
            val result = leadsRepository.deleteLead(id, isWeb)
            Resource.Success(result)
        } catch (e: Throwable) {
            Resource.Fail(e)
        }
    }

}