package com.raywenderlich.apiclient

import com.raywenderlich.apiclient.models.CreateUserRequest
import kotlinx.coroutines.runBlocking
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test

class ApiClientTest {

    private lateinit var apiClient: ApiClient

    @BeforeEach
    fun setUp() {
        apiClient = ApiClient()   // создаём новый клиент перед каждым тестом
    }

    @Test
    fun `getUsers should return non-empty list for page 1`() = runBlocking {
        val response = apiClient.getUsers(1)
        assertTrue(response.data.isNotEmpty())
        assertEquals(1, response.page)
        assertEquals(12, response.total)  // в reqres.in всего 12 пользователей
    }

    @Test
    fun `getUser with existing id should return user`() = runBlocking {
        val user = apiClient.getUser(2)
        assertNotNull(user)
        assertEquals(2, user?.data?.id)
        assertEquals("janet.weaver@reqres.in", user?.data?.email)
    }

    @Test
    fun `getUser with non-existing id should return null`() = runBlocking {
        val user = apiClient.getUser(99999)
        assertNull(user)
    }

    @Test
    fun `createUser should return valid response`() = runBlocking {
        val request = CreateUserRequest("Test User", "QA")
        val response = apiClient.createUser(request)
        assertEquals("Test User", response.name)
        assertEquals("QA", response.job)
        assertNotNull(response.id)
        assertNotNull(response.createdAt)
    }
}