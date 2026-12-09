package com.example.retailbanking.domain.repository

import com.example.retailbanking.domain.model.Customer

interface CustomerRepository {
    suspend fun getCustomer(): Result<Customer>
}
