package com.example.cartshare.features.group.domain.usecase

import com.example.cartshare.core.data.firebase.FirebaseService

class GetGroupsForCurrentUserUseCase(private val firebaseRepository: FirebaseService) {
    suspend operator fun invoke() = firebaseRepository.getGroupsForCurrentUser()
}
