package com.example.cartshare.core.domain.usecase

import com.example.cartshare.core.domain.model.User
import com.example.cartshare.core.domain.repository.UserRepository

class UpdateUserUseCase(private val userRepository: UserRepository) {
    suspend operator fun invoke(user: User) {
        if (user.id.isBlank()) throw IllegalArgumentException("User ID cannot be blank")
        if (user.name.isBlank()) throw IllegalArgumentException("User name cannot be blank")
        if (user.email.isBlank()) throw IllegalArgumentException("User email cannot be blank")
        userRepository.updateUser(user)
    }
}
