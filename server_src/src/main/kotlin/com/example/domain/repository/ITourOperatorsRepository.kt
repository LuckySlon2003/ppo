package com.example.domain.repository

import com.example.domain.model.TourOperator
import java.util.*

interface ITourOperatorsRepository {
    suspend fun insert(model: TourOperator): UUID
    suspend fun insertAll(modelList: List<TourOperator>): List<UUID>
    suspend fun read(id: UUID): TourOperator?
    suspend fun readAll(): List<TourOperator>
    suspend fun update(id: UUID, model: TourOperator)
    suspend fun updateAll(modelMap: Map<UUID, TourOperator>)
    suspend fun delete(id: UUID)
    suspend fun deleteAll()
}