package com.example.data.repository

import com.example.data.datasource.local.service.IHistoryDaoService
import com.example.domain.model.History
import com.example.domain.repository.IHistoryRepository
import java.util.*

class HistoryRepository(private val bookingsDaoService: IHistoryDaoService) : IHistoryRepository {
    override suspend fun insert(model: History): UUID = bookingsDaoService.insert(model)
    override suspend fun insertAll(modelList: List<History>): List<UUID> = bookingsDaoService.insertAll(modelList)
    override suspend fun read(id: UUID): History? = bookingsDaoService.read(id)
    override suspend fun readAll(): List<History> = bookingsDaoService.readAll()
    override suspend fun update(id: UUID, model: History) = bookingsDaoService.update(id, model)
    override suspend fun updateAll(modelMap: Map<UUID, History>) = bookingsDaoService.updateAll(modelMap)
    override suspend fun delete(id: UUID) = bookingsDaoService.delete(id)
    override suspend fun deleteAll() = bookingsDaoService.deleteAll()
}