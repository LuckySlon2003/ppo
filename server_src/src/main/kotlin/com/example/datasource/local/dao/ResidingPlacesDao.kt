package com.example.datasource.local.dao

import com.example.datasource.local.entity.ResidingPlaceEntity
import com.example.datasource.local.mapper.toResidingPlaceEntity
import com.example.datasource.local.table.ResidingPlacesTable
import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import java.util.*

abstract class ResidingPlacesDao() {
    fun insert(residingPlaceEntity: ResidingPlaceEntity): UUID = ResidingPlacesTable.insert { insertStatement ->
        updateStatement(insertStatement, residingPlaceEntity)
    }[ResidingPlacesTable.id].value

    fun batchInsert(residingPlaceEntitiesList: List<ResidingPlaceEntity>): List<UUID> =
        ResidingPlacesTable.batchInsert(residingPlaceEntitiesList) { residingPlaceEntity ->
            ResidingPlacesTable.updateStatement(this, residingPlaceEntity)
        }.map { res -> res[ResidingPlacesTable.id].value }

    fun read(id: UUID): ResidingPlaceEntity? =
        ResidingPlacesTable.select { ResidingPlacesTable.id eq id }.singleOrNull()?.toResidingPlaceEntity()

    fun readAll(): List<ResidingPlaceEntity> = ResidingPlacesTable.selectAll().map { it.toResidingPlaceEntity() }

    fun update(id: UUID, residingPlaceEntity: ResidingPlaceEntity) =
        ResidingPlacesTable.update({ ResidingPlacesTable.id eq id }) { updateStatement ->
            updateStatement(updateStatement, residingPlaceEntity)
        }

    fun updateAll(residingPlaceEntityMap: Map<UUID, ResidingPlaceEntity>) =
        residingPlaceEntityMap.forEach { (id, residingPlaceEntity) ->
            ResidingPlacesTable.update({ ResidingPlacesTable.id eq id }) { updateStatement ->
                updateStatement(
                    updateStatement,
                    residingPlaceEntity
                )
            }
        }

    fun delete(id: UUID) = ResidingPlacesTable.deleteWhere { ResidingPlacesTable.id eq id }

    fun deleteAll() = ResidingPlacesTable.deleteAll()
}