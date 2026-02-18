package com.example.datasource.local.service

import com.example.data.datasource.local.service.IResidingPlacesDaoService
import com.example.datasource.local.dao.AddressesDao
import com.example.datasource.local.dao.ResidingPlacesDao
import com.example.datasource.local.mapper.toDomain
import com.example.datasource.local.mapper.toEntity
import com.example.domain.model.ResidingPlace
import com.example.exceptions.InsertFailedException
import kotlinx.coroutines.Dispatchers
import org.jetbrains.exposed.sql.transactions.experimental.newSuspendedTransaction
import java.util.*

class ResidingPlacesDaoService(
    private val residingPlacesDao: ResidingPlacesDao,
    private val addressesDao: AddressesDao
) : IResidingPlacesDaoService {

    private suspend fun <T> dbQuery(block: suspend () -> T): T =
        newSuspendedTransaction(Dispatchers.IO) { block() }

    override suspend fun insert(model: ResidingPlace): UUID = dbQuery {
        if (addressesDao.read(model.addressId) == null) {
            throw InsertFailedException("Incorrect address_id")
        }

        residingPlacesDao.insert(model.toEntity())
    }

    override suspend fun insertAll(modelList: List<ResidingPlace>): List<UUID> =
        dbQuery { residingPlacesDao.batchInsert(modelList.map { it.toEntity() }) }

    override suspend fun read(id: UUID): ResidingPlace? = dbQuery { residingPlacesDao.read(id)?.toDomain() }

    override suspend fun readAll(): List<ResidingPlace> = dbQuery { residingPlacesDao.readAll().map { it.toDomain() } }

    override suspend fun update(id: UUID, model: ResidingPlace): Unit = dbQuery {
        if (addressesDao.read(model.addressId) == null) {
            throw InsertFailedException("Incorrect address_id")
        }

        residingPlacesDao.update(id, model.toEntity())
    }

    override suspend fun updateAll(modelMap: Map<UUID, ResidingPlace>) =
        dbQuery { residingPlacesDao.updateAll(modelMap.mapValues { it.value.toEntity() }) }

    override suspend fun delete(id: UUID): Unit = dbQuery { residingPlacesDao.delete(id) }

    override suspend fun deleteAll(): Unit = dbQuery { residingPlacesDao.deleteAll() }
}