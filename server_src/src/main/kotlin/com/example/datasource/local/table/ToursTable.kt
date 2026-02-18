package com.example.datasource.local.table

import com.example.datasource.local.entity.TourEntity
import org.jetbrains.exposed.dao.id.UUIDTable
import org.jetbrains.exposed.sql.statements.UpdateBuilder

object ToursTable : UUIDTable() {
    val tourOperatorId = reference("tour_operator_id", TourOperatorsTable)
    val description = text("description")

    fun updateStatement(st: UpdateBuilder<Int>, entity: TourEntity) {
        st[tourOperatorId] = entity.tourOperatorId
        st[description] = entity.description
    }
}