package com.example.cartshare.features.auth.data.repository

import com.example.cartshare.core.data.FakeRepoDelays
import com.example.cartshare.core.data.MockData
import com.example.cartshare.features.auth.domain.model.User
import com.example.cartshare.features.auth.domain.repository.UserRepository
import kotlinx.coroutines.delay
import java.util.UUID

class FakeUserRepositoryImpl() : UserRepository {
    override suspend fun signUpUser(
        firstName: String,
        lastName: String,
        email: String,
        password: String,
    ) {
        val user =
            User(
                UUID.randomUUID().toString(),
                firstName,
                lastName,
                null,
                email,
                null,
                emptyList(),
            )
        MockData.users += user
        MockData.currentUser = user
    }

    override suspend fun signInUser(
        email: String,
        password: String,
    ) {
        val user = MockData.users.find { it.email == email }
        delay(FakeRepoDelays.SHORT_DELAY)
        if (user == null) throw Exception("User not found")
        MockData.currentUser = user
    }

    override suspend fun signOut() {
        MockData.currentUser = null
    }

    override suspend fun getUserById(userId: String): User? {
        delay(FakeRepoDelays.SHORT_DELAY)
        return MockData.users.find { it.id == userId }
    }

    override suspend fun getAllUsers(): List<User> {
        delay(FakeRepoDelays.MEDIUM_DELAY)
        return MockData.users
    }

    override suspend fun updateUser(user: User) {
        val index = MockData.users.indexOfFirst { it.id == user.id }
        delay(FakeRepoDelays.SHORT_DELAY)
        if (index == -1) {
            throw Exception("User not found")
        } else {
            delay(FakeRepoDelays.SHORT_DELAY)
            val updatedList = MockData.users.toMutableList()
            updatedList[index] = user
            MockData.users = updatedList

            if (MockData.currentUser?.id == user.id) {
                MockData.currentUser = user
            }
        }
    }

    override suspend fun getCurrentUserId(): String? {
        delay(FakeRepoDelays.SHORT_DELAY)
        return MockData.currentUser?.id
    }

    override suspend fun getCurrentUser(): User? {
        delay(FakeRepoDelays.SHORT_DELAY)
        return MockData.currentUser
    }
}
