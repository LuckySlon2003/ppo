package com.example.data.datasource.local.service

import com.example.domain.model.Offer
import java.util.*

interface IOffersDaoService {
    suspend fun insert(model: Offer): UUID
    suspend fun insertAll(modelList: List<Offer>): List<UUID>
    suspend fun read(id: UUID): Offer?
    suspend fun readAll(): List<Offer>
    suspend fun update(id: UUID, model: Offer)
    suspend fun updateAll(modelMap: Map<UUID, Offer>)
    suspend fun delete(id: UUID)
    suspend fun deleteAll()
}