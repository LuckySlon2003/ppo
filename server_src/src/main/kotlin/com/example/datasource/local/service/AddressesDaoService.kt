package com.example.datasource.local.service

import com.example.data.datasource.local.service.IAddressesDaoService
import com.example.datasource.local.dao.AddressesDao
import com.example.datasource.local.mapper.toDomain
import com.example.datasource.local.mapper.toEntity
import com.example.domain.model.Address
import kotlinx.coroutines.Dispatchers
import org.jetbrains.exposed.sql.transactions.experimental.newSuspendedTransaction
import java.util.*

class AddressesDaoService(
    private val addressesDao: AddressesDao
) : IAddressesDaoService {

    private suspend fun <T> dbQuery(block: suspend () -> T): T =
        newSuspendedTransaction(Dispatchers.IO) { block() }

    override suspend fun insert(model: Address): UUID = dbQuery { addressesDao.insert(model.toEntity()) }

    override suspend fun insertAll(modelList: List<Address>): List<UUID> =
        dbQuery { addressesDao.batchInsert(modelList.map { it.toEntity() }) }

    override suspend fun read(id: UUID): Address? = dbQuery { addressesDao.read(id)?.toDomain() }

    override suspend fun readAll(): List<Address> = dbQuery { addressesDao.readAll().map { it.toDomain() } }

    override suspend fun update(id: UUID, model: Address): Unit = dbQuery { addressesDao.update(id, model.toEntity()) }

    override suspend fun updateAll(modelMap: Map<UUID, Address>) =
        dbQuery { addressesDao.updateAll(modelMap.mapValues { it.value.toEntity() }) }

    override suspend fun delete(id: UUID): Unit = dbQuery { addressesDao.delete(id) }

    override suspend fun deleteAll(): Unit = dbQuery { addressesDao.deleteAll() }
}