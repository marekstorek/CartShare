package com.example.cartshare.features.product.domain.model

data class Product(
    val id: String,
    val name: String,
    val photoUrl: String?,
    val category: Category?,
    val defaultMeasurementType: MeasurementType?,
)
