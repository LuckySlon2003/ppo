package com.example.data.datasource.local.service

import com.example.domain.model.ResidingPlaceCharacteristics
import java.util.*

interface IResidingPlacesCharacteristicsDaoService {
    suspend fun insert(model: ResidingPlaceCharacteristics): UUID
    suspend fun insertAll(modelList: List<ResidingPlaceCharacteristics>): List<UUID>
    suspend fun read(id: UUID): ResidingPlaceCharacteristics?
    suspend fun readAll(): List<ResidingPlaceCharacteristics>
    suspend fun update(id: UUID, model: ResidingPlaceCharacteristics)
    suspend fun updateAll(modelMap: Map<UUID, ResidingPlaceCharacteristics>)
    suspend fun delete(id: UUID)
    suspend fun deleteAll()
}