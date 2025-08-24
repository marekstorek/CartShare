package com.example.cartshare.features.product.data.model

import com.google.firebase.firestore.DocumentId

data class ProductDto(
    @DocumentId val id: String = "",
    val name: String = "",
    val photoUrl: String? = null,
    val categoryId: String = "",
    val defaultMeasurementTypeId: String? = null,
)
