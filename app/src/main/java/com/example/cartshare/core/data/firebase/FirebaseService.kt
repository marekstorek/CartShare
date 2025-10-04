package com.example.cartshare.core.data.firebase

import android.util.Log
import com.example.cartshare.features.auth.data.model.UserDto
import com.example.cartshare.features.group.data.mapper.toTimestamp
import com.example.cartshare.features.group.data.model.GroupDto
import com.example.cartshare.features.group.data.model.ShoppingListItemDto
import com.example.cartshare.features.product.data.model.CategoryDto
import com.example.cartshare.features.product.data.model.MeasurementTypeDto
import com.example.cartshare.features.product.data.model.ProductDto
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emptyFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await
import java.time.Instant

class FirebaseService(
    private val firestore: FirebaseFirestore,
    private val auth: FirebaseAuth,
) {
    private val users = firestore.collection("users")
    private val groups = firestore.collection("groups")
    private val products = firestore.collection("products")
    private val categories = firestore.collection("category")
    private val measurementTypes = firestore.collection("measurementTypes")

    private fun shoppingListCollection(groupId: String) = groups.document(groupId).collection("shoppingList")

    fun generateUserId(): String = users.document().id

    fun generateProductId(): String = products.document().id

    fun generateGroupId(): String = groups.document().id

    fun generateShoppingListId(groupId: String): String = shoppingListCollection(groupId).document().id

    fun generateMeasurementTypeId(): String = measurementTypes.document().id

    fun getCurrentUserId(): String? = auth.currentUser?.uid

    suspend fun signIn(
        email: String,
        password: String,
    ): FirebaseUser {
        return auth.signInWithEmailAndPassword(email, password).await().user ?: throw Exception("User not found")
    }

    suspend fun signUp(
        email: String,
        password: String,
    ): FirebaseUser {
        return auth.createUserWithEmailAndPassword(email, password).await().user ?: throw Exception("User not found")
    }

    suspend fun signOut() {
        auth.signOut()
    }

    suspend fun createUser(userDto: UserDto) {
        firestore.collection("users").document(userDto.id).set(userDto).await()
    }

    suspend fun getUserById(userId: String): UserDto? {
        val snapshot = users.document(userId).get().await()
        return snapshot.toObject(UserDto::class.java)
    }

    suspend fun getUserByEmail(email: String): UserDto? {
        val snapshot = users.whereEqualTo("email", email).get().await()
        val users = snapshot.toObjects(UserDto::class.java)
        if (users.size > 1) throw Exception("Multiple users with the same email")
        return users.firstOrNull()
    }

    suspend fun getAllUsers(): List<UserDto> {
        val snapshot = users.get().await()
        return snapshot.mapNotNull {
            it.toObject(UserDto::class.java)
        }
    }

    suspend fun updateUser(userDto: UserDto) {
        users.document(userDto.id).set(userDto).await()
    }

    suspend fun getAllCategories(): List<CategoryDto> {
        val snapshot = categories.get().await()
        return snapshot.mapNotNull { it.toObject(CategoryDto::class.java) }
    }

    suspend fun getCategoryById(categoryId: String): CategoryDto? {
        val snapshot = categories.document(categoryId).get().await()
        return snapshot.toObject(CategoryDto::class.java)
    }

    suspend fun getAllMeasurementTypes(): List<MeasurementTypeDto> {
        val snapshot = measurementTypes.get().await()
        return snapshot.mapNotNull { it.toObject(MeasurementTypeDto::class.java) }
    }

    suspend fun getMeasurementTypeById(measurementTypeId: String): MeasurementTypeDto? {
        val snapshot = measurementTypes.document(measurementTypeId).get().await()
        return snapshot.toObject(MeasurementTypeDto::class.java)
    }

    suspend fun addMeasurementType(measurementTypeDto: MeasurementTypeDto) {
        measurementTypes.document(measurementTypeDto.id).set(measurementTypeDto).await()
    }

    suspend fun createProduct(productDto: ProductDto) {
        products.document(generateProductId()).set(productDto).await()
    }

    suspend fun getAllProducts(): List<ProductDto> {
        val snapshot = products.get().await()
        return snapshot.mapNotNull { it.toObject(ProductDto::class.java) }
    }

    suspend fun getProductById(productId: String): ProductDto? {
        val snapshot = products.document(productId).get().await()
        return snapshot.toObject(ProductDto::class.java)
    }

    suspend fun searchProductsByName(
        query: String,
        limit: Long = 10,
    ): List<ProductDto> {
        val query = query.trim().lowercase()
        if (query.isEmpty()) return emptyList()

        return try {
            val querySnapshot =
                firestore.collection("products")
                    .orderBy("nameLowercase")
                    .startAt(query)
                    .endAt(query + '\uf8ff')
                    .limit(limit)
                    .get()
                    .await()
            querySnapshot.toObjects(ProductDto::class.java)
        } catch (e: Exception) {
            emptyList()
        }
    }

    suspend fun createGroup(groupDto: GroupDto) {
        groups.document(groupDto.id).set(groupDto).await()
    }

    suspend fun deleteGroup(groupId: String) {
        groups.document(groupId).delete().await()
    }

    fun getGroupById(groupId: String): Flow<GroupDto?> {
        return groups.document(groupId).snapshots().map {
            it.toObject(GroupDto::class.java)
        }
    }

    suspend fun getAllGroups(): List<GroupDto> {
        val snapshot = groups.get().await()
        return snapshot.mapNotNull { it.toObject(GroupDto::class.java) }
    }

    fun getGroupsForCurrentUser(): Flow<List<GroupDto>> {
        val userId = getCurrentUserId() ?: return emptyFlow()
        return groups.whereArrayContains("membersIds", userId).snapshots().map {
            it.toObjects(GroupDto::class.java)
        }
    }

    fun getGroupShoppingListItems(groupId: String): Flow<List<ShoppingListItemDto>> {
        return shoppingListCollection(groupId).snapshots().map {
            it.toObjects(ShoppingListItemDto::class.java)
        }
    }

    suspend fun addShoppingListItem(
        groupId: String,
        dto: ShoppingListItemDto,
    ) {
        val itemId = shoppingListCollection(groupId).document().id

        shoppingListCollection(groupId).document(itemId).set(dto).await()
    }

    suspend fun removeShoppingListItem(
        groupId: String,
        shoppingListItemId: String,
    ) {
        shoppingListCollection(groupId).document(shoppingListItemId).delete().await()
    }

    suspend fun purchaseShoppingListItems(
        groupId: String,
        shoppingListItemIds: List<String>,
        purchasedByUserId: String,
        purchasedAt: Instant,
    ) {
        firestore.runBatch { batch ->
            shoppingListItemIds.forEach { itemId ->
                batch.update(
                    shoppingListCollection(groupId).document(itemId),
                    mapOf(
                        "purchasedByUserId" to purchasedByUserId,
                        "purchasedAtTimestamp" to purchasedAt.toTimestamp(),
                        "isPurchased" to true,
                    ),
                )
            }
        }.addOnCompleteListener {
            if (it.isSuccessful) {
                Log.d("Firestore", "Batch update successful")
            } else {
                Log.e("Firestore", "Batch update failed", it.exception)
            }
        }.await()
    }

    suspend fun addUser(
        groupId: String,
        userId: String,
    ) {
        groups.document(groupId).update("membersIds", FieldValue.arrayUnion(userId)).await()
    }

    suspend fun removeUser(
        groupId: String,
        userId: String,
    ) {
        groups.document(groupId).update("membersIds", FieldValue.arrayRemove(userId)).await()
    }
}
