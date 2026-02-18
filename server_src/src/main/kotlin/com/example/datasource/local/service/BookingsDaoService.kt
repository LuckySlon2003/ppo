package com.example.datasource.local.service

import com.example.data.datasource.local.service.IBookingsDaoService
import com.example.datasource.local.dao.BookingsDao
import com.example.datasource.local.dao.UsersDao
import com.example.datasource.local.dao.OffersDao
import com.example.datasource.local.dao.PaymentsDao
import com.example.datasource.local.entity.PaymentEntity
import com.example.datasource.local.mapper.toDomain
import com.example.datasource.local.mapper.toEntity
import com.example.domain.model.Booking
import com.example.exceptions.InsertFailedException
import kotlinx.coroutines.Dispatchers
import org.jetbrains.exposed.sql.transactions.experimental.newSuspendedTransaction
import java.util.*

class BookingsDaoService(
    private val bookingsDao: BookingsDao,
    private val usersDao: UsersDao,
    private val offersDao: OffersDao
) : IBookingsDaoService {

    private suspend fun <T> dbQuery(block: suspend () -> T): T =
        newSuspendedTransaction(Dispatchers.IO) { block() }

    override suspend fun insert(model: Booking): UUID = dbQuery {
        if (usersDao.read(model.userId) == null) {
            throw InsertFailedException("Incorrect user_id")
        }
        if (offersDao.read(model.offerId) == null) {
            throw InsertFailedException("Incorrect offer_id")
        }

        bookingsDao.insert(model.toEntity())
    }

    override suspend fun insertAll(modelList: List<Booking>): List<UUID> = dbQuery {
        bookingsDao.batchInsert(modelList.map { it.toEntity() })
    }

    override suspend fun read(id: UUID): Booking? = dbQuery { bookingsDao.read(id)?.toDomain() }

    override suspend fun readAll(): List<Booking> = dbQuery { bookingsDao.readAll().map { it.toDomain() } }

    override suspend fun update(id: UUID, model: Booking): Unit = dbQuery {
        if (usersDao.read(model.userId) == null) {
            throw InsertFailedException("Incorrect user_id")
        }
        if (offersDao.read(model.offerId) == null) {
            throw InsertFailedException("Incorrect offer_id")
        }

        bookingsDao.update(id, model.toEntity())
    }

    override suspend fun updateAll(modelMap: Map<UUID, Booking>) =
        dbQuery { bookingsDao.updateAll(modelMap.mapValues { it.value.toEntity() }) }

    override suspend fun delete(id: UUID): Unit = dbQuery { bookingsDao.delete(id) }

    override suspend fun deleteAll(): Unit = dbQuery { bookingsDao.deleteAll() }
}