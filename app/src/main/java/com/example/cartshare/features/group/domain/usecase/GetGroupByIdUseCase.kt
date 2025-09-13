package com.example.cartshare.features.group.domain.usecase

import com.example.cartshare.features.group.domain.model.Group
import com.example.cartshare.features.group.domain.repository.GroupRepository
import kotlinx.coroutines.flow.Flow

class GetGroupByIdUseCase(private val groupRepository: GroupRepository) {
    operator fun invoke(groupId: String): Flow<Group?> {
        if (groupId.isBlank()) {
            throw IllegalArgumentException("Group id cannot be blank")
        }
        return groupRepository.getGroupById(groupId)
    }
}
