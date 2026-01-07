package com.example.kmpmain.domain.usecase

import com.example.kmpmain.domain.model.Lead
import com.example.kmpmain.domain.model.wrapper.Resource
import com.example.kmpmain.domain.repository.LeadsRepository

class GetLeadsUseCase(
    private val leadsRepository: LeadsRepository
) {

    suspend fun execute(isWeb: Boolean): Resource<List<Lead>> {
        return try {
            val result = leadsRepository.getLeads(isWeb)
            Resource.Success(result)
        } catch (e: Throwable) {
            Resource.Fail(e)
        }
    }

}