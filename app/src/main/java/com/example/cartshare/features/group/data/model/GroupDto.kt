package com.example.cartshare.features.group.data.model

import com.google.firebase.firestore.DocumentId

data class GroupDto(
    @DocumentId val id: String = "",
    val name: String = "",
    val membersIds: List<String> = emptyList(),
    val inviteCode: String = "",
    val ownerId: String = "",
)
