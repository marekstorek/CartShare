package com.example.cartshare.features.product.domain.usecase

import com.example.cartshare.features.product.domain.model.Category
import com.example.cartshare.features.product.domain.repository.CategoryRepository

class GetAllCategoriesUseCase(private val categoryRepository: CategoryRepository) {
    suspend operator fun invoke(): List<Category> {
        return categoryRepository.getAllCategories()
    }
}
