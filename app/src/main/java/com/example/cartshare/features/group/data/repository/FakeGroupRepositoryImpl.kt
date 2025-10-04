package com.example.cartshare.features.group.data.repository

import com.example.cartshare.core.data.FakeRepoDelays
import com.example.cartshare.core.data.MockData
import com.example.cartshare.features.auth.domain.model.User
import com.example.cartshare.features.group.domain.model.Group
import com.example.cartshare.features.group.domain.model.ShoppingListItem
import com.example.cartshare.features.group.domain.repository.GroupRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.mapLatest
import kotlinx.coroutines.flow.onStart
import java.util.UUID

class FakeGroupRepositoryImpl : GroupRepository {
    override suspend fun createGroup(
        name: String,
        ownerId: String,
    ): Group {
        val owner = MockData.currentUser ?: throw Exception("User not signed in")
        delay(FakeRepoDelays.SHORT_DELAY)
        val group =
            Group(
                UUID.randomUUID().toString(),
                name,
                listOf(owner),
                emptyList(),
                name,
                owner,
            )
        MockData.addMockGroup(group)
        return group
    }

    override suspend fun deleteGroup(groupId: String) {
        delay(FakeRepoDelays.SHORT_DELAY)
        MockData.deleteMockGroup(groupId)
    }

    override suspend fun addUser(
        groupId: String,
        user: User,
    ) {
        val index = MockData.mockGroups.value.indexOfFirst { it.id == groupId }
        delay(FakeRepoDelays.SHORT_DELAY)
        if (index == -1) {
            throw Exception("Group not found")
        } else {
            val updatedGroups = MockData.mockGroups.value.toMutableList()
            val updatedGroup = updatedGroups[index].copy(members = updatedGroups[index].members + user)
            MockData.updateMockGroup(updatedGroup)
        }
    }

    override suspend fun removeUser(
        groupId: String,
        userId: String,
    ) {
        val index = MockData.mockGroups.value.indexOfFirst { it.id == groupId }
        delay(FakeRepoDelays.SHORT_DELAY)
        if (index == -1) {
            throw Exception("Group not found")
        } else {
            val updatedGroups = MockData.mockGroups.value.toMutableList()
            val updatedGroup =
                updatedGroups[index].copy(members = updatedGroups[index].members.filter { it.id != userId })
            if (updatedGroup.owner.id == userId) {
                throw Exception("Cannot remove owner")
            }
            MockData.updateMockGroup(updatedGroup)
        }
    }

    override suspend fun inviteUser(
        groupId: String,
        userEmail: String,
    ) {
        val index = MockData.mockGroups.value.indexOfFirst { it.id == groupId }
        delay(FakeRepoDelays.MEDIUM_DELAY)
        if (index == -1) {
            throw Exception("Group not found")
        } else {
            val updatedGroups = MockData.mockGroups.value.toMutableList()
            val newUser = MockData.users.find { it.email == userEmail } ?: throw Exception("User not found")
            val updatedGroup =
                updatedGroups[index].copy(
                    members = updatedGroups[index].members + newUser,
                )
            MockData.updateMockGroup(updatedGroup)
        }
    }

    override fun getGroupById(groupId: String): Flow<Group?> {
        return MockData.mockGroups
            .mapLatest {
                delay(FakeRepoDelays.FLOW_DELAY)
                it.find { it.id == groupId }
            }
            .onStart { delay(FakeRepoDelays.SHORT_DELAY) }
    }

    override suspend fun getAllGroups(): List<Group> {
        delay(FakeRepoDelays.MEDIUM_DELAY)
        return MockData.mockGroups.value
    }

    override fun getGroupsForCurrentUser(): Flow<List<Group>> {
        return MockData.mockGroups
            .map { groups ->
                delay(FakeRepoDelays.FLOW_DELAY)
                groups.filter { group ->
                    group.members.any { it.id == MockData.currentUser?.id }
                }
            }
            .onStart { delay(FakeRepoDelays.MEDIUM_DELAY) }
    }

    override fun getGroupShoppingListItems(groupId: String): Flow<List<ShoppingListItem>> {
        return MockData.mockGroups
            .map { groups ->
                delay(FakeRepoDelays.FLOW_DELAY)
                groups.find { it.id == groupId }?.listItems ?: emptyList()
            }
            .onStart { FakeRepoDelays.SHORT_DELAY }
    }

    override suspend fun addShoppingListItem(
        groupId: String,
        shoppingListItem: ShoppingListItem,
    ) {
        delay(FakeRepoDelays.SHORT_DELAY)
        val index = MockData.mockGroups.value.indexOfFirst { it.id == groupId }
        if (index == -1) {
            throw Exception("Group not found")
        } else {
            val updatedGroups = MockData.mockGroups.value.toMutableList()
            val updatedGroup = updatedGroups[index].copy(listItems = updatedGroups[index].listItems + shoppingListItem)
            MockData.updateMockGroup(updatedGroup)
        }
    }

    override suspend fun removeShoppingListItem(
        groupId: String,
        shoppingListItemId: String,
    ) {
        delay(FakeRepoDelays.SHORT_DELAY)
        val index = MockData.mockGroups.value.indexOfFirst { it.id == groupId }
        if (index == -1) {
            throw Exception("Group not found")
        } else {
            val updatedGroups = MockData.mockGroups.value.toMutableList()
            val updatedGroup =
                updatedGroups[index].copy(listItems = updatedGroups[index].listItems.filter { it.id != shoppingListItemId })
            MockData.updateMockGroup(updatedGroup)
        }
    }

    override suspend fun purchaseShoppingListItems(
        groupId: String,
        purchasedShoppingListItemsIds: List<String>,
    ) {
        val index = MockData.mockGroups.value.indexOfFirst { it.id == groupId }
        delay(FakeRepoDelays.LONG_DELAY)
        if (index == -1) {
            throw Exception("Group not found")
        } else {
            val updatedGroups = MockData.mockGroups.value.toMutableList()
            val originalListItems = updatedGroups[index].listItems.toMutableList()
            val updatedListItems =
                originalListItems.map {
                    if (purchasedShoppingListItemsIds.contains(it.id)) {
                        it.copy(isPurchased = true)
                    } else {
                        it
                    }
                }
            val updatedGroup = updatedGroups[index].copy(listItems = updatedListItems)
            MockData.updateMockGroup(updatedGroup)
        }
    }
}
