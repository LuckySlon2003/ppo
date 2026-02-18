package com.example.datasource.local.table

import com.example.datasource.local.entity.ResidingPlaceCharacteristicsEntity
import org.jetbrains.exposed.dao.id.UUIDTable
import org.jetbrains.exposed.sql.kotlin.datetime.date
import org.jetbrains.exposed.sql.statements.UpdateBuilder

object ResidingPlacesCharacteristicsTable : UUIDTable() {
    val checkInDate = date("check_in_date")
    val checkOutDate = date("check_out_date")
    val roomCategory = varchar("room_category", 128)
    val mealsType = varchar("meals_type", 128)
    val conveniences = text("conveniences")
    val residingPlaceId = reference("residing_place_id", ResidingPlacesTable)
    val offerId = reference("offer_id", OffersTable)

    fun updateStatement(st: UpdateBuilder<Int>, entity: ResidingPlaceCharacteristicsEntity) {
        st[checkInDate] = entity.checkInDate
        st[checkOutDate] = entity.checkOutDate
        st[roomCategory] = entity.roomCategory
        st[mealsType] = entity.mealsType
        st[conveniences] = entity.conveniences
        st[residingPlaceId] = entity.residingPlaceId
        st[offerId] = entity.offerId
    }
}