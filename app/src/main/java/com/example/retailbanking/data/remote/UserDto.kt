package com.example.retailbanking.data.remote

import kotlinx.serialization.Serializable
import com.example.retailbanking.domain.model.Customer

@Serializable
data class UserDto(
    val id: Int,
    val name: String,
    val username: String,
    val email: String
) {
    fun toDomain() = Customer(id = id, name = name, username = username, email = email)
}
