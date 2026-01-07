package com.example.kmpmain.data.repository

import com.example.kmpmain.data.mapper.UserMapper.toDomainModel
import com.example.kmpmain.data.model.request.LoginCredsDTO
import com.example.kmpmain.data.model.response.UserDTO
import com.example.kmpmain.data.model.response.UserLoginDTO
import com.example.kmpmain.data.source.cache.UserCache
import com.example.kmpmain.domain.model.User
import com.example.kmpmain.domain.repository.UserRepository
import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.plugins.auth.*
import io.ktor.client.plugins.auth.providers.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
import io.ktor.client.utils.EmptyContent.status
import io.ktor.http.*
import io.ktor.http.ContentType.Application.Json
import io.ktor.serialization.kotlinx.json.*
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put

class UserRepositoryImpl : UserRepository {

    override suspend fun registerUser(user: User, isWeb: Boolean): Boolean {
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
        }
        val url = if (isWeb) "http://localhost:5000/api/auth/register" else "http://10.0.2.2:5000/api/auth/register"
        val response: HttpResponse = client.post(url) {
            contentType(Json)
            setBody(user)
        }
        val log = co.touchlab.kermit.Logger.withTag("UserRepository")
        log.i { "RESULT: ${response.body<String>()}" }
        log.i { "STATUS: ${response.status}" }
        return response.status == HttpStatusCode.Created
    }

    override suspend fun getUser(email: String, password: String, isWeb: Boolean): User {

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
        }
        val url = if (isWeb) "http://localhost:5000/api/auth/login" else "http://10.0.2.2:5000/api/auth/login"
        val response: HttpResponse = client.post(url) {
            contentType(Json)
            setBody(LoginCredsDTO(email, password))
        }

        val result = response.body<UserLoginDTO>()
        UserCache.setToken(result.token)
        return result.user.toDomainModel()
    }

    override suspend fun getAllUsers(isWeb: Boolean): List<User> {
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
        val url = if (isWeb) "http://localhost:5000/api/users" else "http://10.0.2.2:5000/api/users"
        val response: HttpResponse = client.get(url) {
            contentType(Json)
        }

        val result = response.body<List<UserDTO>>()
        return result.toDomainModel()
    }

    override suspend fun updateUser(
        id: String,
        role: String?,
        manager: String?,
        isWeb: Boolean
    ): Boolean {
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
        var url = if (isWeb) "http://localhost:5000/api/users/$id" else "http://10.0.2.2:5000/api/users/$id"
        url += if (role != null)
            "/role"
        else
            "/manager"
        val response: HttpResponse = client.put(url) {
            contentType(Json)
            setBody(
                buildJsonObject {
                    if (role != null)
                        put("role", role)
                    else
                        put("manager", manager)
                }
            )
        }
        return response.status == HttpStatusCode.OK
    }

}