//package com.example.mockTests
//
//import com.example.domain.model.Booking
//import com.example.datasource.local.service.BookingService
//import com.example.domain.repository.BookingRepository
//import io.mockk.mockk
//import io.mockk.every
//import io.mockk.impl.annotations.MockK
//
//import org.junit.Assert
//import org.junit.Test
//
//class TestBookingService {
//    @Test
//    fun testAddBookingSuccess() {
//        val correctBookingId = 1
//
//        @MockK
//        val bookingRepository = mockk<BookingRepository>()
//
//        every { bookingRepository.createBooking(1, 2, 3, "done", "25.07.2003") } returns correctBookingId
//
//        val service = BookingService(bookingRepository)
//
//        val result = service.addBooking(1, 2, 3, "done", "25.07.2003")
//        Assert.assertEquals(result, correctBookingId)
//    }
//
//    @Test
//    fun testAddBookingFail() {
//        val errorBookingId = -1
//
//        @MockK
//        val bookingRepository = mockk<BookingRepository>()
//
//        every { bookingRepository.createBooking(1, 2, 3, "done", "25.07.2003") } returns errorBookingId
//
//        val service = BookingService(bookingRepository)
//
//        val result = service.addBooking(1, 2, 3, "done", "25.07.2003")
//        Assert.assertEquals(result, errorBookingId)
//    }
//
//    @Test
//    fun testUpdateBookingSuccess() {
//        val correctBookingId = 1
//        val correctBooking = Booking()
//
//        @MockK
//        val bookingRepository = mockk<BookingRepository>()
//
//        every { bookingRepository.getBookingById(10) } returns correctBooking
//        every { bookingRepository.updateBooking(10, 1, 2, 3, "done", "25.07.2003") } returns correctBookingId
//
//        val service = BookingService(bookingRepository)
//
//        val result = service.updateBooking(10, 1, 2, 3, "done", "25.07.2003")
//        Assert.assertEquals(result, correctBookingId)
//    }
//
//    @Test
//    fun testUpdateBookingFail() {
//        val errorBookingId = -1
//        val errorBooking = null
//
//        @MockK
//        val bookingRepository = mockk<BookingRepository>()
//
//        every { bookingRepository.getBookingById(10) } returns errorBooking
//        every { bookingRepository.updateBooking(10, 1, 2, 3, "done", "25.07.2003") } returns errorBookingId
//
//        val service = BookingService(bookingRepository)
//
//        val result = service.updateBooking(10, 1, 2, 3, "done", "25.07.2003")
//        Assert.assertEquals(result, errorBookingId)
//    }
//
//    @Test
//    fun testDeleteBookingSuccess() {
//        val correctBookingId = 1
//        val correctBooking = Booking()
//
//        @MockK
//        val bookingRepository = mockk<BookingRepository>()
//
//        every { bookingRepository.getBookingById(10) } returns correctBooking
//        every { bookingRepository.deleteBooking(10) } returns correctBookingId
//
//        val service = BookingService(bookingRepository)
//
//        val result = service.deleteBooking(10)
//        Assert.assertEquals(result, correctBookingId)
//    }
//
//    @Test
//    fun testDeleteBookingFail() {
//        val incorrectBookingId = -1
//        val incorrectBooking = null
//
//        @MockK
//        val bookingRepository = mockk<BookingRepository>()
//
//        every { bookingRepository.getBookingById(10) } returns incorrectBooking
//        every { bookingRepository.deleteBooking(10) } returns incorrectBookingId
//
//        val service = BookingService(bookingRepository)
//
//        val result = service.deleteBooking(10)
//        Assert.assertEquals(result, incorrectBookingId)
//    }
//
//    @Test
//    fun testGetBookingsSuccess() {
//        val correctBookingsList = listOf<Booking>()
//
//        @MockK
//        val bookingRepository = mockk<BookingRepository>()
//
//        every { bookingRepository.getBookings() } returns correctBookingsList
//
//        val service = BookingService(bookingRepository)
//
//        val result = service.getBookings()
//        Assert.assertEquals(result, correctBookingsList)
//    }
//
//    @Test
//    fun testGetBookingByIdSuccess() {
//        val correctBooking = Booking()
//
//        @MockK
//        val bookingRepository = mockk<BookingRepository>()
//
//        every { bookingRepository.getBookingById(10) } returns correctBooking
//
//        val service = BookingService(bookingRepository)
//
//        val result = service.getBookingById(10)
//        Assert.assertEquals(result, correctBooking)
//    }
//
//    @Test
//    fun testGetBookingByIdFail() {
//        val incorrectBooking = null
//
//        @MockK
//        val bookingRepository = mockk<BookingRepository>()
//
//        every { bookingRepository.getBookingById(10) } returns incorrectBooking
//
//        val service = BookingService(bookingRepository)
//
//        val result = service.getBookingById(10)
//        Assert.assertEquals(result, incorrectBooking)
//    }
//}