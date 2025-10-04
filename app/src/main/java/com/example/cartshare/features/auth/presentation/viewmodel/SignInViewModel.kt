package com.example.cartshare.features.auth.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cartshare.core.Resource
import com.example.cartshare.features.auth.domain.usecase.SignInUserUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class SignInUiState(
    val email: String = "",
    val password: String = "",
    val keepSignedIn: Boolean = false,
    val signInResource: Resource<Unit>? = null,
)

class SignInViewModel(private val signInUseCase: SignInUserUseCase) : ViewModel() {
    private val _uiState = MutableStateFlow(SignInUiState())
    val uiState: StateFlow<SignInUiState> = _uiState

    fun onEmailChanged(email: String) {
        _uiState.update { it.copy(email = email) }
    }

    fun onPasswordChanged(password: String) {
        _uiState.update { it.copy(password = password) }
    }

    fun onKeepSignedInChanged(keepSignedIn: Boolean) {
        _uiState.update { it.copy(keepSignedIn = keepSignedIn) }
    }

    fun onSignInClick() {
        viewModelScope.launch {
            _uiState.update { it.copy(signInResource = Resource.Loading) }
            val resource = signInUseCase(_uiState.value.email, _uiState.value.password)
            _uiState.update { it.copy(signInResource = resource) }
        }
    }
}
