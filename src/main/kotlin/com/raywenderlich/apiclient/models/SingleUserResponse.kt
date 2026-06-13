package com.raywenderlich.apiclient.models

import kotlinx.serialization.Serializable

@Serializable
data class SingleUserResponse(
    val data: User
)