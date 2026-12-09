package com.example.retailbanking.domain.usecase

import com.example.retailbanking.domain.model.Customer
import com.example.retailbanking.domain.repository.CustomerRepository
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class GetCustomerUseCaseTest {
    private val repository = mockk<CustomerRepository>()
    private val useCase = GetCustomerUseCase(repository)

    @Test fun returnsCustomerWhenRepositorySucceeds() = runTest {
        val expected = Customer(1, "Leanne Graham", "Bret", "Sincere@april.biz")
        coEvery { repository.getCustomer() } returns Result.success(expected)

        val result = useCase()

        assertTrue(result.isSuccess)
        assertEquals(expected, result.getOrNull())
    }

    @Test fun propagatesRepositoryFailure() = runTest {
        val exception = IllegalStateException("Network unavailable")
        coEvery { repository.getCustomer() } returns Result.failure(exception)

        val result = useCase()

        assertTrue(result.isFailure)
        assertEquals("Network unavailable", result.exceptionOrNull()?.message)
    }
}
