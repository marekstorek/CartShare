package com.example.cartshare.features.product.data.repository

import com.example.cartshare.core.data.MockData
import com.example.cartshare.features.product.domain.model.Category
import com.example.cartshare.features.product.domain.repository.CategoryRepository

class FakeCategoryRepositoryImpl : CategoryRepository {
    override suspend fun getAllCategories(): List<Category> {
        return MockData.categories
    }

    override suspend fun getCategoryById(categoryId: String): Category? {
        return MockData.categories.find { it.id == categoryId }
    }
}
