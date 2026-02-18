package com.example.data.repository

import com.example.data.datasource.local.service.IPaymentsInfoDaoService
import com.example.domain.model.PaymentInfo
import com.example.domain.repository.IPaymentsInfoRepository
import java.util.*

class PaymentsInfoRepository(private val paymentInfoDaoService: IPaymentsInfoDaoService) : IPaymentsInfoRepository {
    override suspend fun insert(model: PaymentInfo): UUID = paymentInfoDaoService.insert(model)
    override suspend fun insertAll(modelList: List<PaymentInfo>): List<UUID> = paymentInfoDaoService.insertAll(modelList)
    override suspend fun read(id: UUID): PaymentInfo? = paymentInfoDaoService.read(id)
    override suspend fun readAll(): List<PaymentInfo> = paymentInfoDaoService.readAll()
    override suspend fun update(id: UUID, model: PaymentInfo) = paymentInfoDaoService.update(id, model)
    override suspend fun updateAll(modelMap: Map<UUID, PaymentInfo>) = paymentInfoDaoService.updateAll(modelMap)
    override suspend fun delete(id: UUID) = paymentInfoDaoService.delete(id)
    override suspend fun deleteAll() = paymentInfoDaoService.deleteAll()
}