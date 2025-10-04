package com.example.cartshare.features.group.domain.repository

import com.example.cartshare.features.auth.domain.model.User
import com.example.cartshare.features.group.domain.model.Group
import com.example.cartshare.features.group.domain.model.ShoppingListItem
import kotlinx.coroutines.flow.Flow

interface GroupRepository {
    suspend fun createGroup(
        name: String,
        ownerId: String,
    ): Group

    suspend fun deleteGroup(groupId: String)

    suspend fun addUser(
        groupId: String,
        user: User,
    )

    suspend fun removeUser(
        groupId: String,
        userId: String,
    )

    suspend fun inviteUser(
        groupId: String,
        userEmail: String,
    )

    fun getGroupById(groupId: String): Flow<Group?>

    suspend fun getAllGroups(): List<Group>

    fun getGroupsForCurrentUser(): Flow<List<Group>>

    fun getGroupShoppingListItems(groupId: String): Flow<List<ShoppingListItem>>

    suspend fun addShoppingListItem(
        groupId: String,
        shoppingListItem: ShoppingListItem,
    )

    suspend fun removeShoppingListItem(
        groupId: String,
        shoppingListItemId: String,
    )

    suspend fun purchaseShoppingListItems(
        groupId: String,
        purchasedShoppingListItemsIds: List<String>,
    )
}
