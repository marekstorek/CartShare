package com.example.cartshare.features.product.domain.repository

import com.example.cartshare.features.product.domain.model.MeasurementType

interface MeasurementTypeRepository {
    suspend fun getAllMeasurementTypes(): List<MeasurementType>

    suspend fun getMeasurementTypeById(measurementTypeId: String): MeasurementType?

    suspend fun addMeasurementType(measurementType: MeasurementType)
}
