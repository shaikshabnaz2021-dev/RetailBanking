package com.example.retailbanking.presentation.login

import androidx.lifecycle.ViewModel
import com.example.retailbanking.domain.usecase.LoginUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject



@HiltViewModel
class LoginViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    fun onUsernameChanged(value: String) {
        _uiState.value = _uiState.value.copy(username = value, error = null)
    }

    fun onPasswordChanged(value: String) {
        _uiState.value = _uiState.value.copy(password = value, error = null)
    }

    fun login() {
        val current = _uiState.value
        val result = loginUseCase(current.username.trim(), current.password)
        _uiState.value = if (result.isSuccess) {
            current.copy(isLoggedIn = true, error = null)
        } else {
            current.copy(error = result.exceptionOrNull()?.message ?: "Login failed.")
        }
    }

    fun clearSession() {
        _uiState.value = LoginUiState()
    }
}
