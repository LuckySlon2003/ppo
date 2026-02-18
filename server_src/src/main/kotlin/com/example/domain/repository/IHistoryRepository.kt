package com.example.domain.repository

import com.example.domain.model.History
import java.util.*

interface IHistoryRepository {
    suspend fun insert(model: History): UUID
    suspend fun insertAll(modelList: List<History>): List<UUID>
    suspend fun read(id: UUID): History?
    suspend fun readAll(): List<History>
    suspend fun update(id: UUID, model: History)
    suspend fun updateAll(modelMap: Map<UUID, History>)
    suspend fun delete(id: UUID)
    suspend fun deleteAll()
}