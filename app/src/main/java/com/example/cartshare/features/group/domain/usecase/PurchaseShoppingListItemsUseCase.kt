package com.example.cartshare.features.group.domain.usecase

import com.example.cartshare.core.Resource
import com.example.cartshare.features.group.domain.repository.GroupRepository

class PurchaseShoppingListItemsUseCase(private val repository: GroupRepository) {
    suspend operator fun invoke(
        groupId: String,
        shoppingListItemsIds: List<String>,
    ): Resource<Unit> {
        if (groupId.isBlank()) return Resource.Error("Group ID cannot be blank")
        try {
            repository.purchaseShoppingListItems(groupId, shoppingListItemsIds)
            return Resource.Success(Unit)
        } catch (e: Exception) {
            return Resource.Error(e.message ?: "Failed to purchase items")
        }
    }
}
