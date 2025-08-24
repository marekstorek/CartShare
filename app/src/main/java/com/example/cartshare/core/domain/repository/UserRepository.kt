package com.example.cartshare.core.domain.repository

import com.example.cartshare.core.domain.model.User

interface UserRepository {
    suspend fun createUser(
        name: String,
        email: String,
        photoUrl: String? = null,
        fcmToken: String? = null,
    )

    suspend fun getUserById(userId: String): User?

    suspend fun getAllUsers(): List<User>

    suspend fun updateUser(user: User)
}
