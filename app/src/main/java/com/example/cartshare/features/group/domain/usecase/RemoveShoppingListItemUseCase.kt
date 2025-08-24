package com.example.cartshare.features.group.domain.usecase

import com.example.cartshare.features.group.domain.repository.GroupRepository

class RemoveShoppingListItemUseCase(private val groupRepository: GroupRepository) {
    suspend operator fun invoke(
        groupId: String,
        shoppingListItemId: String,
    ) {
        if (groupId.isBlank()) {
            throw IllegalArgumentException("Group id cannot be blank")
        }
        // TODO check if item is in group
        groupRepository.removeShoppingListItem(groupId, shoppingListItemId)
    }
}
