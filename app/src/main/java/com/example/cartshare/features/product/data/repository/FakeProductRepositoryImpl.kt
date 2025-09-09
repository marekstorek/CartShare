package com.example.cartshare.features.product.data.repository

import com.example.cartshare.core.data.MockData
import com.example.cartshare.features.product.domain.model.Category
import com.example.cartshare.features.product.domain.model.MeasurementType
import com.example.cartshare.features.product.domain.model.Product
import com.example.cartshare.features.product.domain.repository.ProductRepository
import java.util.UUID

class FakeProductRepositoryImpl : ProductRepository {
    override suspend fun createProduct(
        name: String,
        photoUrl: String?,
        category: Category,
        defaultMeasurementType: MeasurementType?,
    ) {
        val product =
            Product(
                UUID.randomUUID().toString(),
                name,
                photoUrl,
                category,
                defaultMeasurementType,
            )
        MockData.products += product
    }

    override suspend fun getAllProducts(): List<Product> {
        return MockData.products
    }

    override suspend fun getProductById(productId: String): Product? {
        return MockData.products.find { it.id == productId }
    }
}
