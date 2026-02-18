package com.example.datasource.local.table

import com.example.datasource.local.entity.OfferEntity
import org.jetbrains.exposed.dao.id.UUIDTable
import org.jetbrains.exposed.sql.kotlin.datetime.date
import org.jetbrains.exposed.sql.statements.UpdateBuilder

object OffersTable : UUIDTable() {
    val departureDate = date("departure_date")
    val returnDate = date("return_date")
    val nightsCount = integer("nights_count")
    val touristsCount = integer("tourists_count")
    val price = double("price")
    val tourId = reference("tour_id", ToursTable)

    fun updateStatement(st: UpdateBuilder<Int>, entity: OfferEntity) {
        st[departureDate] = entity.departureDate
        st[returnDate] = entity.returnDate
        st[nightsCount] = entity.nightsCount
        st[touristsCount] = entity.touristsCount
        st[price] = entity.price
        st[tourId] = entity.tourId
    }
}