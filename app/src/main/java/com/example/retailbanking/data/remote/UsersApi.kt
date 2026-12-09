package com.example.retailbanking.data.remote

import retrofit2.http.GET

interface UsersApi {
    @GET("users")
    suspend fun getUsers(): List<UserDto>
}
