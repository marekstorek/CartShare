package com.example.cartshare.core.data.repository

import com.example.cartshare.core.data.mapper.toUser
import com.example.cartshare.core.data.mapper.toUserDto
import com.example.cartshare.core.data.model.UserDto
import com.example.cartshare.core.domain.model.User
import com.example.cartshare.core.domain.repository.UserRepository
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class UserRepositoryImpl(firestore: FirebaseFirestore) : UserRepository {
    private val users = firestore.collection("users")

    override suspend fun createUser(
        name: String,
        email: String,
        photoUrl: String?,
        fcmToken: String?
    ) {
        val userId = users.document().id
        val dto = UserDto(
            id = userId,
            name = name,
            photoUrl = photoUrl,
            email = email,
            groupsIds = emptyList(),
            fcmToken = fcmToken,
            friendsIds = emptyList()
        )
        users.document(userId).set(dto).await()
    }

    override suspend fun getUserById(userId: String): User? {
        val snapshot = users.document(userId).get().await()
        val dto = snapshot.toObject(UserDto::class.java) ?: return null
        return dto.toUser()
    }

    override suspend fun getAllUsers(): List<User> {
        val snapshot = users.get().await()
        return snapshot.mapNotNull {
            val dto = it.toObject(UserDto::class.java)
            dto.toUser()
        }
    }

    override suspend fun updateUser(user: User) {
        val dto = user.toUserDto()
        users.document(user.id).set(dto).await()
    }
}
