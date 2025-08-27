package com.example.cartshare.features.product.data.repository

import com.example.cartshare.core.data.firebase.FirebaseService
import com.example.cartshare.features.product.data.mapper.toMeasurementType
import com.example.cartshare.features.product.domain.model.MeasurementType
import com.example.cartshare.features.product.domain.repository.MeasurementTypeRepository

class MeasurementTypeRepositoryImpl(private val firebaseService: FirebaseService) : MeasurementTypeRepository {

    override suspend fun getAllMeasurementTypes(): List<MeasurementType> {
        return firebaseService.getAllMeasurementTypes().map { it.toMeasurementType() }
    }

    override suspend fun getMeasurementTypeById(measurementTypeId: String): MeasurementType? {
        return firebaseService.getMeasurementTypeById(measurementTypeId)?.toMeasurementType()
    }
}
