package com.example.kmpmain.domain.repository

import com.example.kmpmain.domain.model.Lead

interface LeadsRepository {

    suspend fun getLeads(isWeb: Boolean): List<Lead>
    suspend fun getLeadById(id: String, isWeb: Boolean): Lead
    suspend fun addLead(lead: Lead, isWeb: Boolean): Boolean
    suspend fun deleteLead(id: String, isWeb: Boolean): Boolean
    suspend fun updateLead(id: String, status: String, isWeb: Boolean): Boolean

}