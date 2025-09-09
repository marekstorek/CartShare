package com.example.cartshare.features.group.domain.usecase

import com.example.cartshare.features.group.domain.model.ShoppingListItem
import com.example.cartshare.features.group.domain.repository.GroupRepository

class AddShoppingListItemUseCase(private val groupRepository: GroupRepository) {
    suspend operator fun invoke(
        groupId: String,
        shoppingListItem: ShoppingListItem,
    ) {
//        if (groupId.isBlank()) {
//            throw IllegalArgumentException("Group id cannot be blank")
//        }
        // TODO check if item isn't already in
        groupRepository.addShoppingListItem(groupId, shoppingListItem)
    }
}
