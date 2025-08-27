package com.example.cartshare.core.domain.usecase

import com.example.cartshare.core.domain.repository.UserRepository

class SignInUserUseCase(private val userRepository: UserRepository) {
    suspend operator fun invoke(
        email: String,
        password: String,
    ) {
        if (email.isBlank()) throw IllegalArgumentException("Email cannot be blank")
        if (password.isBlank()) throw IllegalArgumentException("Password cannot be blank")
        userRepository.signInUser(email, password)
    }
}
