package com.example.cartshare.features.group.domain.usecase

import com.example.cartshare.features.product.domain.model.Product
import com.example.cartshare.features.product.domain.repository.ProductRepository

class SearchProductsUseCase(
    private val productRepository: ProductRepository,
) {
    suspend operator fun invoke(query: String): List<Product> {
        return productRepository.searchProducts(query)
    }
}
