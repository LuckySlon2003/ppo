package com.example.data.datasource.local.service

import com.example.domain.model.Payment
import java.util.*

interface IPaymentsDaoService {
    suspend fun insert(model: Payment): UUID
    suspend fun insertAll(modelList: List<Payment>): List<UUID>
    suspend fun read(id: UUID): Payment?
    suspend fun readAll(): List<Payment>
    suspend fun update(id: UUID, model: Payment)
    suspend fun updateAll(modelMap: Map<UUID, Payment>)
    suspend fun delete(id: UUID)
    suspend fun deleteAll()
}