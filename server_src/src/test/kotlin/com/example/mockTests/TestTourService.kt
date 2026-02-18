//package com.example.mockTests
//
//import com.example.datasource.local.service.TourService
//import com.example.domain.repository.TourRepository
//import com.example.domain.repository.TourOperatorRepository
//import com.example.domain.model.Tour
//import com.example.domain.model.TourOperator
//import io.mockk.mockk
//import io.mockk.every
//import io.mockk.impl.annotations.MockK
//
//import org.junit.Assert
//import org.junit.Test
//
//class TestTourService {
//    @Test
//    fun testAddTourSuccess() {
//        val correctTourId = 1
//        val correctTourOperator = TourOperator()
//
//        @MockK
//        val tourRepository = mockk<TourRepository>()
//        @MockK
//        val tourOperatorRepository = mockk<TourOperatorRepository>()
//
//        every { tourOperatorRepository.getTourOperatorById(10) } returns correctTourOperator
//        every { tourRepository.createTour(10) } returns correctTourId
//
//        val service = TourService(tourRepository, tourOperatorRepository)
//
//        val result = service.addTour(10)
//        Assert.assertEquals(result, correctTourId)
//    }
//
//    @Test
//    fun testAddTourFail() {
//        val errorTourId = -1
//        val errorTourOperator = null
//
//        @MockK
//        val tourRepository = mockk<TourRepository>()
//        @MockK
//        val tourOperatorRepository = mockk<TourOperatorRepository>()
//
//        every { tourOperatorRepository.getTourOperatorById(10) } returns errorTourOperator
//        every { tourRepository.createTour(10) } returns errorTourId
//
//        val service = TourService(tourRepository, tourOperatorRepository)
//
//        val result = service.addTour(10)
//        Assert.assertEquals(result, errorTourId)
//    }
//
//    @Test
//    fun testUpdateTourSuccess() {
//        val correctTourId = 1
//        val correctTourOperator = TourOperator()
//        val correctTour = Tour()
//
//        @MockK
//        val tourRepository = mockk<TourRepository>()
//        @MockK
//        val tourOperatorRepository = mockk<TourOperatorRepository>()
//
//        every { tourOperatorRepository.getTourOperatorById(10) } returns correctTourOperator
//        every { tourRepository.getTourById(10) } returns correctTour
//        every { tourRepository.updateTour(10) } returns correctTourId
//
//        val service = TourService(tourRepository, tourOperatorRepository)
//
//        val result = service.updateTour(10)
//        Assert.assertEquals(result, correctTourId)
//    }
//
//    @Test
//    fun testUpdateTourFail() {
//        val errorTourId = -1
//        val errorTourOperator = null
//        val errorTour = null
//
//        @MockK
//        val tourRepository = mockk<TourRepository>()
//        @MockK
//        val tourOperatorRepository = mockk<TourOperatorRepository>()
//
//        every { tourOperatorRepository.getTourOperatorById(10) } returns errorTourOperator
//        every { tourRepository.getTourById(10) } returns errorTour
//        every { tourRepository.updateTour(10) } returns errorTourId
//
//        val service = TourService(tourRepository, tourOperatorRepository)
//
//        val result = service.updateTour(10)
//        Assert.assertEquals(result, errorTourId)
//    }
//
//    @Test
//    fun testDeleteTourSuccess() {
//        val correctTour = Tour()
//        val successCode = 0
//
//        @MockK
//        val tourRepository = mockk<TourRepository>()
//        @MockK
//        val tourOperatorRepository = mockk<TourOperatorRepository>()
//
//        every { tourRepository.getTourById(10) } returns correctTour
//        every { tourRepository.deleteTour(10) } returns successCode
//
//        val service = TourService(tourRepository, tourOperatorRepository)
//
//        val result = service.deleteTour(10)
//        Assert.assertEquals(result, successCode)
//    }
//
//    @Test
//    fun testDeleteTourFail() {
//        val errorTour = null
//        val errorCode = -1
//
//        @MockK
//        val tourRepository = mockk<TourRepository>()
//        @MockK
//        val tourOperatorRepository = mockk<TourOperatorRepository>()
//
//        every { tourRepository.getTourById(10) } returns errorTour
//        every { tourRepository.deleteTour(10) } returns errorCode
//
//        val service = TourService(tourRepository, tourOperatorRepository)
//
//        val result = service.deleteTour(10)
//        Assert.assertEquals(result, errorCode)
//    }
//
//    @Test
//    fun testGetToursSuccess() {
//        val correctToursList = listOf<Tour>()
//
//        @MockK
//        val repository = mockk<TourRepository>()
//        @MockK
//        val tourOperatorRepository = mockk<TourOperatorRepository>()
//
//        every { repository.getTours() } returns correctToursList
//        val service = TourService(repository, tourOperatorRepository)
//
//        val result = service.getTours()
//        Assert.assertEquals(result, correctToursList)
//    }
//
//    @Test
//    fun testGetTourByIdSuccess() {
//        val correctTour = Tour()
//
//        @MockK
//        val tourRepository = mockk<TourRepository>()
//        @MockK
//        val tourOperatorRepository = mockk<TourOperatorRepository>()
//
//        every { tourRepository.getTourById(10) } returns correctTour
//
//        val service = TourService(tourRepository, tourOperatorRepository)
//
//        val result = service.getTourById(10)
//        Assert.assertEquals(result, correctTour)
//    }
//
//    @Test
//    fun testGetTourByIdFail() {
//        val errorTour = null
//
//        @MockK
//        val tourRepository = mockk<TourRepository>()
//        @MockK
//        val tourOperatorRepository = mockk<TourOperatorRepository>()
//
//        every { tourRepository.getTourById(10) } returns errorTour
//
//        val service = TourService(tourRepository, tourOperatorRepository)
//
//        val result = service.getTourById(10)
//        Assert.assertEquals(result, errorTour)
//    }
//}