package com.example.cartshare.features.product.data.repository

import com.example.cartshare.features.product.data.mapper.toCategory
import com.example.cartshare.features.product.data.model.CategoryDto
import com.example.cartshare.features.product.domain.model.Category
import com.example.cartshare.features.product.domain.repository.CategoryRepository
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class CategoryRepositoryImpl(private val firestore: FirebaseFirestore) : CategoryRepository {
    private val categories = firestore.collection("category")

    override suspend fun getAllCategories(): List<Category> {
        val snapshot = categories.get().await()
        return snapshot.mapNotNull { it.toObject(CategoryDto::class.java).toCategory() }
    }

    override suspend fun getCategoryById(categoryId: String): Category? {
        val snapshot = categories.document(categoryId).get().await()
        return snapshot.toObject(CategoryDto::class.java)?.toCategory()
    }
}
