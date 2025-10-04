package com.example.cartshare.features.auth.domain.model

data class User(
    val id: String,
    val firstName: String,
    val lastName: String,
    val photoUrl: String?,
    val email: String,
    val fcmToken: String?,
    val friendsIds: List<String>,
)
