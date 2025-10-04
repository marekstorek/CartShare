package com.example.cartshare.features.auth.data.repository

import com.example.cartshare.core.data.firebase.FirebaseService
import com.example.cartshare.features.auth.data.mapper.toUser
import com.example.cartshare.features.auth.data.mapper.toUserDto
import com.example.cartshare.features.auth.data.model.UserDto
import com.example.cartshare.features.auth.domain.model.User
import com.example.cartshare.features.auth.domain.repository.UserRepository

class UserRepositoryImpl(private val firebaseService: FirebaseService) : UserRepository {
    override suspend fun signUpUser(
        firstName: String,
        lastName: String,
        email: String,
        password: String,
    ) {
        val firebaseUser = firebaseService.signUp(email, password)

        val dto =
            UserDto(
                id = firebaseUser.uid,
                firstName = firstName,
                lastName = lastName,
                photoUrl = null,
                email = email,
                groupsIds = emptyList(),
                fcmToken = null,
                friendsIds = emptyList(),
            )
        firebaseService.createUser(dto)
    }

    override suspend fun signInUser(
        email: String,
        password: String,
    ) {
        val firebaseUser = firebaseService.signIn(email, password)
    }

    override suspend fun signOut() {
        firebaseService.signOut()
    }

    override suspend fun getUserById(userId: String): User? {
        return firebaseService.getUserById(userId)?.toUser()
    }

    override suspend fun getAllUsers(): List<User> {
        return firebaseService.getAllUsers().map { it.toUser() }
    }

    override suspend fun updateUser(user: User) {
        firebaseService.updateUser(user.toUserDto())
    }

    override suspend fun getCurrentUserId(): String? {
        return firebaseService.getCurrentUserId()
    }

    override suspend fun getCurrentUser(): User? {
        val userId = getCurrentUserId() ?: return null
        return getUserById(userId)
    }
}
