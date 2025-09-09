package com.example.cartshare.features.group.data.repository

import com.example.cartshare.core.data.MockData
import com.example.cartshare.core.domain.model.User
import com.example.cartshare.features.group.domain.model.Group
import com.example.cartshare.features.group.domain.model.ShoppingListItem
import com.example.cartshare.features.group.domain.repository.GroupRepository
import java.util.UUID

class FakeGroupRepositoryImpl : GroupRepository {
    override suspend fun createGroup(
        name: String,
        ownerId: String,
    ): Group {
        val owner = MockData.currentUser ?: throw Exception("User not signed in")
        val group =
            Group(
                UUID.randomUUID().toString(),
                name,
                listOf(owner),
                emptyList(),
                name,
                owner,
            )

        MockData.mockGroups += group
        return group
    }

    override suspend fun deleteGroup(groupId: String) {
        val index = MockData.mockGroups.indexOfFirst { it.id == groupId }
        if (index == -1) {
            throw Exception("Group not found")
        } else {
            val updatedGroups = MockData.mockGroups.toMutableList()
            updatedGroups.removeAt(index)
            MockData.mockGroups = updatedGroups
        }
    }

    override suspend fun addUser(
        groupId: String,
        user: User,
    ) {
        val index = MockData.mockGroups.indexOfFirst { it.id == groupId }
        if (index == -1) {
            throw Exception("Group not found")
        } else {
            val updatedGroups = MockData.mockGroups.toMutableList()
            val updatedGroup = updatedGroups[index].copy(members = updatedGroups[index].members + user)
            updatedGroups[index] = updatedGroup
            MockData.mockGroups = updatedGroups
        }
    }

    override suspend fun removeUser(
        groupId: String,
        userId: String,
    ) {
        val index = MockData.mockGroups.indexOfFirst { it.id == groupId }
        if (index == -1) {
            throw Exception("Group not found")
        } else {
            val updatedGroups = MockData.mockGroups.toMutableList()
            val updatedGroup =
                updatedGroups[index].copy(members = updatedGroups[index].members.filter { it.id != userId })
            if (updatedGroup.owner.id == userId) {
                throw Exception("Cannot remove owner")
            }
            updatedGroups[index] = updatedGroup
            MockData.mockGroups = updatedGroups
        }
    }

    override suspend fun getGroupById(groupId: String): Group? {
        return MockData.mockGroups.find { it.id == groupId }
    }

    override suspend fun getAllGroups(): List<Group> {
        return MockData.mockGroups
    }

    override suspend fun getGroupsForCurrentUser(): List<Group> {
        return MockData.mockGroups.filter {
            it.members.map { it.id }.contains(MockData.currentUser?.id)
        }
    }

    override suspend fun getGroupShoppingListItems(groupId: String): List<ShoppingListItem> {
        val group = MockData.mockGroups.find { it.id == groupId }
        return group?.listItems ?: emptyList()
    }

    override suspend fun addShoppingListItem(
        groupId: String,
        shoppingListItem: ShoppingListItem,
    ) {
        val index = MockData.mockGroups.indexOfFirst { it.id == groupId }
        if (index == -1) {
            throw Exception("Group not found")
        } else {
            val updatedGroups = MockData.mockGroups.toMutableList()
            val updatedGroup = updatedGroups[index].copy(listItems = updatedGroups[index].listItems + shoppingListItem)
            updatedGroups[index] = updatedGroup
            MockData.mockGroups = updatedGroups
        }
    }

    override suspend fun removeShoppingListItem(
        groupId: String,
        shoppingListItemId: String,
    ) {
        val index = MockData.mockGroups.indexOfFirst { it.id == groupId }
        if (index == -1) {
            throw Exception("Group not found")
        } else {
            val updatedGroups = MockData.mockGroups.toMutableList()
            val updatedGroup =
                updatedGroups[index].copy(listItems = updatedGroups[index].listItems.filter { it.id != shoppingListItemId })
            updatedGroups[index] = updatedGroup
            MockData.mockGroups = updatedGroups
        }
    }
}
