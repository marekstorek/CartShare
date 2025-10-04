package com.example.cartshare.features.group.domain.usecase

import com.example.cartshare.features.auth.domain.model.User
import com.example.cartshare.features.group.domain.repository.GroupRepository

class AddUserToGroupUseCase(private val groupRepository: GroupRepository) {
    suspend operator fun invoke(
        groupId: String,
        user: User,
    ) {
        if (groupId.isBlank()) {
            throw IllegalArgumentException("Group id cannot be blank")
        }
        // TODO check if user is already in group
        groupRepository.addUser(groupId, user)
    }
}
