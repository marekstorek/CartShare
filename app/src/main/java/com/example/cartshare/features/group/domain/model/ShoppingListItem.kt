package com.example.cartshare.features.group.domain.model

import com.example.cartshare.features.auth.domain.model.User
import com.example.cartshare.features.product.domain.model.MeasurementType
import com.example.cartshare.features.product.domain.model.Product
import java.time.Instant

data class ShoppingListItem(
    val id: String,
    val product: Product?,
    val name: String,
    val quantity: Float,
    val measurementType: MeasurementType?,
    val note: String?,
    val isPurchased: Boolean,
    val addedByUser: User,
    val purchasedByUser: User?,
    val addedAt: Instant,
    val purchasedAt: Instant?,
    val urgent: Boolean,
    val optional: Boolean,
)
