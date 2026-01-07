package com.example.kmpmain.domain.usecase

import com.example.kmpmain.domain.model.Lead
import com.example.kmpmain.domain.model.wrapper.Resource
import com.example.kmpmain.domain.repository.LeadsRepository

class AddLeadUseCase(
    private val leadsRepository: LeadsRepository
) {

    suspend fun execute(lead: Lead, isWeb: Boolean): Resource<Boolean> {
        return try {
            val result = leadsRepository.addLead(lead, isWeb)
            Resource.Success(result)
        } catch (e: Throwable) {
            Resource.Fail(e)
        }
    }

}