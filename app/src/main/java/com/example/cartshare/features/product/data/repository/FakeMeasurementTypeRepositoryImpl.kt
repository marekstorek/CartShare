package com.example.cartshare.features.product.data.repository

import com.example.cartshare.core.data.FakeRepoDelays
import com.example.cartshare.core.data.MockData
import com.example.cartshare.features.product.domain.model.MeasurementType
import com.example.cartshare.features.product.domain.repository.MeasurementTypeRepository
import kotlinx.coroutines.delay

class FakeMeasurementTypeRepositoryImpl : MeasurementTypeRepository {
    override suspend fun getAllMeasurementTypes(): List<MeasurementType> {
        delay(FakeRepoDelays.MEDIUM_DELAY)
        return MockData.measurementTypes
    }

    override suspend fun getMeasurementTypeById(measurementTypeId: String): MeasurementType? {
        delay(FakeRepoDelays.SHORT_DELAY)
        return MockData.measurementTypes.find { it.id == measurementTypeId }
    }

    override suspend fun addMeasurementType(measurementType: MeasurementType) {
        MockData.measurementTypes += measurementType
    }
}
