package com.example.cartshare.features.product.data.repository

import com.example.cartshare.features.product.data.mapper.toProduct
import com.example.cartshare.features.product.data.model.ProductDto
import com.example.cartshare.features.product.domain.model.Category
import com.example.cartshare.features.product.domain.model.MeasurementType
import com.example.cartshare.features.product.domain.model.Product
import com.example.cartshare.features.product.domain.repository.CategoryRepository
import com.example.cartshare.features.product.domain.repository.MeasurementTypeRepository
import com.example.cartshare.features.product.domain.repository.ProductRepository
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.tasks.await

class ProductRepositoryImpl(
    private val firestore: FirebaseFirestore,
    private val categoryRepository: CategoryRepository,
    private val measurementTypeRepository: MeasurementTypeRepository,
) : ProductRepository {
    private val products = firestore.collection("products")

    override suspend fun createProduct(
        name: String,
        photoUrl: String?,
        category: Category,
        defaultMeasurementType: MeasurementType?,
    ) {
        val id = products.document().id
        val dto =
            ProductDto(
                id = id,
                name = name,
                photoUrl = photoUrl,
                categoryId = category.id,
                defaultMeasurementTypeId = defaultMeasurementType?.id,
            )
        products.document(id).set(dto).await()
    }

    override suspend fun getAllProducts(): List<Product> {
        val snapshot = products.get().await()

        val allCategories = categoryRepository.getAllCategories()
        val allMeasurementTypes = measurementTypeRepository.getAllMeasurementTypes()

        return snapshot.documents.mapNotNull {
            val dto = it.toObject(ProductDto::class.java) ?: return@mapNotNull null
            val category = allCategories.find { it.id == dto.categoryId } ?: return@mapNotNull null
            val measurementType = allMeasurementTypes.find { it.id == dto.defaultMeasurementTypeId }
            dto.toProduct(category, measurementType)
        }
    }

    override suspend fun getProductById(productId: String): Product? =
        coroutineScope {
            val snapshot = products.document(productId).get().await()
            val dto = snapshot.toObject(ProductDto::class.java) ?: return@coroutineScope null

            val categoryDeferred = async { categoryRepository.getCategoryById(dto.categoryId) }
            val measurementTypeDeferred =
                if (dto.defaultMeasurementTypeId != null) {
                    async { measurementTypeRepository.getMeasurementTypeById(dto.defaultMeasurementTypeId) }
                } else {
                    null
                }

            val category = categoryDeferred.await() ?: return@coroutineScope null
            val measurementType = measurementTypeDeferred?.await()

            return@coroutineScope dto.toProduct(category, measurementType)
        }
}
