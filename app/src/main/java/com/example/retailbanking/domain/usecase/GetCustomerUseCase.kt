package com.example.retailbanking.domain.usecase

import com.example.retailbanking.domain.model.Customer
import com.example.retailbanking.domain.repository.CustomerRepository
import javax.inject.Inject

class GetCustomerUseCase @Inject constructor(
    private val repository: CustomerRepository
) {
    suspend operator fun invoke(): Result<Customer> = repository.getCustomer()
}
