package com.example.cartshare.core.domain.usecase

import com.example.cartshare.core.domain.repository.UserRepository

class SignUpUserUseCase(private val userRepository: UserRepository) {
    suspend operator fun invoke(
        name: String,
        email: String,
        password: String,
    ) {
        if (name.isBlank()) throw IllegalArgumentException("Name cannot be blank")
        if (email.isBlank()) throw IllegalArgumentException("Email cannot be blank")

        userRepository.signUpUser(
            name = name,
            email = email,
            password = password,
        )
    }
}
