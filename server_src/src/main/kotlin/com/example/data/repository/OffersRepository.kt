package com.example.data.repository

import com.example.data.datasource.local.service.IOffersDaoService
import com.example.domain.model.Offer
import com.example.domain.repository.IOffersRepository
import java.util.*

class OffersRepository(private val offersDaoService: IOffersDaoService) : IOffersRepository {
    override suspend fun insert(model: Offer): UUID = offersDaoService.insert(model)
    override suspend fun insertAll(modelList: List<Offer>): List<UUID> = offersDaoService.insertAll(modelList)
    override suspend fun read(id: UUID): Offer? = offersDaoService.read(id)
    override suspend fun readAll(): List<Offer> = offersDaoService.readAll()
    override suspend fun update(id: UUID, model: Offer) = offersDaoService.update(id, model)
    override suspend fun updateAll(modelMap: Map<UUID, Offer>) = offersDaoService.updateAll(modelMap)
    override suspend fun delete(id: UUID) = offersDaoService.delete(id)
    override suspend fun deleteAll() = offersDaoService.deleteAll()
}