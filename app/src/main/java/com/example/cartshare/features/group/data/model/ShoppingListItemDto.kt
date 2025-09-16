package com.example.cartshare.features.group.data.model

import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.PropertyName

// Nested into GroupDto
data class ShoppingListItemDto(
    @DocumentId val id: String = "",
    val productId: String? = null,
    val name: String = "",
    val quantity: Float = 0F,
    val measurementTypeId: String? = null,
    val note: String? = null,
    @get:PropertyName("isPurchased")
    val isPurchased: Boolean = false,
    val addedByUserId: String = "",
    val purchasedByUserId: String? = null,
    val addedAtTimestamp: Timestamp = Timestamp.now(),
    val purchasedAtTimestamp: Timestamp? = null,
    val urgent: Boolean = false,
    val optional: Boolean = false,
)
