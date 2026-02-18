package com.example.datasource.local.table

import com.example.datasource.local.entity.TourResidingPlaceEntity
import org.jetbrains.exposed.dao.id.UUIDTable
import org.jetbrains.exposed.sql.statements.UpdateBuilder

object ToursResidingPlacesTable : UUIDTable() {
    val tourId = reference("tour_id", ToursTable)
    val residingPlaceId = reference("residing_place_id", ResidingPlacesTable)

    fun updateStatement(st: UpdateBuilder<Int>, entity: TourResidingPlaceEntity) {
        st[tourId] = entity.tourId
        st[residingPlaceId] = entity.residingPlaceId
    }
}