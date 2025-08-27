package com.example.cartshare.features.product.data.repository

import com.example.cartshare.core.data.firebase.FirebaseService
import com.example.cartshare.features.product.data.mapper.toCategory
import com.example.cartshare.features.product.domain.model.Category
import com.example.cartshare.features.product.domain.repository.CategoryRepository

class CategoryRepositoryImpl(private val firebaseService: FirebaseService) : CategoryRepository {

    override suspend fun getAllCategories(): List<Category> {
        return firebaseService.getAllCategories().map { it.toCategory() }
    }

    override suspend fun getCategoryById(categoryId: String): Category? {
        return firebaseService.getCategoryById(categoryId)?.toCategory()
    }
}
