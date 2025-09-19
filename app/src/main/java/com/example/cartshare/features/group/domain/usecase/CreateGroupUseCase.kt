package com.example.cartshare.features.group.domain.usecase

import com.example.cartshare.core.Resource
import com.example.cartshare.features.group.domain.model.Group
import com.example.cartshare.features.group.domain.repository.GroupRepository

class CreateGroupUseCase(private val groupRepository: GroupRepository) {
    suspend operator fun invoke(
        name: String,
        ownerId: String,
    ): Resource<Group> {
        if (name.isBlank()) {
            return Resource.Error("Group name cannot be blank")
        }
        try {
            return Resource.Success(groupRepository.createGroup(name, ownerId))
        } catch (e: Exception) {
            return Resource.Error(e.message ?: "An unexpected error occurred")
        }
    }
}
