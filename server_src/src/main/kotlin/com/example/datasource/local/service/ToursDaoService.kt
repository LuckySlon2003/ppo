package com.example.datasource.local.service

import com.example.data.datasource.local.service.IToursDaoService
import com.example.datasource.local.dao.TourOperatorsDao
import com.example.datasource.local.dao.ToursDao
import com.example.datasource.local.mapper.toDomain
import com.example.datasource.local.mapper.toEntity
import com.example.domain.model.Tour
import com.example.exceptions.InsertFailedException
import kotlinx.coroutines.Dispatchers
import org.jetbrains.exposed.sql.transactions.experimental.newSuspendedTransaction
import java.util.*

class ToursDaoService(
    private val toursDao: ToursDao,
    private val tourOperatorsDao: TourOperatorsDao
) : IToursDaoService {

    private suspend fun <T> dbQuery(block: suspend () -> T): T =
        newSuspendedTransaction(Dispatchers.IO) { block() }

    override suspend fun insert(model: Tour): UUID = dbQuery {
        if (tourOperatorsDao.read(model.tourOperatorId) == null) {
            throw InsertFailedException("Incorrect tour_operator_id")
        }

        toursDao.insert(model.toEntity())
    }

    override suspend fun insertAll(modelList: List<Tour>): List<UUID> =
        dbQuery { toursDao.batchInsert(modelList.map { it.toEntity() }) }

    override suspend fun read(id: UUID): Tour? = dbQuery { toursDao.read(id)?.toDomain() }

    override suspend fun readAll(): List<Tour> = dbQuery { toursDao.readAll().map { it.toDomain() } }

    override suspend fun update(id: UUID, model: Tour): Unit = dbQuery {
        if (tourOperatorsDao.read(model.tourOperatorId) == null) {
            throw InsertFailedException("Incorrect tour_operator_id")
        }

        toursDao.update(id, model.toEntity())
    }

    override suspend fun updateAll(modelMap: Map<UUID, Tour>) =
        dbQuery { toursDao.updateAll(modelMap.mapValues { it.value.toEntity() }) }

    override suspend fun delete(id: UUID): Unit = dbQuery { toursDao.delete(id) }

    override suspend fun deleteAll(): Unit = dbQuery { toursDao.deleteAll() }
}