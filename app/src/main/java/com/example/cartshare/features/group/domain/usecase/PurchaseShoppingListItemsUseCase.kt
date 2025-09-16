package com.example.cartshare.features.group.domain.usecase

import com.example.cartshare.features.group.domain.repository.GroupRepository

class PurchaseShoppingListItemsUseCase(private val repository: GroupRepository) {
    suspend operator fun invoke(
        groupId: String,
        shoppingListItemsIds: List<String>,
    ) {
        if (groupId.isBlank()) throw IllegalArgumentException("Group ID cannot be blank")
        repository.purchaseShoppingListItems(groupId, shoppingListItemsIds)
    }
}
