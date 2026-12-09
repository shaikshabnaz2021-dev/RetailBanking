package com.example.retailbanking.domain.usecase

import org.junit.Assert.*
import org.junit.Test

class LoginUseCaseTest {
    private val useCase = LoginUseCase()

    @Test fun validCredentialsSucceed() {
        assertTrue(useCase("testuser", "Password123").isSuccess)
    }

    @Test fun invalidCredentialsFail() {
        val result = useCase("testuser", "wrong")
        assertTrue(result.isFailure)
        assertEquals("Invalid username or password.", result.exceptionOrNull()?.message)
    }

    @Test fun blankCredentialsFail() {
        assertTrue(useCase("", "").isFailure)
    }
}
