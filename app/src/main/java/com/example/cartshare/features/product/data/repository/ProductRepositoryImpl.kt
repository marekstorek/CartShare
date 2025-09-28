package com.example.cartshare.features.product.data.repository

import com.example.cartshare.core.data.firebase.FirebaseService
import com.example.cartshare.features.product.data.mapper.toProduct
import com.example.cartshare.features.product.data.model.ProductDto
import com.example.cartshare.features.product.domain.model.Category
import com.example.cartshare.features.product.domain.model.MeasurementType
import com.example.cartshare.features.product.domain.model.Product
import com.example.cartshare.features.product.domain.repository.CategoryRepository
import com.example.cartshare.features.product.domain.repository.MeasurementTypeRepository
import com.example.cartshare.features.product.domain.repository.ProductRepository
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope

class ProductRepositoryImpl(
    private val firebaseService: FirebaseService,
    private val categoryRepository: CategoryRepository,
    private val measurementTypeRepository: MeasurementTypeRepository,
) : ProductRepository {
    override suspend fun createProduct(
        name: String,
        photoUrl: String?,
        category: Category,
        defaultMeasurementType: MeasurementType?,
    ) {
        val dto =
            ProductDto(
                id = firebaseService.generateProductId(),
                name = name,
                photoUrl = photoUrl,
                categoryId = category.id,
                defaultMeasurementTypeId = defaultMeasurementType?.id,
            )
        firebaseService.createProduct(dto)
    }

    override suspend fun getAllProducts(): List<Product> {
        val allCategories = categoryRepository.getAllCategories()
        val allMeasurementTypes = measurementTypeRepository.getAllMeasurementTypes()

        val productsDto = firebaseService.getAllProducts()

        return productsDto.mapNotNull { dto ->
            val category = allCategories.find { it.id == dto.categoryId } ?: return@mapNotNull null
            val measurementType = allMeasurementTypes.find { it.id == dto.defaultMeasurementTypeId }
            dto.toProduct(category, measurementType)
        }
    }

    override suspend fun getProductById(productId: String): Product? =
        coroutineScope {
            val dto = firebaseService.getProductById(productId) ?: return@coroutineScope null

            val categoryDeferred =
                if (dto.categoryId != null) {
                    async { categoryRepository.getCategoryById(dto.categoryId) }
                } else {
                    null
                }
            val measurementTypeDeferred =
                if (dto.defaultMeasurementTypeId != null) {
                    async { measurementTypeRepository.getMeasurementTypeById(dto.defaultMeasurementTypeId) }
                } else {
                    null
                }

            val category = categoryDeferred?.await()
            val measurementType = measurementTypeDeferred?.await()

            return@coroutineScope dto.toProduct(category, measurementType)
        }

    override suspend fun searchProducts(query: String): List<Product> =
        coroutineScope {
            val dtos = firebaseService.searchProductsByName(query)
            val categoriesDeferred =
                dtos.map { it.categoryId }.distinct().mapNotNull { categoryId ->
                    if (categoryId == null) return@mapNotNull null
                    async { categoryRepository.getCategoryById(categoryId) }
                }

            val measurementTypesDeferred =
                dtos.map { it.defaultMeasurementTypeId }.distinct().mapNotNull { measurementTypeId ->
                    if (measurementTypeId == null) return@mapNotNull null
                    async { measurementTypeRepository.getMeasurementTypeById(measurementTypeId) }
                }

            val measurementTypes = measurementTypesDeferred.mapNotNull { it.await() }
            val categories = categoriesDeferred.mapNotNull { it.await() }

            dtos.map { dto ->
                val measurementType = measurementTypes.find { dto.defaultMeasurementTypeId == it.id }
                val category = categories.find { dto.categoryId == it.id }
                dto.toProduct(category, measurementType)
            }
        }
}
