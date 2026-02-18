package com.example.datasource.local.dao

import com.example.datasource.local.entity.TourResidingPlaceEntity
import com.example.datasource.local.mapper.toTourResidingPlaceEntity
import com.example.datasource.local.table.ToursResidingPlacesTable
import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import java.util.*

abstract class ToursResidingPlacesDao() {
    fun insert(tourResidingPlaceEntity: TourResidingPlaceEntity): UUID = ToursResidingPlacesTable.insert { insertStatement ->
        updateStatement(insertStatement, tourResidingPlaceEntity)
    }[ToursResidingPlacesTable.id].value

    fun batchInsert(tourResidingPlaceEntitiesList: List<TourResidingPlaceEntity>): List<UUID> =
        ToursResidingPlacesTable.batchInsert(tourResidingPlaceEntitiesList) { tourResidingPlaceEntity ->
            ToursResidingPlacesTable.updateStatement(this, tourResidingPlaceEntity)
        }.map { res -> res[ToursResidingPlacesTable.id].value }

    fun read(id: UUID): TourResidingPlaceEntity? =
        ToursResidingPlacesTable.select { ToursResidingPlacesTable.id eq id }.singleOrNull()?.toTourResidingPlaceEntity()

    fun readAll(): List<TourResidingPlaceEntity> = ToursResidingPlacesTable.selectAll().map { it.toTourResidingPlaceEntity() }

    fun update(id: UUID, tourResidingPlaceEntity: TourResidingPlaceEntity) =
        ToursResidingPlacesTable.update({ ToursResidingPlacesTable.id eq id }) { updateStatement ->
            updateStatement(updateStatement, tourResidingPlaceEntity)
        }

    fun updateAll(tourResidingPlaceEntityMap: Map<UUID, TourResidingPlaceEntity>) = tourResidingPlaceEntityMap.forEach { (id, tourResidingPlaceEntity) ->
        ToursResidingPlacesTable.update({ ToursResidingPlacesTable.id eq id }) { updateStatement ->
            updateStatement(
                updateStatement,
                tourResidingPlaceEntity
            )
        }
    }

    fun delete(id: UUID) = ToursResidingPlacesTable.deleteWhere { ToursResidingPlacesTable.id eq id }

    fun deleteAll() = ToursResidingPlacesTable.deleteAll()
}