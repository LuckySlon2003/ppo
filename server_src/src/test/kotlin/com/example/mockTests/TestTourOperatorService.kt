//package com.example.mockTests
//
//import com.example.domain.model.Tour
//import com.example.datasource.local.service.TourOperatorService
//import com.example.domain.repository.TourOperatorRepository
//import com.example.domain.model.TourOperator
//import com.example.domain.repository.TourRepository
//import io.mockk.mockk
//import io.mockk.every
//import io.mockk.impl.annotations.MockK
//
//import org.junit.Assert
//import org.junit.Test
//
//class TestTourOperatorService {
//    @Test
//    fun testAddTourOperatorSuccess() {
//        val correctTourOperatorId = 1
//
//        @MockK
//        val tourOperatorRepository = mockk<TourOperatorRepository>()
//        @MockK
//        val tourRepository = mockk<TourRepository>()
//
//        every { tourOperatorRepository.createTourOperator("NatalieTours") } returns correctTourOperatorId
//
//        val service = TourOperatorService(tourOperatorRepository, tourRepository)
//
//        val result = service.addTourOperator("NatalieTours")
//        Assert.assertEquals(result, correctTourOperatorId)
//    }
//
//    @Test
//    fun testAddTourOperatorFail() {
//        val errorTourOperatorId = 1
//
//        @MockK
//        val tourOperatorRepository = mockk<TourOperatorRepository>()
//        @MockK
//        val tourRepository = mockk<TourRepository>()
//
//        every { tourOperatorRepository.createTourOperator("NatalieTours") } returns errorTourOperatorId
//
//        val service = TourOperatorService(tourOperatorRepository, tourRepository)
//
//        val result = service.addTourOperator("NatalieTours")
//        Assert.assertEquals(result, errorTourOperatorId)
//    }
//
//    @Test
//    fun testUpdateTourOperatorSuccess() {
//        val correctTourOperatorId = 1
//        val correctTourOperator = TourOperator()
//
//        @MockK
//        val tourRepository = mockk<TourRepository>()
//        @MockK
//        val tourOperatorRepository = mockk<TourOperatorRepository>()
//
//        every { tourOperatorRepository.getTourOperatorById(10) } returns correctTourOperator
//        every { tourOperatorRepository.updateTourOperator(10) } returns correctTourOperatorId
//
//        val service = TourOperatorService(tourOperatorRepository, tourRepository)
//
//        val result = service.updateTourOperator(10)
//        Assert.assertEquals(result, correctTourOperatorId)
//    }
//
//    @Test
//    fun testUpdateTourOperatorFail() {
//        val errorTourOperatorId = -1
//        val errorTourOperator = null
//
//        @MockK
//        val tourRepository = mockk<TourRepository>()
//        @MockK
//        val tourOperatorRepository = mockk<TourOperatorRepository>()
//
//        every { tourOperatorRepository.getTourOperatorById(10) } returns errorTourOperator
//        every { tourOperatorRepository.updateTourOperator(10) } returns errorTourOperatorId
//
//        val service = TourOperatorService(tourOperatorRepository, tourRepository)
//
//        val result = service.updateTourOperator(10)
//        Assert.assertEquals(result, errorTourOperatorId)
//    }
//
//    @Test
//    fun testDeleteTourOperatorSuccess() {
//        val correctTourOperatorId = 1
//        val correctTourOperator = TourOperator()
//
//        @MockK
//        val tourRepository = mockk<TourRepository>()
//        @MockK
//        val tourOperatorRepository = mockk<TourOperatorRepository>()
//
//        every { tourOperatorRepository.getTourOperatorById(10) } returns correctTourOperator
//        every { tourOperatorRepository.deleteTourOperator(10) } returns correctTourOperatorId
//
//        val service = TourOperatorService(tourOperatorRepository, tourRepository)
//
//        val result = service.deleteTourOperator(10)
//        Assert.assertEquals(result, correctTourOperatorId)
//    }
//
//    @Test
//    fun testDeleteTourOperatorFail() {
//        val incorrectTourOperatorId = -1
//        val incorrectTourOperator = null
//
//        @MockK
//        val tourRepository = mockk<TourRepository>()
//        @MockK
//        val tourOperatorRepository = mockk<TourOperatorRepository>()
//
//        every { tourOperatorRepository.getTourOperatorById(10) } returns incorrectTourOperator
//        every { tourOperatorRepository.deleteTourOperator(10) } returns incorrectTourOperatorId
//
//        val service = TourOperatorService(tourOperatorRepository, tourRepository)
//
//        val result = service.deleteTourOperator(10)
//        Assert.assertEquals(result, incorrectTourOperatorId)
//    }
//
//    @Test
//    fun testGetTourOperatorsSuccess() {
//        val correctTourOperatorsList = listOf<TourOperator>()
//
//        @MockK
//        val tourRepository = mockk<TourRepository>()
//        @MockK
//        val tourOperatorRepository = mockk<TourOperatorRepository>()
//
//        every { tourOperatorRepository.getTourOperators() } returns correctTourOperatorsList
//
//        val service = TourOperatorService(tourOperatorRepository, tourRepository)
//
//        val result = service.getTourOperators()
//        Assert.assertEquals(result, correctTourOperatorsList)
//    }
//
//    @Test
//    fun testGetTourOperatorByIdSuccess() {
//        val correctTourOperator = TourOperator()
//
//        @MockK
//        val tourRepository = mockk<TourRepository>()
//        @MockK
//        val tourOperatorRepository = mockk<TourOperatorRepository>()
//
//        every { tourOperatorRepository.getTourOperatorById(10) } returns correctTourOperator
//
//        val service = TourOperatorService(tourOperatorRepository, tourRepository)
//
//        val result = service.getTourOperatorById(10)
//        Assert.assertEquals(result, correctTourOperator)
//    }
//
//    @Test
//    fun testGetTourOperatorByIdFail() {
//        val incorrectTourOperator = null
//
//        @MockK
//        val tourRepository = mockk<TourRepository>()
//        @MockK
//        val tourOperatorRepository = mockk<TourOperatorRepository>()
//
//        every { tourOperatorRepository.getTourOperatorById(10) } returns incorrectTourOperator
//
//        val service = TourOperatorService(tourOperatorRepository, tourRepository)
//
//        val result = service.getTourOperatorById(10)
//        Assert.assertEquals(result, incorrectTourOperator)
//    }
//
//    @Test
//    fun testGetToursByOperatorIdSuccess() {
//        val correctOperatorTours = listOf<Tour>()
//
//        @MockK
//        val tourRepository = mockk<TourRepository>()
//        @MockK
//        val tourOperatorRepository = mockk<TourOperatorRepository>()
//
//        every { tourRepository.getTours() } returns correctOperatorTours
//
//        val service = TourOperatorService(tourOperatorRepository, tourRepository)
//
//        val result = service.getToursByOperatorId(10)
//        Assert.assertEquals(result, correctOperatorTours)
//    }
//}