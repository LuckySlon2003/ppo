package com.example.datasource.local.dao

import com.example.datasource.local.entity.OfferEntity
import com.example.datasource.local.mapper.toOfferEntity
import com.example.datasource.local.table.OffersTable
import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import java.util.*

abstract class OffersDao() {
    fun insert(offerEntity: OfferEntity): UUID = OffersTable.insert { insertStatement ->
        updateStatement(insertStatement, offerEntity)
    }[OffersTable.id].value

    fun batchInsert(tourCharacteristicsEntitiesList: List<OfferEntity>): List<UUID> =
        OffersTable.batchInsert(tourCharacteristicsEntitiesList) { tourCharacteristicsEntity ->
            OffersTable.updateStatement(this, tourCharacteristicsEntity)
        }.map { res -> res[OffersTable.id].value }

    fun read(id: UUID): OfferEntity? =
        OffersTable.select { OffersTable.id eq id }.singleOrNull()?.toOfferEntity()

    fun readAll(): List<OfferEntity> = OffersTable.selectAll().map { it.toOfferEntity() }

    fun update(id: UUID, offerEntity: OfferEntity) =
        OffersTable.update({ OffersTable.id eq id }) { updateStatement ->
            updateStatement(updateStatement, offerEntity)
        }

    fun updateAll(offerEntityMap: Map<UUID, OfferEntity>) = offerEntityMap.forEach { (id, tourCharacteristicsEntity) ->
        OffersTable.update({ OffersTable.id eq id }) { updateStatement ->
            updateStatement(
                updateStatement,
                tourCharacteristicsEntity
            )
        }
    }

    fun delete(id: UUID) = OffersTable.deleteWhere { OffersTable.id eq id }

    fun deleteAll() = OffersTable.deleteAll()
}