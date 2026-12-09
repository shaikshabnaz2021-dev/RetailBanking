package com.example.retailbanking.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.retailbanking.domain.model.BankAccount
import com.example.retailbanking.domain.model.Customer
import com.example.retailbanking.domain.usecase.GetCustomerUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch




@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getCustomer: GetCustomerUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init { loadCustomer() }

    fun refresh() {
        loadCustomer()
    }

    private fun loadCustomer() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            getCustomer().fold(
                onSuccess = { customer ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false, customer = customer, error = null
                    )
                },
                onFailure = { throwable ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = throwable.message ?: "Unable to load customer details."
                    )
                }
            )
        }
    }
}
