package com.example.cartshare.features.product.domain.usecase

import com.example.cartshare.features.product.domain.model.Category
import com.example.cartshare.features.product.domain.model.MeasurementType
import com.example.cartshare.features.product.domain.repository.ProductRepository

class CreateProductUseCase(private val productRepository: ProductRepository) {
    suspend operator fun invoke(
        name: String,
        photoUrl: String?,
        category: Category,
        defaultMeasurementType: MeasurementType?,
    ) {
        if (name.isBlank()) {
            throw IllegalArgumentException("Product name cannot be blank")
        }
        productRepository.createProduct(name, photoUrl, category, defaultMeasurementType)
    }
}
