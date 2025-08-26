package com.example.cartshare.features.group.domain.usecase

import com.example.cartshare.features.group.domain.model.Group
import com.example.cartshare.features.group.domain.repository.GroupRepository

class CreateGroupUseCase(private val groupRepository: GroupRepository) {
    suspend operator fun invoke(
        name: String,
        ownerId: String,
    ): Group {
        if (name.isBlank()) {
            throw IllegalArgumentException("Group name cannot be blank")
        }
        return groupRepository.createGroup(name, ownerId)
    }
}
