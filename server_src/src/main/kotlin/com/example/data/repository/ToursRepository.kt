package com.example.data.repository

import com.example.data.datasource.local.service.IToursDaoService
import com.example.domain.model.Tour
import com.example.domain.repository.IToursRepository
import java.util.*

class ToursRepository(private val toursDaoService: IToursDaoService) : IToursRepository {
    override suspend fun insert(model: Tour): UUID = toursDaoService.insert(model)
    override suspend fun insertAll(modelList: List<Tour>): List<UUID> = toursDaoService.insertAll(modelList)
    override suspend fun read(id: UUID): Tour? = toursDaoService.read(id)
    override suspend fun readAll(): List<Tour> = toursDaoService.readAll()
    override suspend fun update(id: UUID, model: Tour) = toursDaoService.update(id, model)
    override suspend fun updateAll(modelMap: Map<UUID, Tour>) = toursDaoService.updateAll(modelMap)
    override suspend fun delete(id: UUID) = toursDaoService.delete(id)
    override suspend fun deleteAll() = toursDaoService.deleteAll()
}