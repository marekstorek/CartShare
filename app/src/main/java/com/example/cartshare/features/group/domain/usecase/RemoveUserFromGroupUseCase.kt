package com.example.cartshare.features.group.domain.usecase

import com.example.cartshare.features.group.domain.repository.GroupRepository

class RemoveUserFromGroupUseCase(private val groupRepository: GroupRepository) {
    suspend operator fun invoke(
        groupId: String,
        userId: String,
    ) {
        if (groupId.isBlank()) {
            throw IllegalArgumentException("Group id cannot be blank")
        }
        // TODO check if user is in group
        groupRepository.removeUser(groupId, userId)
    }
}
