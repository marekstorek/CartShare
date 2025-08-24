package com.example.cartshare.features.product.domain.usecase

import com.example.cartshare.features.product.domain.model.Category
import com.example.cartshare.features.product.domain.repository.CategoriesRepository

class GetCategoryUseCase(private val categoriesRepository: CategoriesRepository) {
    suspend operator fun invoke(categoryId: String): Category? {
        if (categoryId.isBlank()) {
            throw IllegalArgumentException("Category ID cannot be blank")
        }
        return categoriesRepository.getCategoryById(categoryId)
    }
}
