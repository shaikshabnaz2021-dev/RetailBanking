package com.example.retailbanking.domain.model

data class Customer(
    val id: Int,
    val name: String,
    val username: String,
    val email: String
)

data class BankAccount(
    val type: String,
    val maskedNumber: String,
    val balance: String
)
