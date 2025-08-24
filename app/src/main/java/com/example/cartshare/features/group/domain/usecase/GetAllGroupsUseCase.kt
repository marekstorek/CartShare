package com.example.cartshare.features.group.domain.usecase

import com.example.cartshare.features.group.domain.model.Group
import com.example.cartshare.features.group.domain.repository.GroupRepository

class GetAllGroupsUseCase(private val groupRepository: GroupRepository) {
    suspend operator fun invoke(): List<Group> {
        return groupRepository.getAllGroups()
    }
}
