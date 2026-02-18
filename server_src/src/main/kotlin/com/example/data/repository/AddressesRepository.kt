package com.example.data.repository

import com.example.data.datasource.local.service.IAddressesDaoService
import com.example.domain.model.Address
import com.example.domain.repository.IAddressesRepository
import java.util.*

class AddressesRepository(private val addressesDaoService: IAddressesDaoService) : IAddressesRepository {
    override suspend fun insert(model: Address): UUID = addressesDaoService.insert(model)
    override suspend fun insertAll(modelList: List<Address>): List<UUID> = addressesDaoService.insertAll(modelList)
    override suspend fun read(id: UUID): Address? = addressesDaoService.read(id)
    override suspend fun readAll(): List<Address> = addressesDaoService.readAll()
    override suspend fun update(id: UUID, model: Address) = addressesDaoService.update(id, model)
    override suspend fun updateAll(modelMap: Map<UUID, Address>) = addressesDaoService.updateAll(modelMap)
    override suspend fun delete(id: UUID) = addressesDaoService.delete(id)
    override suspend fun deleteAll() = addressesDaoService.deleteAll()
}