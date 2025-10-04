package com.example.cartshare.features.auth.domain.repository

import com.example.cartshare.features.auth.domain.model.User

interface UserRepository {
    suspend fun signUpUser(
        firstName: String,
        lastName: String,
        email: String,
        password: String,
    )

    suspend fun signInUser(
        email: String,
        password: String,
    )

    suspend fun signOut()

    suspend fun getUserById(userId: String): User?

    suspend fun getAllUsers(): List<User>

    suspend fun updateUser(user: User)

    suspend fun getCurrentUserId(): String?

    suspend fun getCurrentUser(): User?
}
