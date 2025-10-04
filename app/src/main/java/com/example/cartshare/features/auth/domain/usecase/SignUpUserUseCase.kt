package com.example.cartshare.features.auth.domain.usecase

import com.example.cartshare.core.Resource
import com.example.cartshare.features.auth.domain.repository.UserRepository

class SignUpUserUseCase(private val userRepository: UserRepository) {
    suspend operator fun invoke(
        firstName: String,
        lastName: String,
        email: String,
        password: String,
    ): Resource<Unit> {
        if (firstName.isBlank()) return Resource.Error("Name cannot be blank")
        if (lastName.isBlank()) return Resource.Error("Name cannot be blank")
        if (email.isBlank()) return Resource.Error("Email cannot be blank")
        return try {
            Resource.Success(
                userRepository.signUpUser(
                    firstName = firstName,
                    lastName = lastName,
                    email = email,
                    password = password,
                ),
            )
        } catch (e: Exception) {
            Resource.Error(e.message ?: "An unknown error occurred")
        }
    }
}
