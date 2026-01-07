package com.example.kmpmain.domain.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlin.js.ExperimentalJsExport
import kotlin.js.JsExport

@OptIn(ExperimentalJsExport::class)
@Serializable
@JsExport
data class Lead(
    @SerialName("id")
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
