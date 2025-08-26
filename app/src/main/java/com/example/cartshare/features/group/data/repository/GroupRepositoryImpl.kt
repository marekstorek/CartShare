package com.example.cartshare.features.group.data.repository

import com.example.cartshare.core.domain.model.User
import com.example.cartshare.core.domain.repository.UserRepository
import com.example.cartshare.features.group.data.mapper.toGroup
import com.example.cartshare.features.group.data.mapper.toShoppingListItem
import com.example.cartshare.features.group.data.mapper.toShoppingListItemDto
import com.example.cartshare.features.group.data.model.GroupDto
import com.example.cartshare.features.group.data.model.ShoppingListItemDto
import com.example.cartshare.features.group.domain.model.Group
import com.example.cartshare.features.group.domain.model.ShoppingListItem
import com.example.cartshare.features.group.domain.repository.GroupRepository
import com.example.cartshare.features.product.domain.repository.MeasurementTypeRepository
import com.example.cartshare.features.product.domain.repository.ProductRepository
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.tasks.await

class GroupRepositoryImpl(
    private val firestore: FirebaseFirestore,
    private val userRepository: UserRepository,
    private val productRepository: ProductRepository,
    private val measurementTypeRepository: MeasurementTypeRepository,
) : GroupRepository {
    private val groups = firestore.collection("groups")

    override suspend fun createGroup(
        name: String,
        ownerId: String,
    ): Group {
        val groupId = groups.document().id
        val groupDto =
            GroupDto(
                id = groupId,
                name = name,
                membersIds = listOf(ownerId),
                inviteCode = generateInviteCode(),
                ownerId = ownerId,
            )
        groups.document(groupId).set(groupDto).await()
        val owner = userRepository.getUserById(ownerId) ?: throw Exception("Owner not found")

        return groupDto.toGroup(
            members = listOf(owner),
            owner = owner,
            listItems = emptyList(),
        )
    }

    override suspend fun deleteGroup(groupId: String) {
        groups.document(groupId).delete().await()
    }

    override suspend fun addUser(
        groupId: String,
        user: User,
    ) {
        groups.document(groupId).update("membersIds", FieldValue.arrayUnion(user.id)).await()
    }

    override suspend fun removeUser(
        groupId: String,
        userId: String,
    ) {
        groups.document(groupId).update("membersIds", FieldValue.arrayRemove(userId)).await()
    }

    override suspend fun getGroupById(groupId: String): Group? =
        coroutineScope {
            val snapshot = groups.document(groupId).get().await()
            val dto = snapshot.toObject(GroupDto::class.java) ?: return@coroutineScope null

            val group = resolveGroup(dto)

            return@coroutineScope group
        }

    override suspend fun getAllGroups(): List<Group> {
        val snapshot = groups.get().await()
        return snapshot.documents.mapNotNull {
            val dto = it.toObject(GroupDto::class.java) ?: return@mapNotNull null
            resolveGroup(dto)
        }
    }

    override suspend fun getGroupShoppingListItems(groupId: String): List<ShoppingListItem> {
        val snapshot = groups.document(groupId).collection("shoppingList").get().await()
        val dtoList = snapshot.documents.mapNotNull { it.toObject(ShoppingListItemDto::class.java) }

        return resolveGroupShoppingList(dtoList)
    }

    override suspend fun addShoppingListItem(
        groupId: String,
        shoppingListItem: ShoppingListItem,
    ) {
        val itemId = groups.document(groupId).collection("shoppingList").document().id
        val dto = shoppingListItem.copy(id = itemId).toShoppingListItemDto()

        groups.document(groupId).collection("shoppingList").document(itemId).set(dto).await()
    }

    override suspend fun removeShoppingListItem(
        groupId: String,
        shoppingListItemId: String,
    ) {
        groups.document(groupId).collection("shoppingList").document(shoppingListItemId).delete().await()
    }

    private fun generateInviteCode(): String {
        return (0..9999999).random().toString()
    }

    private suspend fun resolveGroup(dto: GroupDto): Group =
        coroutineScope {
            val membersDeferred =
                dto.membersIds.map { memberId ->
                    async { userRepository.getUserById(memberId) }
                }
            val listItemsDeferred = async { getGroupShoppingListItems(dto.id) }

            val members = membersDeferred.mapNotNull { it.await() }
            val listItems = listItemsDeferred.await()
            val owner = members.find { it.id == dto.ownerId } ?: throw IllegalStateException("Owner not found")
            return@coroutineScope dto.toGroup(
                members = members,
                owner = owner,
                listItems = listItems,
            )
        }

    private suspend fun resolveGroupShoppingList(dtoList: List<ShoppingListItemDto>): List<ShoppingListItem> =
        coroutineScope {
            val productsIds = dtoList.mapNotNull { it.productId }.distinct()
            val measurementTypesIds = dtoList.mapNotNull { it.measurementTypeId }.distinct()
            val usersIds =
                dtoList.flatMap {
                    listOfNotNull(it.addedByUserId, it.purchasedByUserId)
                }.distinct()

            val usersDeferred =
                usersIds.map {
                    async { userRepository.getUserById(it) }
                }
            val measurementTypeDeferred =
                measurementTypesIds.map {
                    async { measurementTypeRepository.getMeasurementTypeById(it) }
                }
            val productDeferred =
                productsIds.map {
                    async { productRepository.getProductById(it) }
                }

            val products = productDeferred.mapNotNull { it.await() }
            val measurementTypes = measurementTypeDeferred.mapNotNull { it.await() }
            val users = usersDeferred.mapNotNull { it.await() }

            val listItems =
                dtoList.map { dto ->
                    val product = products.find { dto.productId == it.id }
                    val measurementType = measurementTypes.find { dto.measurementTypeId == it.id }
                    val addedByUser = users.find { dto.addedByUserId == it.id } ?: throw IllegalStateException("Added by user not found")
                    val purchasedByUser = users.find { dto.purchasedByUserId == it.id }

                    dto.toShoppingListItem(
                        product = product,
                        addedByUser = addedByUser,
                        purchasedByUser = purchasedByUser,
                        measurementType = measurementType,
                    )
                }
            return@coroutineScope listItems
        }
}
