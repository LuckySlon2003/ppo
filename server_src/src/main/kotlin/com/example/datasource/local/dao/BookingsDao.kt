package com.example.datasource.local.dao

import com.example.datasource.local.entity.BookingEntity
import com.example.datasource.local.mapper.toBookingEntity
import com.example.datasource.local.table.BookingsTable
import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import java.util.*

abstract class BookingsDao() {
    fun insert(bookingEntity: BookingEntity): UUID = BookingsTable.insert { insertStatement ->
        updateStatement(insertStatement, bookingEntity)
    }[BookingsTable.id].value

    fun batchInsert(bookingEntitiesList: List<BookingEntity>): List<UUID> =
        BookingsTable.batchInsert(bookingEntitiesList) { bookingEntity ->
            BookingsTable.updateStatement(this, bookingEntity)
        }.map { res -> res[BookingsTable.id].value }

    fun read(id: UUID): BookingEntity? =
        BookingsTable.select { BookingsTable.id eq id }.singleOrNull()?.toBookingEntity()

    fun readAll(): List<BookingEntity> = BookingsTable.selectAll().map { it.toBookingEntity() }

    fun update(id: UUID, bookingEntity: BookingEntity) =
        BookingsTable.update({ BookingsTable.id eq id }) { updateStatement ->
            updateStatement(updateStatement, bookingEntity)
        }

    fun updateAll(bookingEntityMap: Map<UUID, BookingEntity>) = bookingEntityMap.forEach { (id, bookingEntity) ->
        BookingsTable.update({ BookingsTable.id eq id }) { updateStatement ->
            updateStatement(
                updateStatement,
                bookingEntity
            )
        }
    }

    fun delete(id: UUID) = BookingsTable.deleteWhere { BookingsTable.id eq id }

    fun deleteAll() = BookingsTable.deleteAll()
}