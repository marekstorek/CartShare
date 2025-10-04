package com.example.cartshare.features.auth.data.model

import com.google.firebase.firestore.DocumentId

data class UserDto(
    @DocumentId val id: String = "",
    val firstName: String = "",
    val lastName: String = "",
    val photoUrl: String? = null,
    val email: String = "",
    val groupsIds: List<String> = emptyList(),
    val fcmToken: String? = null,
    val friendsIds: List<String> = emptyList(),
)
