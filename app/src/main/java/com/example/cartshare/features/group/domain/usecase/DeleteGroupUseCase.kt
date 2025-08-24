package com.example.cartshare.features.group.domain.usecase

import com.example.cartshare.features.group.domain.repository.GroupRepository

class DeleteGroupUseCase(private val groupRepository: GroupRepository) {
    suspend operator fun invoke(groupId: String) {
        if (groupId.isBlank()) {
            throw IllegalArgumentException("Group id cannot be blank")
        }
        // TODO check if group exists
        groupRepository.deleteGroup(groupId)
    }
}
