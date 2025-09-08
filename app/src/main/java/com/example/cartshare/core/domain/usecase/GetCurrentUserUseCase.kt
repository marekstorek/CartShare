package com.example.cartshare.core.domain.usecase

import com.example.cartshare.core.domain.repository.UserRepository

class GetCurrentUserUseCase(private val userRepository: UserRepository) {
    suspend operator fun invoke() = userRepository.getCurrentUser()
}
