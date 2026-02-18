package com.example.domain.repository

import com.example.domain.model.Address
import java.util.*

interface IAddressesRepository {
    suspend fun insert(model: Address): UUID
    suspend fun insertAll(modelList: List<Address>): List<UUID>
    suspend fun read(id: UUID): Address?
    suspend fun readAll(): List<Address>
    suspend fun update(id: UUID, model: Address)
    suspend fun updateAll(modelMap: Map<UUID, Address>)
    suspend fun delete(id: UUID)
    suspend fun deleteAll()
}