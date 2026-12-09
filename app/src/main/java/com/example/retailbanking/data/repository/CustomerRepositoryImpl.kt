package com.example.retailbanking.data.repository

import com.example.retailbanking.data.remote.UsersApi
import com.example.retailbanking.domain.model.Customer
import com.example.retailbanking.domain.repository.CustomerRepository
import javax.inject.Inject

class CustomerRepositoryImpl @Inject constructor(
    private val api: UsersApi
) : CustomerRepository {
    override suspend fun getCustomer(): Result<Customer> = runCatching {
        api.getUsers().firstOrNull()?.toDomain()
            ?: error("The customer service returned no users.")
    }
}
