package com.example.cartshare.features.product.domain.repository

import com.example.cartshare.features.product.domain.model.Category

interface CategoriesRepository {
    suspend fun getAllCategories(): List<Category>

    suspend fun getCategoryById(categoryId: String): Category?
}
