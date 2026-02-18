package com.example.datasource.local.dao

import com.example.datasource.local.entity.TourEntity
import com.example.datasource.local.mapper.toTourEntity
import com.example.datasource.local.table.ToursTable
import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import java.util.*

abstract class ToursDao() {
    fun insert(tourEntity: TourEntity): UUID = ToursTable.insert { insertStatement ->
        updateStatement(insertStatement, tourEntity)
    }[ToursTable.id].value

    fun batchInsert(tourEntitiesList: List<TourEntity>): List<UUID> =
        ToursTable.batchInsert(tourEntitiesList) { tourEntity ->
            ToursTable.updateStatement(this, tourEntity)
        }.map { res -> res[ToursTable.id].value }

    fun read(id: UUID): TourEntity? =
        ToursTable.select { ToursTable.id eq id }.singleOrNull()?.toTourEntity()

    fun readAll(): List<TourEntity> = ToursTable.selectAll().map { it.toTourEntity() }

    fun update(id: UUID, tourEntity: TourEntity) =
        ToursTable.update({ ToursTable.id eq id }) { updateStatement ->
            updateStatement(updateStatement, tourEntity)
        }

    fun updateAll(tourEntityMap: Map<UUID, TourEntity>) = tourEntityMap.forEach { (id, tourEntity) ->
        ToursTable.update({ ToursTable.id eq id }) { updateStatement ->
            updateStatement(
                updateStatement,
                tourEntity
            )
        }
    }

    fun delete(id: UUID) = ToursTable.deleteWhere { ToursTable.id eq id }

    fun deleteAll() = ToursTable.deleteAll()
}