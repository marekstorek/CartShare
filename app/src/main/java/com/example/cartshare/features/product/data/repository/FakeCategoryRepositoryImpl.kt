package com.example.cartshare.features.product.data.repository

import com.example.cartshare.core.data.FakeRepoDelays
import com.example.cartshare.core.data.MockData
import com.example.cartshare.features.product.domain.model.Category
import com.example.cartshare.features.product.domain.repository.CategoryRepository
import kotlinx.coroutines.delay

class FakeCategoryRepositoryImpl : CategoryRepository {
    override suspend fun getAllCategories(): List<Category> {
        delay(FakeRepoDelays.MEDIUM_DELAY)
        return MockData.categories
    }

    override suspend fun getCategoryById(categoryId: String): Category? {
        delay(FakeRepoDelays.SHORT_DELAY)
        return MockData.categories.find { it.id == categoryId }
    }
}
