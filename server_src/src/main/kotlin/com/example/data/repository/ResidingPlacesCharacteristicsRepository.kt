package com.example.data.repository

import com.example.data.datasource.local.service.IResidingPlacesCharacteristicsDaoService
import com.example.domain.model.ResidingPlaceCharacteristics
import com.example.domain.repository.IResidingPlacesCharacteristicsRepository
import java.util.*

class ResidingPlacesCharacteristicsRepository(private val residingPlacesCharacteristicsDaoService: IResidingPlacesCharacteristicsDaoService) : IResidingPlacesCharacteristicsRepository {
    override suspend fun insert(model: ResidingPlaceCharacteristics): UUID = residingPlacesCharacteristicsDaoService.insert(model)
    override suspend fun insertAll(modelList: List<ResidingPlaceCharacteristics>): List<UUID> = residingPlacesCharacteristicsDaoService.insertAll(modelList)
    override suspend fun read(id: UUID): ResidingPlaceCharacteristics? = residingPlacesCharacteristicsDaoService.read(id)
    override suspend fun readAll(): List<ResidingPlaceCharacteristics> = residingPlacesCharacteristicsDaoService.readAll()
    override suspend fun update(id: UUID, model: ResidingPlaceCharacteristics) = residingPlacesCharacteristicsDaoService.update(id, model)
    override suspend fun updateAll(modelMap: Map<UUID, ResidingPlaceCharacteristics>) = residingPlacesCharacteristicsDaoService.updateAll(modelMap)
    override suspend fun delete(id: UUID) = residingPlacesCharacteristicsDaoService.delete(id)
    override suspend fun deleteAll() = residingPlacesCharacteristicsDaoService.deleteAll()
}