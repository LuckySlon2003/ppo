package com.example.datasource.local.dao

import com.example.datasource.local.entity.TourOperatorEntity
import com.example.datasource.local.mapper.toTourOperatorEntity
import com.example.datasource.local.table.TourOperatorsTable
import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import java.util.*

abstract class TourOperatorsDao() {
    fun insert(tourOperatorEntity: TourOperatorEntity): UUID = TourOperatorsTable.insert { insertStatement ->
        updateStatement(insertStatement, tourOperatorEntity)
    }[TourOperatorsTable.id].value

    fun batchInsert(tourOperatorEntitiesList: List<TourOperatorEntity>): List<UUID> =
        TourOperatorsTable.batchInsert(tourOperatorEntitiesList) { tourOperatorEntity ->
            TourOperatorsTable.updateStatement(this, tourOperatorEntity)
        }.map { res -> res[TourOperatorsTable.id].value }

    fun read(id: UUID): TourOperatorEntity? =
        TourOperatorsTable.select { TourOperatorsTable.id eq id }.singleOrNull()?.toTourOperatorEntity()

    fun readAll(): List<TourOperatorEntity> = TourOperatorsTable.selectAll().map { it.toTourOperatorEntity() }

    fun update(id: UUID, tourOperatorEntity: TourOperatorEntity) =
        TourOperatorsTable.update({ TourOperatorsTable.id eq id }) { updateStatement ->
            updateStatement(updateStatement, tourOperatorEntity)
        }

    fun updateAll(tourOperatorEntityMap: Map<UUID, TourOperatorEntity>) =
        tourOperatorEntityMap.forEach { (id, tourOperatorEntity) ->
            TourOperatorsTable.update({ TourOperatorsTable.id eq id }) { updateStatement ->
                updateStatement(
                    updateStatement,
                    tourOperatorEntity
                )
            }
        }

    fun delete(id: UUID) = TourOperatorsTable.deleteWhere { TourOperatorsTable.id eq id }

    fun deleteAll() = TourOperatorsTable.deleteAll()
}