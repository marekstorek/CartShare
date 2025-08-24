package com.example.cartshare.features.product.domain.usecase

import com.example.cartshare.features.product.domain.model.Category
import com.example.cartshare.features.product.domain.repository.CategoriesRepository

class GetAllCategoriesUseCase(private val categoriesRepository: CategoriesRepository) {
    suspend operator fun invoke(): List<Category> {
        return categoriesRepository.getAllCategories()
    }
}
