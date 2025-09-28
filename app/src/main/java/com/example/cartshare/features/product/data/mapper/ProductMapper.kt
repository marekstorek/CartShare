package com.example.cartshare.features.product.data.mapper

import com.example.cartshare.features.product.data.model.CategoryDto
import com.example.cartshare.features.product.data.model.MeasurementTypeDto
import com.example.cartshare.features.product.data.model.ProductDto
import com.example.cartshare.features.product.domain.model.Category
import com.example.cartshare.features.product.domain.model.MeasurementType
import com.example.cartshare.features.product.domain.model.Product

fun ProductDto.toProduct(
    category: Category?,
    defaultMeasurementType: MeasurementType?,
): Product {
    return Product(
        id = id,
        name = name,
        photoUrl = photoUrl,
        category = category,
        defaultMeasurementType = defaultMeasurementType,
    )
}

fun Product.toProductDto(): ProductDto {
    return ProductDto(
        id = id,
        name = name,
        nameLowercase = name.lowercase(),
        photoUrl = photoUrl,
        categoryId = category?.id,
        defaultMeasurementTypeId = defaultMeasurementType?.id,
    )
}

fun MeasurementTypeDto.toMeasurementType(): MeasurementType {
    return MeasurementType(
        id = id,
        name = name,
        abbreviation = abbreviation,
    )
}

fun MeasurementType.toMeasurementTypeDto(): MeasurementTypeDto {
    return MeasurementTypeDto(
        id = id,
        name = name,
        abbreviation = abbreviation,
    )
}

fun CategoryDto.toCategory(): Category {
    return Category(
        id = id,
        name = name,
    )
}

fun Category.toCategoryDto(): CategoryDto {
    return CategoryDto(
        id = id,
        name = name,
    )
}
