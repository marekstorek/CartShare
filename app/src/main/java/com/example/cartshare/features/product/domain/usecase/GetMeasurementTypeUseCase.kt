package com.example.cartshare.features.product.domain.usecase

import com.example.cartshare.features.product.domain.model.MeasurementType
import com.example.cartshare.features.product.domain.repository.MeasurementTypeRepository

class GetMeasurementTypeUseCase(private val measurementTypeRepository: MeasurementTypeRepository) {
    suspend operator fun invoke(measurementTypeId: String): MeasurementType? {
        return measurementTypeRepository.getMeasurementTypeById(measurementTypeId)
    }
}
