package com.example.cartshare.features.product.domain.usecase

import com.example.cartshare.features.product.domain.model.Product
import com.example.cartshare.features.product.domain.repository.ProductRepository

class GetAllProductsUseCase(private val productRepository: ProductRepository) {
    suspend operator fun invoke(): List<Product> {
        return productRepository.getAllProducts()
    }
}
