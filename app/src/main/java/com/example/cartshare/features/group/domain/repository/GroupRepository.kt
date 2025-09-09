package com.example.cartshare.features.group.domain.repository

import com.example.cartshare.core.domain.model.User
import com.example.cartshare.features.group.domain.model.Group
import com.example.cartshare.features.group.domain.model.ShoppingListItem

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

    suspend fun getGroupById(groupId: String): Group?

    suspend fun getAllGroups(): List<Group>

    suspend fun getGroupsForCurrentUser(): List<Group>

    suspend fun getGroupShoppingListItems(groupId: String): List<ShoppingListItem>

    suspend fun addShoppingListItem(
        groupId: String,
        shoppingListItem: ShoppingListItem,
    )

    suspend fun removeShoppingListItem(
        groupId: String,
        shoppingListItemId: String,
    )
}
