package com.example.cartshare.core.domain.usecase

import com.example.cartshare.core.domain.model.User
import com.example.cartshare.core.domain.repository.UserRepository

class GetAllUsersUseCase(private val userRepository: UserRepository) {
    suspend operator fun invoke(): List<User> {
        return userRepository.getAllUsers()
    }
}
