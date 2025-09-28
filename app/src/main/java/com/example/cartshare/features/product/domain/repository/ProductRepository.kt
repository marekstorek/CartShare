package com.example.cartshare.features.product.domain.repository

import com.example.cartshare.features.product.domain.model.Category
import com.example.cartshare.features.product.domain.model.MeasurementType
import com.example.cartshare.features.product.domain.model.Product

interface ProductRepository {
    suspend fun createProduct(
        name: String,
        photoUrl: String?,
        category: Category,
        defaultMeasurementType: MeasurementType?,
    )

    suspend fun getAllProducts(): List<Product>

    suspend fun getProductById(productId: String): Product?

    suspend fun searchProducts(query: String): List<Product>
}
