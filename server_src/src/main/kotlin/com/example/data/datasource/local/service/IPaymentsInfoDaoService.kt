package com.example.data.datasource.local.service

import com.example.domain.model.PaymentInfo
import java.util.*

interface IPaymentsInfoDaoService {
    suspend fun insert(model: PaymentInfo): UUID
    suspend fun insertAll(modelList: List<PaymentInfo>): List<UUID>
    suspend fun read(id: UUID): PaymentInfo?
    suspend fun readAll(): List<PaymentInfo>
    suspend fun update(id: UUID, model: PaymentInfo)
    suspend fun updateAll(modelMap: Map<UUID, PaymentInfo>)
    suspend fun delete(id: UUID)
    suspend fun deleteAll()
}