package com.example.kmpmain.domain.usecase

import com.example.kmpmain.domain.model.wrapper.Resource
import com.example.kmpmain.domain.repository.LeadsRepository

class UpdateLeadUseCase(
    private val leadsRepository: LeadsRepository
) {

    suspend fun execute(id: String, status: String, isWeb: Boolean): Resource<Boolean> {
        return try {
            val result = leadsRepository.updateLead(id, status, isWeb)
            Resource.Success(result)
        } catch (e: Throwable) {
            Resource.Fail(e)
        }
    }

}