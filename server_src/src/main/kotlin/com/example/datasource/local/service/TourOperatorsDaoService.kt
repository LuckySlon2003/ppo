package com.example.datasource.local.service

import com.example.data.datasource.local.service.ITourOperatorsDaoService
import com.example.datasource.local.dao.AddressesDao
import com.example.datasource.local.dao.TourOperatorsDao
import com.example.datasource.local.mapper.toDomain
import com.example.datasource.local.mapper.toEntity
import com.example.domain.model.TourOperator
import com.example.exceptions.InsertFailedException
import kotlinx.coroutines.Dispatchers
import org.jetbrains.exposed.sql.transactions.experimental.newSuspendedTransaction
import java.util.*

class TourOperatorsDaoService(
    private val tourOperatorsDao: TourOperatorsDao,
    private val addressesDao: AddressesDao
) : ITourOperatorsDaoService {

    private suspend fun <T> dbQuery(block: suspend () -> T): T =
        newSuspendedTransaction(Dispatchers.IO) { block() }

    override suspend fun insert(model: TourOperator): UUID = dbQuery {
        if (addressesDao.read(model.addressId) == null) {
            throw InsertFailedException("Incorrect address_id")
        }

        tourOperatorsDao.insert(model.toEntity())
    }

    override suspend fun insertAll(modelList: List<TourOperator>): List<UUID> =
        dbQuery { tourOperatorsDao.batchInsert(modelList.map { it.toEntity() }) }

    override suspend fun read(id: UUID): TourOperator? = dbQuery { tourOperatorsDao.read(id)?.toDomain() }

    override suspend fun readAll(): List<TourOperator> = dbQuery { tourOperatorsDao.readAll().map { it.toDomain() } }

    override suspend fun update(id: UUID, model: TourOperator): Unit = dbQuery {
        if (addressesDao.read(model.addressId) == null) {
            throw InsertFailedException("Incorrect address_id")
        }

        tourOperatorsDao.update(id, model.toEntity())
    }

    override suspend fun updateAll(modelMap: Map<UUID, TourOperator>) =
        dbQuery { tourOperatorsDao.updateAll(modelMap.mapValues { it.value.toEntity() }) }

    override suspend fun delete(id: UUID): Unit = dbQuery { tourOperatorsDao.delete(id) }

    override suspend fun deleteAll(): Unit = dbQuery { tourOperatorsDao.deleteAll() }
}