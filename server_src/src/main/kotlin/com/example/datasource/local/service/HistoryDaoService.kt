package com.example.datasource.local.service

import com.example.data.datasource.local.service.IHistoryDaoService
import com.example.datasource.local.dao.HistoryDao
import com.example.datasource.local.dao.UsersDao
import com.example.datasource.local.dao.OffersDao
import com.example.datasource.local.dao.PaymentsDao
import com.example.datasource.local.entity.PaymentEntity
import com.example.datasource.local.mapper.toDomain
import com.example.datasource.local.mapper.toEntity
import com.example.domain.model.History
import com.example.exceptions.InsertFailedException
import kotlinx.coroutines.Dispatchers
import org.jetbrains.exposed.sql.transactions.experimental.newSuspendedTransaction
import java.util.*

class HistoryDaoService(
    private val historyDao: HistoryDao,
    private val usersDao: UsersDao
) : IHistoryDaoService {

    private suspend fun <T> dbQuery(block: suspend () -> T): T =
        newSuspendedTransaction(Dispatchers.IO) { block() }

    override suspend fun insert(model: History): UUID = dbQuery {
        if (usersDao.read(model.userId) == null) {
            throw InsertFailedException("Incorrect user_id")
        }

        historyDao.insert(model.toEntity())
    }

    override suspend fun insertAll(modelList: List<History>): List<UUID> = dbQuery {
        historyDao.batchInsert(modelList.map { it.toEntity() })
    }

    override suspend fun read(id: UUID): History? = dbQuery { historyDao.read(id)?.toDomain() }

    override suspend fun readAll(): List<History> = dbQuery { historyDao.readAll().map { it.toDomain() } }

    override suspend fun update(id: UUID, model: History): Unit = dbQuery {
        if (usersDao.read(model.userId) == null) {
            throw InsertFailedException("Incorrect user_id")
        }

        historyDao.update(id, model.toEntity())
    }

    override suspend fun updateAll(modelMap: Map<UUID, History>) =
        dbQuery { historyDao.updateAll(modelMap.mapValues { it.value.toEntity() }) }

    override suspend fun delete(id: UUID): Unit = dbQuery { historyDao.delete(id) }

    override suspend fun deleteAll(): Unit = dbQuery { historyDao.deleteAll() }
}