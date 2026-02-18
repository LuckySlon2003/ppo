package com.example.datasource.local.service

import com.example.data.datasource.local.service.IOffersDaoService
import com.example.datasource.local.dao.OffersDao
import com.example.datasource.local.dao.ToursDao
import com.example.datasource.local.mapper.toDomain
import com.example.datasource.local.mapper.toEntity
import com.example.domain.model.Offer
import kotlinx.coroutines.Dispatchers
import org.jetbrains.exposed.sql.transactions.experimental.newSuspendedTransaction
import com.example.exceptions.*
import java.util.*

class OffersDaoService(
    private val offersDao: OffersDao,
    private val toursDao: ToursDao
) : IOffersDaoService {

    private suspend fun <T> dbQuery(block: suspend () -> T): T =
        newSuspendedTransaction(Dispatchers.IO) { block() }

    override suspend fun insert(model: Offer): UUID = dbQuery {
        if (toursDao.read(model.tourId) == null) {
            throw InsertFailedException("Incorrect tour_id")
        }

        offersDao.insert(model.toEntity())
    }

    override suspend fun insertAll(modelList: List<Offer>): List<UUID> = dbQuery { offersDao.batchInsert(modelList.map { it.toEntity() }) }

    override suspend fun read(id: UUID): Offer? = dbQuery { offersDao.read(id)?.toDomain() }

    override suspend fun readAll(): List<Offer> = dbQuery { offersDao.readAll().map { it.toDomain() } }

    override suspend fun update(id: UUID, model: Offer): Unit = dbQuery {
        if (toursDao.read(model.tourId) == null) {
            throw InsertFailedException("Incorrect tour_id")
        }

        offersDao.update(id, model.toEntity())
    }

    override suspend fun updateAll(modelMap: Map<UUID, Offer>) =
        dbQuery { offersDao.updateAll(modelMap.mapValues { it.value.toEntity() }) }

    override suspend fun delete(id: UUID): Unit = dbQuery { offersDao.delete(id) }

    override suspend fun deleteAll(): Unit = dbQuery { offersDao.deleteAll() }
}