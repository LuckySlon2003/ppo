package com.example.data.repository

import com.example.data.datasource.local.service.IPaymentsDaoService
import com.example.domain.model.Payment
import com.example.domain.repository.IPaymentsRepository
import java.util.*

class PaymentsRepository(private val paymentsDaoService: IPaymentsDaoService) : IPaymentsRepository {
    override suspend fun insert(model: Payment): UUID = paymentsDaoService.insert(model)
    override suspend fun insertAll(modelList: List<Payment>): List<UUID> = paymentsDaoService.insertAll(modelList)
    override suspend fun read(id: UUID): Payment? = paymentsDaoService.read(id)
    override suspend fun readAll(): List<Payment> = paymentsDaoService.readAll()
    override suspend fun update(id: UUID, model: Payment) = paymentsDaoService.update(id, model)
    override suspend fun updateAll(modelMap: Map<UUID, Payment>) = paymentsDaoService.updateAll(modelMap)
    override suspend fun delete(id: UUID) = paymentsDaoService.delete(id)
    override suspend fun deleteAll() = paymentsDaoService.deleteAll()
}