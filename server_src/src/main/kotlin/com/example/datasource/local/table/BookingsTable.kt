package com.example.datasource.local.table

import com.example.datasource.local.entity.BookingEntity
import org.jetbrains.exposed.dao.id.UUIDTable
import org.jetbrains.exposed.sql.kotlin.datetime.date
import org.jetbrains.exposed.sql.statements.UpdateBuilder

object BookingsTable : UUIDTable() {
    val userId = reference("user_id", UsersTable)
    val offerId = reference("offer_id", OffersTable)
    val paymentId = reference("payment_id", PaymentsTable)
    val status = varchar("status", 128)
    val dateCreated = date("date_created")

    fun updateStatement(st: UpdateBuilder<Int>, entity: BookingEntity) {
        st[userId] = entity.userId
        st[offerId] = entity.offerId
        st[paymentId] = entity.paymentId
        st[status] = entity.status
        st[dateCreated] = entity.dateCreated
    }
}