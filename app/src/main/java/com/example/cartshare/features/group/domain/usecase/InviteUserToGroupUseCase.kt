package com.example.cartshare.features.group.domain.usecase

import com.example.cartshare.features.group.domain.repository.GroupRepository

class InviteUserToGroupUseCase(
    private val repository: GroupRepository,
) {
    suspend operator fun invoke(
        groupId: String,
        userEmail: String,
    ) = repository.inviteUser(groupId, userEmail)
}
