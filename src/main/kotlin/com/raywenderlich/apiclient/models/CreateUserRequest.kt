package com.raywenderlich.apiclient.models

import kotlinx.serialization.Serializable

@Serializable
data class CreateUserRequest(
    val name: String,
    val job: String
)