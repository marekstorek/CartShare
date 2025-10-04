package com.example.cartshare.features.auth.domain.usecase

import com.example.cartshare.features.auth.domain.repository.UserRepository

class GetCurrentUserUseCase(private val userRepository: UserRepository) {
    suspend operator fun invoke() = userRepository.getCurrentUser()
}
