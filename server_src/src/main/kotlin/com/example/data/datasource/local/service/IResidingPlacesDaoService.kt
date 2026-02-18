package com.example.data.datasource.local.service

import com.example.domain.model.ResidingPlace
import java.util.*

interface IResidingPlacesDaoService {
    suspend fun insert(model: ResidingPlace): UUID
    suspend fun insertAll(modelList: List<ResidingPlace>): List<UUID>
    suspend fun read(id: UUID): ResidingPlace?
    suspend fun readAll(): List<ResidingPlace>
    suspend fun update(id: UUID, model: ResidingPlace)
    suspend fun updateAll(modelMap: Map<UUID, ResidingPlace>)
    suspend fun delete(id: UUID)
    suspend fun deleteAll()
}