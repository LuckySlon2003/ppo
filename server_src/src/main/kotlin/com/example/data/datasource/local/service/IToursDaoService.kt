package com.example.data.datasource.local.service

import com.example.domain.model.Tour
import java.util.*

interface IToursDaoService {
    suspend fun insert(model: Tour): UUID
    suspend fun insertAll(modelList: List<Tour>): List<UUID>
    suspend fun read(id: UUID): Tour?
    suspend fun readAll(): List<Tour>
    suspend fun update(id: UUID, model: Tour)
    suspend fun updateAll(modelMap: Map<UUID, Tour>)
    suspend fun delete(id: UUID)
    suspend fun deleteAll()
}