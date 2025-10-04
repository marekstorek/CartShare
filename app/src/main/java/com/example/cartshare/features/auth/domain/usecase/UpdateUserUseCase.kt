package com.example.cartshare.features.auth.domain.usecase

import com.example.cartshare.features.auth.domain.model.User
import com.example.cartshare.features.auth.domain.repository.UserRepository

class UpdateUserUseCase(private val userRepository: UserRepository) {
    suspend operator fun invoke(user: User) {
        if (user.id.isBlank()) throw IllegalArgumentException("User ID cannot be blank")
        if (user.firstName.isBlank()) throw IllegalArgumentException("First name cannot be blank")
        if (user.lastName.isBlank()) throw IllegalArgumentException("Last name cannot be blank")
        if (user.email.isBlank()) throw IllegalArgumentException("User email cannot be blank")
        userRepository.updateUser(user)
    }
}
