package com.example.kmpmain.domain.usecase

import com.example.kmpmain.domain.model.Lead
import com.example.kmpmain.domain.model.wrapper.Resource
import com.example.kmpmain.domain.repository.LeadsRepository

class GetLeadByIDUseCase(
    private val leadsRepository: LeadsRepository
) {

    suspend fun execute(id: String, isWeb: Boolean): Resource<Lead> {
        return try {
            val result = leadsRepository.getLeadById(id, isWeb)
            Resource.Success(result)
        } catch (e: Throwable) {
            Resource.Fail(e)
        }
    }

}