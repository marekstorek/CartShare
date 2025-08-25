package com.example.cartshare.features.group.data.repository

import com.example.cartshare.core.domain.model.User
import com.example.cartshare.features.group.data.mapper.toGroup
import com.example.cartshare.features.group.data.mapper.toShoppingListItem
import com.example.cartshare.features.group.data.mapper.toShoppingListItemDto
import com.example.cartshare.features.group.data.model.GroupDto
import com.example.cartshare.features.group.data.model.ShoppingListItemDto
import com.example.cartshare.features.group.domain.model.Group
import com.example.cartshare.features.group.domain.model.ShoppingListItem
import com.example.cartshare.features.group.domain.repository.GroupRepository
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class GroupRepositoryImpl(firestore: FirebaseFirestore) : GroupRepository {

    private val groups = firestore.collection("groups")

    override suspend fun createGroup(name: String): Group {
        val groupId = groups.document().id
        val groupDto = GroupDto(
            id = groupId,
            name = name,
            membersIds = emptyList(),
            inviteCode = "", // TODO generateInviteCode(),
            ownerId = "" // TODO pass current user id
        )
        groups.document(groupId).set(groupDto).await()
        // TODO fetch members, items and owner properly
        return groupDto.toGroup(
            members = emptyList(),
            owner = User(id = groupDto.ownerId, name = "", photoUrl = null, email = "", fcmToken = null, friendsIds = emptyList()), // TODO
            listItems = emptyList()
        )
    }

    override suspend fun deleteGroup(groupId: String) {
        groups.document(groupId).delete().await()
    }

    override suspend fun addUser(
        groupId: String,
        user: User
    ) {
        groups.document(groupId).update("membersIds", FieldValue.arrayUnion(user.id)).await()
    }

    override suspend fun removeUser(groupId: String, userId: String) {
        groups.document(groupId).update("membersIds", FieldValue.arrayRemove(userId)).await()
    }

    override suspend fun getGroupById(groupId: String): Group? {
        val snapshot = groups.document(groupId).get().await()
        val dto = snapshot.toObject(GroupDto::class.java) ?: return null

        // TODO fetch members, items and owner properly
        return dto.toGroup(
            members = emptyList(),
            owner = User(id = dto.ownerId, name = "", photoUrl = null, email = "", fcmToken = null, friendsIds = emptyList()), // TODO
            listItems = emptyList()
        )
    }

    override suspend fun getAllGroups(): List<Group> {
        val snapshot = groups.get().await()
        return snapshot.documents.mapNotNull {
            // TODO fetch members, items and owner properly
            val dto = it.toObject(GroupDto::class.java)
            dto?.toGroup(
                members = emptyList(),
                owner = User(id = dto.ownerId, name = "", photoUrl = null, email = "", fcmToken = null, friendsIds = emptyList()), // TODO
                listItems = emptyList()
            )
        }
    }

    override suspend fun getGroupShoppingListItems(groupId: String): List<ShoppingListItem> {
        val snapshot = groups.document(groupId).collection("shoppingList").get().await()
        return snapshot.documents.mapNotNull {
            val dto = it.toObject(ShoppingListItemDto::class.java)
            dto?.toShoppingListItem( // TODO fetch properly
                product = null,
                addedByUser = User(id = "", name = "", photoUrl = null, email = "", fcmToken = null, friendsIds = emptyList()), // TODO
                purchasedByUser = null,
                measurementType = null
            )
        }
    }

    override suspend fun addShoppingListItem(
        groupId: String,
        shoppingListItem: ShoppingListItem
    ) {
        val itemId = groups.document(groupId).collection("shoppingList").document().id
        val dto = shoppingListItem.copy(id = itemId).toShoppingListItemDto()

        groups.document(groupId).collection("shoppingList").document(itemId).set(dto).await()
    }

    override suspend fun removeShoppingListItem(
        groupId: String,
        shoppingListItemId: String
    ) {
        groups.document(groupId).collection("shoppingList").document(shoppingListItemId).delete().await()
    }
}