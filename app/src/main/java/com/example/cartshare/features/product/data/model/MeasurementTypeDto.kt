package com.example.cartshare.features.product.data.model

import com.google.firebase.firestore.DocumentId

data class MeasurementTypeDto(
    @DocumentId val id: String = "",
    val name: String = "",
    val abbreviation: String = "",
)
