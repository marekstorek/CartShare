package com.example.cartshare.features.product.data.repository

import com.example.cartshare.core.data.MockData
import com.example.cartshare.features.product.domain.model.MeasurementType
import com.example.cartshare.features.product.domain.repository.MeasurementTypeRepository

class FakeMeasurementTypeRepositoryImpl : MeasurementTypeRepository {
    override suspend fun getAllMeasurementTypes(): List<MeasurementType> {
        return MockData.measurementTypes
    }

    override suspend fun getMeasurementTypeById(measurementTypeId: String): MeasurementType? {
        return MockData.measurementTypes.find { it.id == measurementTypeId }
    }
}
