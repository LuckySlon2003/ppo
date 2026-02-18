package com.example.datasource.local.dao

import com.example.datasource.local.entity.ResidingPlaceCharacteristicsEntity
import com.example.datasource.local.mapper.toResidingPlaceCharacteristicsEntity
import com.example.datasource.local.table.ResidingPlacesCharacteristicsTable
import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import java.util.*

abstract class ResidingPlacesCharacteristicsDao() {
    fun insert(residingPlaceCharacteristicsEntity: ResidingPlaceCharacteristicsEntity): UUID =
        ResidingPlacesCharacteristicsTable.insert { insertStatement ->
            updateStatement(insertStatement, residingPlaceCharacteristicsEntity)
        }[ResidingPlacesCharacteristicsTable.id].value

    fun batchInsert(residingPlaceCharacteristicsEntitiesList: List<ResidingPlaceCharacteristicsEntity>): List<UUID> =
        ResidingPlacesCharacteristicsTable.batchInsert(residingPlaceCharacteristicsEntitiesList) { residingPlaceCharacteristicsEntity ->
            ResidingPlacesCharacteristicsTable.updateStatement(this, residingPlaceCharacteristicsEntity)
        }.map { res -> res[ResidingPlacesCharacteristicsTable.id].value }

    fun read(id: UUID): ResidingPlaceCharacteristicsEntity? =
        ResidingPlacesCharacteristicsTable.select { ResidingPlacesCharacteristicsTable.id eq id }.singleOrNull()
            ?.toResidingPlaceCharacteristicsEntity()

    fun readAll(): List<ResidingPlaceCharacteristicsEntity> =
        ResidingPlacesCharacteristicsTable.selectAll().map { it.toResidingPlaceCharacteristicsEntity() }

    fun update(id: UUID, residingPlaceCharacteristicsEntity: ResidingPlaceCharacteristicsEntity) =
        ResidingPlacesCharacteristicsTable.update({ ResidingPlacesCharacteristicsTable.id eq id }) { updateStatement ->
            updateStatement(updateStatement, residingPlaceCharacteristicsEntity)
        }

    fun updateAll(residingPlaceCharacteristicsEntityMap: Map<UUID, ResidingPlaceCharacteristicsEntity>) =
        residingPlaceCharacteristicsEntityMap.forEach { (id, residingPlaceCharacteristicsEntity) ->
            ResidingPlacesCharacteristicsTable.update({ ResidingPlacesCharacteristicsTable.id eq id }) { updateStatement ->
                updateStatement(
                    updateStatement,
                    residingPlaceCharacteristicsEntity
                )
            }
        }

    fun delete(id: UUID) = ResidingPlacesCharacteristicsTable.deleteWhere { ResidingPlacesCharacteristicsTable.id eq id }

    fun deleteAll() = ResidingPlacesCharacteristicsTable.deleteAll()
}