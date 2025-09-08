package com.example.cartshare.core.domain.usecase

import com.example.cartshare.core.domain.repository.UserRepository

class SignUpUserUseCase(private val userRepository: UserRepository) {
    suspend operator fun invoke(
        firstName: String,
        lastName: String,
        email: String,
        password: String,
    ) {
        if (firstName.isBlank()) throw IllegalArgumentException("Name cannot be blank")
        if (lastName.isBlank()) throw IllegalArgumentException("Name cannot be blank")
        if (email.isBlank()) throw IllegalArgumentException("Email cannot be blank")

        userRepository.signUpUser(
            firstName = firstName,
            lastName = lastName,
            email = email,
            password = password,
        )
    }
}
