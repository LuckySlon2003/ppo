package com.example.domain.repository

import com.example.domain.model.Booking
import java.util.*

interface IBookingsRepository {
    suspend fun insert(model: Booking): UUID
    suspend fun insertAll(modelList: List<Booking>): List<UUID>
    suspend fun read(id: UUID): Booking?
    suspend fun readAll(): List<Booking>
    suspend fun update(id: UUID, model: Booking)
    suspend fun updateAll(modelMap: Map<UUID, Booking>)
    suspend fun delete(id: UUID)
    suspend fun deleteAll()
}