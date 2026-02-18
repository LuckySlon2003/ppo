package com.example.datasource.local.service

import com.example.data.datasource.local.service.IResidingPlacesCharacteristicsDaoService
import com.example.datasource.local.dao.OffersDao
import com.example.datasource.local.dao.ResidingPlacesCharacteristicsDao
import com.example.datasource.local.dao.ResidingPlacesDao
import com.example.datasource.local.mapper.toDomain
import com.example.datasource.local.mapper.toEntity
import com.example.domain.model.ResidingPlaceCharacteristics
import com.example.exceptions.InsertFailedException
import kotlinx.coroutines.Dispatchers
import org.jetbrains.exposed.sql.transactions.experimental.newSuspendedTransaction
import java.util.*

class ResidingPlacesCharacteristicsDaoService(
    private val residingPlacesCharacteristicsDao: ResidingPlacesCharacteristicsDao,
    private val residingPlacesDao: ResidingPlacesDao,
    private val offersDao: OffersDao
) : IResidingPlacesCharacteristicsDaoService {

    private suspend fun <T> dbQuery(block: suspend () -> T): T =
        newSuspendedTransaction(Dispatchers.IO) { block() }

    override suspend fun insert(model: ResidingPlaceCharacteristics): UUID = dbQuery {
        if (residingPlacesDao.read(model.residingPlaceId) == null){
            throw InsertFailedException("Incorrect residing_place_id")
        }
        if (offersDao.read(model.offerId) == null) {
            throw InsertFailedException("Incorrect offers_place_id")
        }

        residingPlacesCharacteristicsDao.insert(model.toEntity())
    }

    override suspend fun insertAll(modelList: List<ResidingPlaceCharacteristics>): List<UUID> =
        dbQuery { residingPlacesCharacteristicsDao.batchInsert(modelList.map { it.toEntity() }) }

    override suspend fun read(id: UUID): ResidingPlaceCharacteristics? = dbQuery { residingPlacesCharacteristicsDao.read(id)?.toDomain() }

    override suspend fun readAll(): List<ResidingPlaceCharacteristics> = dbQuery { residingPlacesCharacteristicsDao.readAll().map { it.toDomain() } }

    override suspend fun update(id: UUID, model: ResidingPlaceCharacteristics): Unit = dbQuery {
        if (residingPlacesDao.read(model.residingPlaceId) == null){
            throw InsertFailedException("Incorrect residing_place_id")
        }
        if (offersDao.read(model.offerId) == null) {
            throw InsertFailedException("Incorrect offers_place_id")
        }

        residingPlacesCharacteristicsDao.update(id, model.toEntity())
    }

    override suspend fun updateAll(modelMap: Map<UUID, ResidingPlaceCharacteristics>) =
        dbQuery { residingPlacesCharacteristicsDao.updateAll(modelMap.mapValues { it.value.toEntity() }) }

    override suspend fun delete(id: UUID): Unit = dbQuery { residingPlacesCharacteristicsDao.delete(id) }

    override suspend fun deleteAll(): Unit = dbQuery { residingPlacesCharacteristicsDao.deleteAll() }
}