package com.example.cartshare.features.auth.domain.usecase

import com.example.cartshare.features.auth.domain.model.User
import com.example.cartshare.features.auth.domain.repository.UserRepository

class GetAllUsersUseCase(private val userRepository: UserRepository) {
    suspend operator fun invoke(): List<User> {
        return userRepository.getAllUsers()
    }
}
