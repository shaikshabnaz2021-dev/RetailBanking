package com.example.retailbanking.presentation.home

import com.example.retailbanking.domain.model.BankAccount
import com.example.retailbanking.domain.model.Customer

data class HomeUiState(
    val isLoading: Boolean = true,
    val customer: Customer? = null,
    val accounts: List<BankAccount> = demoAccounts,
    val error: String? = null
)


private val demoAccounts = listOf(
    BankAccount("Current Account", "**** 1234", "£5,250.00"),
    BankAccount("Savings Account", "**** 5678", "£12,750.00"),
    BankAccount("Credit Card", "**** 9012", "£1,200.00")
)