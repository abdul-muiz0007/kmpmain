package com.example.kmpmain.data.model.response

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class LeadDTO(
    @SerialName("_id")
    val id: String?,
    @SerialName("name")
    val name: String?,
    @SerialName("company")
    val company: String?,
    @SerialName("status")
    val status: String?,
    @SerialName("contactDate")
    val contactDate: String?,
    @SerialName("assignedTo")
    val assignedTo: String?
)
