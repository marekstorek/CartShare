package com.example.cartshare.features.product.data.repository

import com.example.cartshare.core.data.firebase.FirebaseService
import com.example.cartshare.features.product.data.mapper.toMeasurementType
import com.example.cartshare.features.product.data.mapper.toMeasurementTypeDto
import com.example.cartshare.features.product.domain.model.MeasurementType
import com.example.cartshare.features.product.domain.repository.MeasurementTypeRepository

class MeasurementTypeRepositoryImpl(private val firebaseService: FirebaseService) : MeasurementTypeRepository {
    override suspend fun getAllMeasurementTypes(): List<MeasurementType> {
        return firebaseService.getAllMeasurementTypes().map { it.toMeasurementType() }
    }

    override suspend fun getMeasurementTypeById(measurementTypeId: String): MeasurementType? {
        return firebaseService.getMeasurementTypeById(measurementTypeId)?.toMeasurementType()
    }

    override suspend fun addMeasurementType(measurementType: MeasurementType) {
        val measurementTypeDto = measurementType.copy(id = firebaseService.generateMeasurementTypeId()).toMeasurementTypeDto()
        firebaseService.addMeasurementType(measurementTypeDto)
    }

    suspend fun insertDefaultMeasurementTypes() {
        val measurementTypes =
            listOf(
                MeasurementType("1", "Kilogram", "Kg"),
                MeasurementType("2", "Gram", "g"),
                MeasurementType("3", "Liter", "L"),
                MeasurementType("4", "Milliliter", "mL"),
                MeasurementType("5", "Piece", "pcs"),
            )
        measurementTypes.forEach {
            addMeasurementType(it)
        }
    }
}
