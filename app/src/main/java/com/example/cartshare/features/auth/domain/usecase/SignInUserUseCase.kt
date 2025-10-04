package com.example.cartshare.features.auth.domain.usecase

import com.example.cartshare.core.Resource
import com.example.cartshare.features.auth.domain.repository.UserRepository

class SignInUserUseCase(private val userRepository: UserRepository) {
    suspend operator fun invoke(
        email: String,
        password: String,
    ): Resource<Unit> {
        if (email.isBlank()) return Resource.Error("Email cannot be blank")
        if (password.isBlank()) return Resource.Error("Password cannot be blank")
        return try {
            Resource.Success(userRepository.signInUser(email, password))
        } catch (e: Exception) {
            Resource.Error(e.message ?: "An unknown error occurred")
        }
    }
}
