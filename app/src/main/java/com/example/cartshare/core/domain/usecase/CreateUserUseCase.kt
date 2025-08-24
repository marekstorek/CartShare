package com.example.cartshare.core.domain.usecase

import com.example.cartshare.core.domain.repository.UserRepository

class CreateUserUseCase(private val userRepository: UserRepository) {
    suspend operator fun invoke(
        name: String,
        email: String,
        photoUrl: String? = null,
        fcmToken: String? = null,
    ) {
        if (name.isBlank()) throw IllegalArgumentException("Name cannot be blank")
        if (email.isBlank()) throw IllegalArgumentException("Email cannot be blank")

        userRepository.createUser(name, email, photoUrl, fcmToken)
    }
}
