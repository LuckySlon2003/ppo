package com.example.data.repository

import com.example.data.datasource.local.service.IResidingPlacesDaoService
import com.example.domain.model.ResidingPlace
import com.example.domain.repository.IResidingPlacesRepository
import java.util.*

class ResidingPlacesRepository(private val residingPlacesDaoService: IResidingPlacesDaoService) : IResidingPlacesRepository {
    override suspend fun insert(model: ResidingPlace): UUID = residingPlacesDaoService.insert(model)
    override suspend fun insertAll(modelList: List<ResidingPlace>): List<UUID> = residingPlacesDaoService.insertAll(modelList)
    override suspend fun read(id: UUID): ResidingPlace? = residingPlacesDaoService.read(id)
    override suspend fun readAll(): List<ResidingPlace> = residingPlacesDaoService.readAll()
    override suspend fun update(id: UUID, model: ResidingPlace) = residingPlacesDaoService.update(id, model)
    override suspend fun updateAll(modelMap: Map<UUID, ResidingPlace>) = residingPlacesDaoService.updateAll(modelMap)
    override suspend fun delete(id: UUID) = residingPlacesDaoService.delete(id)
    override suspend fun deleteAll() = residingPlacesDaoService.deleteAll()
}