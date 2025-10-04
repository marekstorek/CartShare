package com.example.cartshare.features.group.data.repository

import com.example.cartshare.core.data.firebase.FirebaseService
import com.example.cartshare.features.auth.domain.model.User
import com.example.cartshare.features.auth.domain.repository.UserRepository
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
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.mapLatest
import java.time.Instant

class GroupRepositoryImpl(
    private val firebaseService: FirebaseService,
    private val userRepository: UserRepository,
    private val productRepository: ProductRepository,
    private val measurementTypeRepository: MeasurementTypeRepository,
) : GroupRepository {
    override suspend fun createGroup(
        name: String,
        ownerId: String,
    ): Group {
        val groupId = firebaseService.generateGroupId()
        val groupDto =
            GroupDto(
                id = groupId,
                name = name,
                membersIds = listOf(ownerId),
                inviteCode = generateInviteCode(),
                ownerId = ownerId,
            )
        firebaseService.createGroup(groupDto)

        val owner = userRepository.getUserById(ownerId) ?: throw Exception("Owner not found")

        return groupDto.toGroup(
            members = listOf(owner),
            owner = owner,
            listItems = emptyList(),
        )
    }

    override suspend fun deleteGroup(groupId: String) {
        firebaseService.deleteGroup(groupId)
    }

    override suspend fun addUser(
        groupId: String,
        user: User,
    ) {
        firebaseService.addUser(groupId, user.id)
    }

    override suspend fun removeUser(
        groupId: String,
        userId: String,
    ) {
        firebaseService.removeUser(groupId, userId)
    }

    override suspend fun inviteUser(
        groupId: String,
        userEmail: String,
    ) {
        val userDto = firebaseService.getUserByEmail(userEmail) ?: throw Exception("User not found")
        firebaseService.addUser(groupId, userDto.id)
        // TODO instead of direct adding, candidate will be sent a message to confirm invitation
    }

    override fun getGroupById(groupId: String): Flow<Group?> {
        return firebaseService.getGroupById(groupId).mapLatest { dto ->
            if (dto == null) null else resolveGroup(dto)
        }
    }

    override suspend fun getAllGroups(): List<Group> {
        return firebaseService.getAllGroups().map { dto ->
            resolveGroup(dto)
        }
    }

    override fun getGroupsForCurrentUser(): Flow<List<Group>> {
        return firebaseService.getGroupsForCurrentUser().mapLatest { dtoList ->
            dtoList.map { dto ->
                resolveGroup(dto)
            }
        }
    }

    override fun getGroupShoppingListItems(groupId: String): Flow<List<ShoppingListItem>> {
        return firebaseService.getGroupShoppingListItems(groupId).mapLatest { dtoList ->
            resolveGroupShoppingList(dtoList)
        }
    }

    override suspend fun addShoppingListItem(
        groupId: String,
        shoppingListItem: ShoppingListItem,
    ) {
        val itemId = firebaseService.generateShoppingListId(groupId)
        val dto = shoppingListItem.copy(id = itemId).toShoppingListItemDto()
        firebaseService.addShoppingListItem(groupId, dto)
    }

    override suspend fun removeShoppingListItem(
        groupId: String,
        shoppingListItemId: String,
    ) {
        firebaseService.removeShoppingListItem(groupId, shoppingListItemId)
    }

    override suspend fun purchaseShoppingListItems(
        groupId: String,
        purchasedShoppingListItemsIds: List<String>,
    ) {
        val currentUserId = firebaseService.getCurrentUserId() ?: throw IllegalStateException("User not authenticated")

        firebaseService.purchaseShoppingListItems(groupId, purchasedShoppingListItemsIds, currentUserId, Instant.now())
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
            val listItemsDeferred =
                async {
                    val dtoList = firebaseService.getGroupShoppingListItems(dto.id).first()
                    resolveGroupShoppingList(dtoList)
                }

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
