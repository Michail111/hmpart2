package com.raywenderlich.apiclient.models

import kotlinx.serialization.Serializable

@Serializable
data class UserResponse(
    val page: Int,           // текущая страница
    val per_page: Int,       // сколько элементов на странице
    val total: Int,          // всего пользователей
    val total_pages: Int,    // всего страниц
    val data: List<User>     // список пользователей на этой странице
)