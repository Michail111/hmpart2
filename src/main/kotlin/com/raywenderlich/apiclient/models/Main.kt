package com.raywenderlich.apiclient

import com.fasterxml.jackson.databind.ObjectMapper
import com.fasterxml.jackson.module.kotlin.registerKotlinModule
import com.raywenderlich.apiclient.models.CreateUserRequest
import kotlinx.coroutines.runBlocking
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

fun main() = runBlocking {
    val apiClient = ApiClient()

    try {
        println("=== GET /api/users?page=1 ===")
        val usersResponse = apiClient.getUsers(1)
        println("Total users: ${usersResponse.total}")
        println("First user: ${usersResponse.data.first().firstName} ${usersResponse.data.first().lastName}")

        println("\n=== GET /api/users/2 ===")
        val user = apiClient.getUser(2)
        println(user?.data ?: "User not found")

        println("\n=== POST /api/users ===")
        val newUser = CreateUserRequest("John Doe", "Developer")
        val created = apiClient.createUser(newUser)
        println("Created: $created")

        println("\n=== PATCH /api/users/2 ===")
        val update = CreateUserRequest("Jane Smith", "Manager")
        val updated = apiClient.updateUser(2, update)
        println("Updated: $updated")

        println("\n=== JSON Serialization Demo ===")
        val jsonString = Json.encodeToString(newUser)
        println("kotlinx.serialization: $jsonString")
        val deserialized = Json.decodeFromString<CreateUserRequest>(jsonString)
        println("Deserialized: $deserialized")

        val mapper = ObjectMapper().registerKotlinModule()
        val jacksonJson = mapper.writeValueAsString(newUser)
        println("Jackson: $jacksonJson")
        val fromJackson = mapper.readValue(jacksonJson, CreateUserRequest::class.java)
        println("From Jackson: $fromJackson")

        println("\n=== 404 Test ===")
        val notFound = apiClient.getUser(99999)
        println("User 99999 exists? ${notFound != null}")
    } catch (e: Exception) {
        System.err.println("An error occurred:")
        e.printStackTrace()
    } finally {
        apiClient.close()
    }
}