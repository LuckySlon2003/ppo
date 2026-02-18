package com.example.datasource.local.service

import com.example.data.datasource.local.service.IPaymentsDaoService
import com.example.datasource.local.dao.PaymentsDao
import com.example.datasource.local.mapper.toDomain
import com.example.datasource.local.mapper.toEntity
import com.example.domain.model.Payment
import kotlinx.coroutines.Dispatchers
import org.jetbrains.exposed.sql.transactions.experimental.newSuspendedTransaction
import java.util.*

class PaymentsDaoService(
    private val paymentsDao: PaymentsDao
) : IPaymentsDaoService {

    private suspend fun <T> dbQuery(block: suspend () -> T): T =
        newSuspendedTransaction(Dispatchers.IO) { block() }

    override suspend fun insert(model: Payment): UUID = dbQuery { paymentsDao.insert(model.toEntity()) }

    override suspend fun insertAll(modelList: List<Payment>): List<UUID> =
        dbQuery { paymentsDao.batchInsert(modelList.map { it.toEntity() }) }

    override suspend fun read(id: UUID): Payment? = dbQuery { paymentsDao.read(id)?.toDomain() }

    override suspend fun readAll(): List<Payment> = dbQuery { paymentsDao.readAll().map { it.toDomain() } }

    override suspend fun update(id: UUID, model: Payment): Unit = dbQuery { paymentsDao.update(id, model.toEntity()) }

    override suspend fun updateAll(modelMap: Map<UUID, Payment>) =
        dbQuery { paymentsDao.updateAll(modelMap.mapValues { it.value.toEntity() }) }

    override suspend fun delete(id: UUID): Unit = dbQuery { paymentsDao.delete(id) }

    override suspend fun deleteAll(): Unit = dbQuery { paymentsDao.deleteAll() }
}