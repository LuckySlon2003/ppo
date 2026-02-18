package com.example.appTests

import com.example.data.repository.*
import com.example.datasource.local.service.*
import com.example.datasource.local.table.*
import com.example.datasource.local.dao.*
import com.example.domain.model.*
import com.example.route.util.toUUID
import io.ktor.server.testing.*
import kotlinx.datetime.LocalDate
import kotlinx.datetime.toLocalDate
import org.jetbrains.exposed.sql.Database
import org.jetbrains.exposed.sql.SchemaUtils
import org.jetbrains.exposed.sql.transactions.transaction

import org.junit.Test

class appTests {
    private val dbConnect = Database.connect(
        url = "jdbc:postgresql://localhost:5432/course",
        user = "mikhailyurchenko",
        driver = "org.postgresql.Driver",
        password = ""
    )

    init {
        createTables()
    }

    private fun createTables() = transaction {
        SchemaUtils.create(
            AddressesTable,
            BookingsTable,
            OffersTable,
            HistoryTable,
            PaymentsTable,
            PaymentsInfoTable,
            ResidingPlacesCharacteristicsTable,
            ResidingPlacesTable,
            TourOperatorsTable,
            ToursResidingPlacesTable,
            ToursTable,
            UsersTable
        )
    }

    @Test
    fun testHistoryRepository() = testApplication {
        val historyService = HistoryDaoService(object : HistoryDao() {}, object : UsersDao() {})
        val historyRep = HistoryRepository(historyService)

        val historyModel = History(
            userId = "f04eb747-6b66-4a6a-ba6d-58db5d8e5dce".toUUID(),
            description = "very good description",
            departureDate = LocalDate(2024, 4, 16),
            returnDate = LocalDate(2024, 4, 26)
        )
        val historyId = historyRep.insert(historyModel)

        println(historyId)
        println(historyRep.read(historyId))
        //historyRep.deleteAll()
        println(historyRep.readAll())
    }

    @Test
    fun testAddressesRepository() = testApplication {
        val addrService = AddressesDaoService(object : AddressesDao() {})
        val addrRep = AddressesRepository(addrService)

        val addrModel = Address(country = "Russia", locality = "Moscow", street = "Bakunina", houseNumber = "71/2")
        val addrId = addrRep.insert(addrModel)

        println(addrId)
        println(addrRep.read(addrId))
        //addrRep.deleteAll()
        println(addrRep.readAll())
    }

    @Test
    fun testBookingsRepository() = testApplication {
        val bookService = BookingsDaoService(object : BookingsDao() {}, object : UsersDao() {}, object : OffersDao() {})
        val bookRep = BookingsRepository(bookService)

        val bookModel =
            Booking(
                userId = "f04eb747-6b66-4a6a-ba6d-58db5d8e5dce".toUUID(),
                offerId = "2b8c3608-6ce8-40bc-bfcf-370fe63367e6".toUUID(),
                paymentId = "3524db26-473f-4c0d-b0e4-ce69f03fcbb3".toUUID(),
                status = "ready",
                dateCreated = LocalDate(2024, 4, 16)
            )
        val bookId = bookRep.insert(bookModel)

        println(bookId)
        println(bookRep.read(bookId))
        //bookRep.deleteAll()
        println(bookRep.readAll())
    }

    @Test
    fun testOffersRepository() = testApplication {
        val offerService = OffersDaoService(object : OffersDao() {}, object : ToursDao() {})
        val offerRep = OffersRepository(offerService)

        val offerModel = Offer(
            departureDate = LocalDate(2024, 4, 16),
            returnDate = LocalDate(2024, 4, 17),
            nightsCount = 2,
            touristsCount = 3,
            price = 100.2,
            tourId = "50b56dd6-8da9-4c88-a802-dd8fe4f3c7d2".toUUID()
        )
        val offerId = offerRep.insert(offerModel)

        println(offerId)
        println(offerRep.read(offerId))
        //offerRep.deleteAll()
        println(offerRep.readAll())
    }

    @Test
    fun testPaymentsRepository() = testApplication {
        val paymentService = PaymentsDaoService(object : PaymentsDao() {})
        val paymentRep = PaymentsRepository(paymentService)

        val paymentModel = Payment(
            status = "accepted",
            price = 100.2
        )
        val paymentId = paymentRep.insert(paymentModel)

        println(paymentId)
        println(paymentRep.read(paymentId))
        //paymentRep.deleteAll()
        println(paymentRep.readAll())
    }

    @Test
    fun testResidingPlacesRepository() = testApplication {
        val residingPlaceService = ResidingPlacesDaoService(object : ResidingPlacesDao() {}, object : AddressesDao() {})
        val residingPlaceRep = ResidingPlacesRepository(residingPlaceService)

        val residingPlaceModel = ResidingPlace(
            name = "hotel",
            description = "the best hotel in the world",
            addressId = "1856d58b-7c8f-4fdf-86e9-28dffdcd497b".toUUID(),
            rating = 4.2
        )
        val residingPlaceId = residingPlaceRep.insert(residingPlaceModel)

        println(residingPlaceId)
        println(residingPlaceRep.read(residingPlaceId))
        //residingPlaceRep.deleteAll()
        println(residingPlaceRep.readAll())
    }

    @Test
    fun testTourOperatorsRepository() = testApplication {
        val tourOperatorService = TourOperatorsDaoService(object : TourOperatorsDao() {}, object : AddressesDao() {})
        val tourOperatorRep = TourOperatorsRepository(tourOperatorService)

        val tourOperatorModel = TourOperator(
            name = "blahblah",
            phone = "891192883432",
            email = "blahblah@gmail.com",
            addressId = "1856d58b-7c8f-4fdf-86e9-28dffdcd497b".toUUID(),
            profilePicture = "yesyes",
            rating = 4.5
        )
        val tourOperatorId = tourOperatorRep.insert(tourOperatorModel)

        println(tourOperatorId)
        println(tourOperatorRep.read(tourOperatorId))
        //tourOperatorRep.deleteAll()
        println(tourOperatorRep.readAll())
    }

    @Test
    fun testToursRepository() = testApplication {
        val tourService = ToursDaoService(object : ToursDao() {}, object : TourOperatorsDao() {})
        val tourRep = ToursRepository(tourService)

        val tourModel = Tour(
            description = "the best tour in the world",
            tourOperatorId = "c3705cf5-3d05-4e6a-8303-fdcd67c5428b".toUUID()
        )
        val tourId = tourRep.insert(tourModel)

        println(tourId)
        println(tourRep.read(tourId))
        //tourRep.deleteAll()
        println(tourRep.readAll())
    }

    @Test
    fun testUsersRepository() = testApplication {
        val userService = UsersDaoService(object : UsersDao() {})
        val userRep = UsersRepository(userService)

        val userModel = User(
            name = "Mikhail",
            surname = "Yurchenko",
            email = "mikhail@gmail.com",
            phone = "0987654321",
            password = "123456",
            profilePicture = "thebestpic"
        )
        val userId = userRep.insert(userModel)

        println(userId)
        println(userRep.read(userId))
        //userRep.deleteAll()
        println(userRep.readAll())
    }

//    @Test
//    fun testPaymentsInfoRepository() = testApplication {
//        val piService = PaymentsInfoDaoService(object : PaymentsInfoDao() {})
//        val piRep = PaymentsInfoRepository(piService)
//
//        val paymentsInfoModel = PaymentInfo(
//            userId = "f04eb747-6b66-4a6a-ba6d-58db5d8e5dce".toUUID(),
//            cardNumber = "regrgeg",
//            cardHolderName = "mikhail@gmail.com",
//            expirationDate = "2020-06-01".toLocalDate(),
//            cvvCode = 123
//        )
//        val piId = piRep.insert(paymentsInfoModel)
//
//        println(piId)
//        //println(piRep.read(piId))
//        //userRep.deleteAll()
//        println(piRep.readAll())
//    }

    @Test
    fun testToursOneRepository() = testApplication {
        val tourService = ToursDaoService(object : ToursDao() {}, object : TourOperatorsDao() {})
        val tourRep = ToursRepository(tourService)

        val tourModel = Tour(
            description = "hhahahahah",
            tourOperatorId = "c3705cf5-3d05-4e6a-8303-fdcd67c5428b".toUUID()
        )
        val tourId = tourRep.insert(tourModel)

        println(tourId)
        println(tourRep.read(tourId))
        //tourRep.deleteAll()
        println(tourRep.readAll())
    }

    @Test
    fun testToursTwoRepository() = testApplication {
        val tourService = ToursDaoService(object : ToursDao() {}, object : TourOperatorsDao() {})
        val tourRep = ToursRepository(tourService)

        val tourModel = Tour(
            description = "hahahahah1",
            tourOperatorId = "c3705cf5-3d05-4e6a-8303-fdcd67c5428b".toUUID()
        )
        val tourId = tourRep.insert(tourModel)

        println(tourId)
        println(tourRep.read(tourId))
        //tourRep.deleteAll()
        println(tourRep.readAll())
    }
}