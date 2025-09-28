package com.example.cartshare.features.group.domain.usecase

import com.example.cartshare.core.Resource
import com.example.cartshare.features.group.domain.repository.GroupRepository

class InviteUserToGroupUseCase(
    private val repository: GroupRepository,
) {
    suspend operator fun invoke(
        groupId: String,
        userEmail: String,
    ) : Resource<Unit> {
        if (groupId.isBlank()) {
            return Resource.Error("Group id cannot be blank")
        }
        if (userEmail.isBlank()) {
            return Resource.Error("User email cannot be blank")
        }
        try {
            repository.inviteUser(groupId, userEmail)
            return Resource.Success(Unit)
        } catch (e: Exception) {
            return Resource.Error(e.message ?: "An unexpected error occurred")
        }
    }
}
