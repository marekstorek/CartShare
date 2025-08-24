package com.example.cartshare.features.group.domain.usecase

import com.example.cartshare.features.group.domain.model.Group
import com.example.cartshare.features.group.domain.repository.GroupRepository

class GetGroupByIdUseCase(private val groupRepository: GroupRepository) {
    suspend operator fun invoke(groupId: String): Group? {
        if (groupId.isBlank()) {
            throw IllegalArgumentException("Group id cannot be blank")
        }
        return groupRepository.getGroupById(groupId)
    }
}
