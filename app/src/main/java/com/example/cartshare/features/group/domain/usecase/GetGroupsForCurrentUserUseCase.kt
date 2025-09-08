package com.example.cartshare.features.group.domain.usecase

import com.example.cartshare.features.group.domain.repository.GroupRepository

class GetGroupsForCurrentUserUseCase(private val groupRepository: GroupRepository) {
    suspend operator fun invoke() = groupRepository.getGroupsForCurrentUser()
}
