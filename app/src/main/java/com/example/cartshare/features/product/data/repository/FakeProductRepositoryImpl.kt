package com.example.cartshare.features.product.data.repository

import com.example.cartshare.core.data.FakeRepoDelays
import com.example.cartshare.core.data.MockData
import com.example.cartshare.features.product.domain.model.Category
import com.example.cartshare.features.product.domain.model.MeasurementType
import com.example.cartshare.features.product.domain.model.Product
import com.example.cartshare.features.product.domain.repository.ProductRepository
import kotlinx.coroutines.delay
import java.util.UUID

class FakeProductRepositoryImpl : ProductRepository {
    override suspend fun createProduct(
        name: String,
        photoUrl: String?,
        category: Category,
        defaultMeasurementType: MeasurementType?,
    ) {
        delay(FakeRepoDelays.SHORT_DELAY)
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
        delay(FakeRepoDelays.MEDIUM_DELAY)
        return MockData.products
    }

    override suspend fun getProductById(productId: String): Product? {
        delay(FakeRepoDelays.SHORT_DELAY)
        return MockData.products.find { it.id == productId }
    }

    override suspend fun searchProducts(query: String): List<Product> {
        delay(FakeRepoDelays.SHORT_DELAY)
        return MockData.products.filter { it.name.contains(query, ignoreCase = true) }
    }
}
