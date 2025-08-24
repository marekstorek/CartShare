package com.example.cartshare.features.product.domain.usecase

import com.example.cartshare.features.product.domain.model.MeasurementType
import com.example.cartshare.features.product.domain.repository.MeasurementTypeRepository

class GetAllMeasurementTypesUseCase(private val measurementTypeRepository: MeasurementTypeRepository) {
    suspend operator fun invoke(): List<MeasurementType> {
        return measurementTypeRepository.getAllMeasurementTypes()
    }
}
