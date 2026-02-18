package com.example.data.repository

import com.example.data.datasource.local.service.IBookingsDaoService
import com.example.domain.model.Booking
import com.example.domain.repository.IBookingsRepository
import java.util.*

class BookingsRepository(private val bookingsDaoService: IBookingsDaoService) : IBookingsRepository {
    override suspend fun insert(model: Booking): UUID = bookingsDaoService.insert(model)
    override suspend fun insertAll(modelList: List<Booking>): List<UUID> = bookingsDaoService.insertAll(modelList)
    override suspend fun read(id: UUID): Booking? = bookingsDaoService.read(id)
    override suspend fun readAll(): List<Booking> = bookingsDaoService.readAll()
    override suspend fun update(id: UUID, model: Booking) = bookingsDaoService.update(id, model)
    override suspend fun updateAll(modelMap: Map<UUID, Booking>) = bookingsDaoService.updateAll(modelMap)
    override suspend fun delete(id: UUID) = bookingsDaoService.delete(id)
    override suspend fun deleteAll() = bookingsDaoService.deleteAll()
}