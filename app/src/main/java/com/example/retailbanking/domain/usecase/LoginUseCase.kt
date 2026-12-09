package com.example.retailbanking.domain.usecase

import javax.inject.Inject

class LoginUseCase @Inject constructor() {
    operator fun invoke(username: String, password: String): Result<Unit> {
        if (username.isBlank() || password.isBlank()) {
            return Result.failure(IllegalArgumentException("Username and password are required."))
        }
        return if (username == DEMO_USERNAME && password == DEMO_PASSWORD) {
            Result.success(Unit)
        } else {
            Result.failure(IllegalArgumentException("Invalid username or password."))
        }
    }

    companion object {
        const val DEMO_USERNAME = "testuser"
        const val DEMO_PASSWORD = "Password123"
    }
}
