package com.example.cartshare.features.product.data.repository

import com.example.cartshare.features.product.data.mapper.toMeasurementType
import com.example.cartshare.features.product.data.model.MeasurementTypeDto
import com.example.cartshare.features.product.domain.model.MeasurementType
import com.example.cartshare.features.product.domain.repository.MeasurementTypeRepository
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class MeasurementTypeRepositoryImpl(private val firestore: FirebaseFirestore) : MeasurementTypeRepository {
    private val measurementTypes = firestore.collection("measurementTypes")

    override suspend fun getAllMeasurementTypes(): List<MeasurementType> {
        val snapshot = measurementTypes.get().await()
        return snapshot.documents.mapNotNull { it.toObject(MeasurementTypeDto::class.java)?.toMeasurementType() }
    }

    override suspend fun getMeasurementTypeById(measurementTypeId: String): MeasurementType? {
        val snapshot = measurementTypes.document(measurementTypeId).get().await()
        return snapshot.toObject(MeasurementTypeDto::class.java)?.toMeasurementType()
    }
}
