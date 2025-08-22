package com.example.cartshare.core.domain.model

data class User(
    val id: String,
    val name: String,
    val photoUrl: String?,
    val email: String,
    val fcmToken: String?,
    val friendsIds: List<String>,
)
