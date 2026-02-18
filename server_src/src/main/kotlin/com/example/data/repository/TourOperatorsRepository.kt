package com.example.data.repository

import com.example.data.datasource.local.service.ITourOperatorsDaoService
import com.example.domain.model.TourOperator
import com.example.domain.repository.ITourOperatorsRepository
import java.util.*

class TourOperatorsRepository(private val tourOperatorsDaoService: ITourOperatorsDaoService) : ITourOperatorsRepository {
    override suspend fun insert(model: TourOperator): UUID = tourOperatorsDaoService.insert(model)
    override suspend fun insertAll(modelList: List<TourOperator>): List<UUID> = tourOperatorsDaoService.insertAll(modelList)
    override suspend fun read(id: UUID): TourOperator? = tourOperatorsDaoService.read(id)
    override suspend fun readAll(): List<TourOperator> = tourOperatorsDaoService.readAll()
    override suspend fun update(id: UUID, model: TourOperator) = tourOperatorsDaoService.update(id, model)
    override suspend fun updateAll(modelMap: Map<UUID, TourOperator>) = tourOperatorsDaoService.updateAll(modelMap)
    override suspend fun delete(id: UUID) = tourOperatorsDaoService.delete(id)
    override suspend fun deleteAll() = tourOperatorsDaoService.deleteAll()
}