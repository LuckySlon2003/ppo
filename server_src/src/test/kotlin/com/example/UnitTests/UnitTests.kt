package com.example.UnitTests

import com.example.data.repository.HistoryRepository
import com.example.datasource.local.dao.HistoryDao
import com.example.datasource.local.dao.UsersDao
import com.example.datasource.local.service.HistoryDaoService
import com.example.datasource.local.table.*
import com.example.domain.model.History
import com.example.route.util.toUUID
import io.ktor.server.testing.*
import junit.framework.TestCase.*
import kotlinx.datetime.LocalDate
import org.jetbrains.exposed.sql.Database
import org.jetbrains.exposed.sql.SchemaUtils
import org.jetbrains.exposed.sql.transactions.transaction

import org.junit.Test

class UnitTests {
    private val dbConnect = Database.connect(
        url = "jdbc:postgresql://localhost:5432/course",
        user = "mikhailyurchenko",
        driver = "org.postgresql.Driver",
        password = ""
    )

    init {
        createTable()
    }

    private fun createTable() = transaction {
        SchemaUtils.create(
            HistoryTable
        )
    }

    @Test
    fun testInsertHistoryRepository() = testApplication {
        val service = HistoryDaoService(object : HistoryDao() {}, object : UsersDao() {})
        val repository = HistoryRepository(service)

        val history = History(
            userId = "f04eb747-6b66-4a6a-ba6d-58db5d8e5dce".toUUID(),
            description = "Test Description",
            departureDate = LocalDate(2024, 6, 1),
            returnDate = LocalDate(2024, 6, 10)
        )

        val id = repository.insert(history)
        val insertedHistory = repository.read(id)

        assertNotNull(insertedHistory)
        assertEquals(history.userId, insertedHistory?.userId)
        assertEquals(history.description, insertedHistory?.description)
        assertEquals(history.departureDate, insertedHistory?.departureDate)
        assertEquals(history.returnDate, insertedHistory?.returnDate)
    }

    @Test
    fun testInsertAllHistoryRepository() = testApplication {
        val service = HistoryDaoService(object : HistoryDao() {}, object : UsersDao() {})
        val repository = HistoryRepository(service)

        val histories = listOf(
            History(
            userId = "f04eb747-6b66-4a6a-ba6d-58db5d8e5dce".toUUID(),
            description = "Test Description",
            departureDate = LocalDate(2024, 6, 1),
            returnDate = LocalDate(2024, 6, 10)),
            History(
                userId = "f04eb747-6b66-4a6a-ba6d-58db5d8e5dce".toUUID(),
                description = "Test Description2",
                departureDate = LocalDate(2025, 6, 1),
                returnDate = LocalDate(2025, 6, 10)),
        )

        val ids = repository.insertAll(histories)
        //val insertedHistory = repository.read(id)

        val insertedHistories = ids.mapNotNull { repository.read(it) }

        assertEquals(2, insertedHistories.size)
        assertEquals(histories[0].description, insertedHistories[0].description)
        assertEquals(histories[1].description, insertedHistories[1].description)
    }

    @Test
    fun testReadHistoryRepository() = testApplication {
        val service = HistoryDaoService(object : HistoryDao() {}, object : UsersDao() {})
        val repository = HistoryRepository(service)

        val history = History(
            userId = "f04eb747-6b66-4a6a-ba6d-58db5d8e5dce".toUUID(),
            description = "Test Description",
            departureDate = LocalDate(2024, 6, 1),
            returnDate = LocalDate(2024, 6, 10)
        )

        val id = repository.insert(history)
        val readHistory = repository.read(id)

        assertNotNull(readHistory)
        assertEquals(history.description, readHistory?.description)
    }

    @Test
    fun testReadAllHistoryRepository() = testApplication {
        val service = HistoryDaoService(object : HistoryDao() {}, object : UsersDao() {})
        val repository = HistoryRepository(service)

        repository.deleteAll()

        val history1 = History(userId = "f04eb747-6b66-4a6a-ba6d-58db5d8e5dce".toUUID(), description = "Test 1", departureDate = LocalDate(2024, 6, 1), returnDate = LocalDate(2024, 6, 10))
        val history2 = History(userId = "f04eb747-6b66-4a6a-ba6d-58db5d8e5dce".toUUID(), description = "Test 2", departureDate = LocalDate(2024, 7, 1), returnDate = LocalDate(2024, 7, 10))

        repository.insert(history1)
        repository.insert(history2)

        val allHistories = repository.readAll()

        assertEquals(2, allHistories.size)
        assertTrue(allHistories.any { it.description == "Test 1" })
        assertTrue(allHistories.any { it.description == "Test 2" })
    }

    @Test
    fun testUpdateHistoryRepository() = testApplication {
        val service = HistoryDaoService(object : HistoryDao() {}, object : UsersDao() {})
        val repository = HistoryRepository(service)

        val history = History(
            userId = "f04eb747-6b66-4a6a-ba6d-58db5d8e5dce".toUUID(),
            description = "Test Description",
            departureDate = LocalDate(2024, 6, 1),
            returnDate = LocalDate(2024, 6, 10)
        )

        val id = repository.insert(history)
        val updatedHistory = history.copy(description = "Updated Description")

        repository.update(id, updatedHistory)
        val readHistory = repository.read(id)

        assertNotNull(readHistory)
        assertEquals("Updated Description", readHistory?.description)
    }

    @Test
    fun testDeleteHistoryRepository() = testApplication {
        val service = HistoryDaoService(object : HistoryDao() {}, object : UsersDao() {})
        val repository = HistoryRepository(service)

        val history = History(
            userId = "f04eb747-6b66-4a6a-ba6d-58db5d8e5dce".toUUID(),
            description = "Test Description",
            departureDate = LocalDate(2024, 6, 1),
            returnDate = LocalDate(2024, 6, 10)
        )

        val id = repository.insert(history)
        repository.delete(id)
        val readHistory = repository.read(id)

        assertNull(readHistory)
    }
}