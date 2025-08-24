package com.example.cartshare.core.domain.usecase

import com.example.cartshare.core.domain.model.User
import com.example.cartshare.core.domain.repository.UserRepository

class GetUserUseCase(private val userRepository: UserRepository) {
    suspend operator fun invoke(userId: String): User? {
        if (userId.isBlank()) throw IllegalArgumentException("User ID cannot be blank")
        return userRepository.getUserById(userId)
    }
}
