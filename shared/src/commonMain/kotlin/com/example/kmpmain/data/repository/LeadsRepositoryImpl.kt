package com.example.kmpmain.data.repository

import com.example.kmpmain.data.mapper.LeadMapper.toDomainModel
import com.example.kmpmain.data.mapper.UserMapper.toDomainModel
import com.example.kmpmain.data.model.request.LoginCredsDTO
import com.example.kmpmain.data.model.response.LeadDTO
import com.example.kmpmain.data.model.response.UserLoginDTO
import com.example.kmpmain.data.source.cache.UserCache
import com.example.kmpmain.domain.model.Lead
import com.example.kmpmain.domain.repository.LeadsRepository
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.auth.Auth
import io.ktor.client.plugins.auth.providers.BearerTokens
import io.ktor.client.plugins.auth.providers.bearer
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.delete
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.put
import io.ktor.client.request.setBody
import io.ktor.client.statement.HttpResponse
import io.ktor.http.ContentType.Application.Json
import io.ktor.http.HttpStatusCode
import io.ktor.http.contentType
import io.ktor.http.parameters
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put

class LeadsRepositoryImpl : LeadsRepository {

    override suspend fun getLeads(isWeb: Boolean): List<Lead> {
        val client = HttpClient {
            install(ContentNegotiation) {
                json(
                    Json {
                        ignoreUnknownKeys = true
                        isLenient = true
                        explicitNulls = false
                    }
                )
            }
            install(Auth) {
                bearer {
                    loadTokens {
                        BearerTokens(UserCache.getToken()!!, "")
                    }
                }
            }
        }
        val url = if (isWeb) "http://localhost:5000/api/leads" else "http://10.0.2.2:5000/api/leads"
        val response: HttpResponse = client.get(url) {
            contentType(Json)
        }

        val result = response.body<List<LeadDTO>>()
        val log = co.touchlab.kermit.Logger.withTag("LeadRepository")
        log.i { "RESULT: $result" }
        return result.toDomainModel()
    }

    override suspend fun getLeadById(id: String, isWeb: Boolean): Lead {
        val client = HttpClient {
            install(ContentNegotiation) {
                json(
                    Json {
                        ignoreUnknownKeys = true
                        isLenient = true
                        explicitNulls = false
                    }
                )
            }
            install(Auth) {
                bearer {
                    loadTokens { BearerTokens(UserCache.getToken()!!, "") }
                }
            }
        }
        val url = if (isWeb) "http://localhost:5000/api/leads/$id" else "http://10.0.2.2:5000/api/leads/$id"
        val response: HttpResponse = client.get(url) {
            contentType(Json)
        }
        val result = response.body<LeadDTO>()
        return result.toDomainModel()
    }

    override suspend fun addLead(lead: Lead, isWeb: Boolean): Boolean {
        val client = HttpClient {
            install(ContentNegotiation) {
                json(
                    Json {
                        ignoreUnknownKeys = true
                        isLenient = true
                        explicitNulls = false
                    }
                )
            }
            install(Auth) {
                bearer {
                    loadTokens { BearerTokens(UserCache.getToken()!!, "") }
                }
            }
        }
        val url = if (isWeb) "http://localhost:5000/api/leads" else "http://10.0.2.2:5000/api/leads"
        val response: HttpResponse = client.post(url) {
            contentType(Json)
            setBody(lead)
        }
        return response.status == HttpStatusCode.Created
    }

    override suspend fun deleteLead(id: String, isWeb: Boolean): Boolean {
        val client = HttpClient {
            install(ContentNegotiation) {
                json(
                    Json {
                        ignoreUnknownKeys = true
                        isLenient = true
                        explicitNulls = false
                    }
                )
            }
            install(Auth) {
                bearer {
                    loadTokens { BearerTokens(UserCache.getToken()!!, "") }
                }
            }
        }
        val url = if (isWeb) "http://localhost:5000/api/leads/$id" else "http://10.0.2.2:5000/api/leads/$id"
        val response: HttpResponse = client.delete(url) {
            contentType(Json)
        }
        return response.status == HttpStatusCode.OK
    }

    override suspend fun updateLead(id: String, status: String, isWeb: Boolean): Boolean {
        val client = HttpClient {
            install(ContentNegotiation) {
                json(
                    Json {
                        ignoreUnknownKeys = true
                        isLenient = true
                        explicitNulls = false
                    }
                )
            }
            install(Auth) {
                bearer {
                    loadTokens { BearerTokens(UserCache.getToken()!!, "") }
                }
            }
        }
        val url = if (isWeb) "http://localhost:5000/api/leads/$id" else "http://10.0.2.2:5000/api/leads/$id"
        val response: HttpResponse = client.put(url) {
            contentType(Json)
            setBody(
                buildJsonObject {
                    put("status", status)
                }
            )
        }
        return response.status == HttpStatusCode.OK
    }

}