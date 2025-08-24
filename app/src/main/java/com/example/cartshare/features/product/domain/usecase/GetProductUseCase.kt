package com.example.cartshare.features.product.domain.usecase

import com.example.cartshare.features.product.domain.model.Product
import com.example.cartshare.features.product.domain.repository.ProductRepository

class GetProductUseCase(private val productRepository: ProductRepository) {
    suspend operator fun invoke(productId: String): Product? {
        if (productId.isBlank()) {
            throw IllegalArgumentException("Product ID cannot be blank")
        }
        return productRepository.getProductById(productId)
    }
}
