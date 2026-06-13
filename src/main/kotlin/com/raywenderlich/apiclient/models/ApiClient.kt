package com.raywenderlich.apiclient

import com.raywenderlich.apiclient.models.*
import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
import io.ktor.http.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.serialization.json.Json

class ApiClient {
    private val client = HttpClient {
        install(ContentNegotiation) {
            json(Json {
                ignoreUnknownKeys = true
                isLenient = true
            })
        }
    }

    // Ваш API-ключ
    private val apiKey = "free_user_3F6PK6aTElB7v4ao2QlugO1Bdzg"

    suspend fun getUsers(page: Int): UserResponse {
        return client.get("https://reqres.in/api/users") {
            header("x-api-key", apiKey)
            parameter("page", page)
        }.body()
    }

    suspend fun getUser(id: Int): SingleUserResponse? {
        val response: HttpResponse = client.get("https://reqres.in/api/users/$id") {
            header("x-api-key", apiKey)
        }
        return if (response.status == HttpStatusCode.NotFound) null
        else response.body()
    }

    suspend fun createUser(request: CreateUserRequest): CreateUserResponse {
        return client.post("https://reqres.in/api/users") {
            header("x-api-key", apiKey)
            contentType(ContentType.Application.Json)
            setBody(request)
        }.body()
    }

    suspend fun updateUser(id: Int, request: CreateUserRequest): UpdateUserResponse {
        return client.patch("https://reqres.in/api/users/$id") {
            header("x-api-key", apiKey)
            contentType(ContentType.Application.Json)
            setBody(request)
        }.body()
    }

    fun close() {
        client.close()
    }
}