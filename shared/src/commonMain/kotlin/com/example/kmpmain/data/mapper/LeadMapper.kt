package com.example.kmpmain.data.mapper

import com.example.kmpmain.data.model.response.LeadDTO
import com.example.kmpmain.domain.model.Lead

object LeadMapper {

    fun List<LeadDTO>?.toDomainModel(): List<Lead> {
        this ?: return emptyList()
        return map {
            Lead(
                it.id,
                it.name,
                it.company,
                it.status,
                it.contactDate,
                it.assignedTo
            )
        }
    }

    fun LeadDTO.toDomainModel(): Lead {
        return Lead(
            id,
            name,
            company,
            status,
            contactDate,
            assignedTo
        )
    }

}