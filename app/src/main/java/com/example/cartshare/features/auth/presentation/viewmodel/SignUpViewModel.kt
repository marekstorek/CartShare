package com.example.cartshare.features.auth.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cartshare.core.Resource
import com.example.cartshare.features.auth.domain.usecase.SignUpUserUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class SignUpUiState(
    val firstName: String = "",
    val lastName: String = "",
    val email: String = "",
    val password: String = "",
    val passwordConfirm: String = "",
    val signUpResource: Resource<Unit>? = null,
)

class SignUpViewModel(private val signUpUserUseCase: SignUpUserUseCase) : ViewModel() {
    private val _uiState = MutableStateFlow(SignUpUiState())
    val uiState: StateFlow<SignUpUiState> = _uiState

    fun onFirstNameChanged(firstName: String) {
        _uiState.update { it.copy(firstName = firstName) }
    }

    fun onLastNameChanged(lastName: String) {
        _uiState.update { it.copy(lastName = lastName) }
    }

    fun onEmailChanged(email: String) {
        _uiState.update { it.copy(email = email) }
    }

    fun onPasswordChanged(password: String) {
        _uiState.update { it.copy(password = password) }
    }

    fun onPasswordConfirmChanged(passwordConfirm: String) {
        _uiState.update { it.copy(passwordConfirm = passwordConfirm) }
    }

    fun onSignUpClick() {
        viewModelScope.launch {
            _uiState.update { it.copy(signUpResource = Resource.Loading) }
            val resource = signUpUserUseCase(uiState.value.firstName, uiState.value.lastName, uiState.value.email, uiState.value.password)
            _uiState.update { it.copy(signUpResource = resource) }
        }
    }
}
