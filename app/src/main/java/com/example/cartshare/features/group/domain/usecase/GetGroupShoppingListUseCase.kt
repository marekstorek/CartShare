package com.example.cartshare.features.group.domain.usecase

import com.example.cartshare.features.group.domain.model.ShoppingListItem
import com.example.cartshare.features.group.domain.repository.GroupRepository

class GetGroupShoppingListUseCase(private val groupRepository: GroupRepository) {
    suspend operator fun invoke(groupId: String): List<ShoppingListItem> {
        if (groupId.isBlank()) {
            throw IllegalArgumentException("Group id cannot be blank")
        }
        return groupRepository.getGroupShoppingListItems(groupId)
    }
}
