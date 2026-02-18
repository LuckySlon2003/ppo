package com.example.datasource.local.service

import com.example.data.datasource.local.service.IPaymentsInfoDaoService
import com.example.datasource.local.dao.PaymentsInfoDao
import com.example.datasource.local.mapper.toDomain
import com.example.datasource.local.mapper.toEntity
import com.example.domain.model.PaymentInfo
import kotlinx.coroutines.Dispatchers
import org.jetbrains.exposed.sql.transactions.experimental.newSuspendedTransaction
import java.util.*

class PaymentsInfoDaoService(
    private val paymentsInfoDao: PaymentsInfoDao
) : IPaymentsInfoDaoService {

    private suspend fun <T> dbQuery(block: suspend () -> T): T =
        newSuspendedTransaction(Dispatchers.IO) { block() }

    override suspend fun insert(model: PaymentInfo): UUID = dbQuery { paymentsInfoDao.insert(model.toEntity()) }

    override suspend fun insertAll(modelList: List<PaymentInfo>): List<UUID> =
        dbQuery { paymentsInfoDao.batchInsert(modelList.map { it.toEntity() }) }

    override suspend fun read(id: UUID): PaymentInfo? = dbQuery { paymentsInfoDao.read(id)?.toDomain() }

    override suspend fun readAll(): List<PaymentInfo> = dbQuery { paymentsInfoDao.readAll().map { it.toDomain() } }

    override suspend fun update(id: UUID, model: PaymentInfo): Unit = dbQuery { paymentsInfoDao.update(id, model.toEntity()) }

    override suspend fun updateAll(modelMap: Map<UUID, PaymentInfo>) =
        dbQuery { paymentsInfoDao.updateAll(modelMap.mapValues { it.value.toEntity() }) }

    override suspend fun delete(id: UUID): Unit = dbQuery { paymentsInfoDao.delete(id) }

    override suspend fun deleteAll(): Unit = dbQuery { paymentsInfoDao.deleteAll() }
}