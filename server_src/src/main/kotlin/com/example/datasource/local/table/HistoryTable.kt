package com.example.datasource.local.table

import com.example.datasource.local.entity.HistoryEntity
import org.jetbrains.exposed.dao.id.UUIDTable
import org.jetbrains.exposed.sql.kotlin.datetime.date
import org.jetbrains.exposed.sql.statements.UpdateBuilder

object HistoryTable : UUIDTable() {
    val userId = reference("user_id", UsersTable)
    val description = text("description")
    val departureDate = date("departure_date")
    val returnDate = date("return_date")

    fun updateStatement(st: UpdateBuilder<Int>, entity: HistoryEntity) {
        st[userId] = entity.userId
        st[description] = entity.description
        st[departureDate] = entity.departureDate
        st[returnDate] = entity.returnDate
    }
}