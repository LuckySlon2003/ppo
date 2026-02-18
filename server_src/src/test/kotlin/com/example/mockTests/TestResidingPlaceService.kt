//package com.example.mockTests
//
//import com.example.domain.model.ResidingPlace
//import com.example.datasource.local.service.ResidingPlaceService
//import com.example.domain.repository.ResidingPlaceRepository
//import com.example.domain.repository.LocationRepository
//import io.mockk.mockk
//import io.mockk.every
//import io.mockk.impl.annotations.MockK
//
//import org.junit.Assert
//import org.junit.Test
//
//class TestResidingPlaceService {
//    @Test
//    fun testAddResidingPlaceSuccess() {
//        val correctResidingPlaceId = 1
//        val correctLocation = Location()
//
//        @MockK
//        val locationRepository = mockk<LocationRepository>()
//        @MockK
//        val residingPlaceRepository = mockk<ResidingPlaceRepository>()
//
//        every { locationRepository.getLocationById( 10) } returns correctLocation
//        every { residingPlaceRepository.createResidingPlace("Papilion", 10) } returns correctResidingPlaceId
//
//        val service = ResidingPlaceService(residingPlaceRepository, locationRepository)
//
//        val result = service.addResidingPlace("Papilion", 10)
//        Assert.assertEquals(result, correctResidingPlaceId)
//    }
//
//    @Test
//    fun testAddResidingPlaceFail() {
//        val errorResidingPlaceId = -1
//        val errorLocation = null
//
//        @MockK
//        val locationRepository = mockk<LocationRepository>()
//        @MockK
//        val residingPlaceRepository = mockk<ResidingPlaceRepository>()
//
//        every { locationRepository.getLocationById( 10) } returns errorLocation
//        every { residingPlaceRepository.createResidingPlace("Papilion", 10) } returns errorResidingPlaceId
//
//        val service = ResidingPlaceService(residingPlaceRepository, locationRepository)
//
//        val result = service.addResidingPlace("Papilion", 10)
//        Assert.assertEquals(result, errorResidingPlaceId)
//    }
//
//    @Test
//    fun testUpdateResidingPlaceSuccess() {
//        val correctResidingPlaceId = 1
//        val correctLocation = Location()
//        val correctResidingPlace = ResidingPlace()
//
//        @MockK
//        val locationRepository = mockk<LocationRepository>()
//        @MockK
//        val residingPlaceRepository = mockk<ResidingPlaceRepository>()
//
//        every { residingPlaceRepository.getResidingPlaceById(10) } returns correctResidingPlace
//        every { locationRepository.getLocationById(5) } returns correctLocation
//        every { residingPlaceRepository.updateResidingPlace(10) } returns correctResidingPlaceId
//
//        val service = ResidingPlaceService(residingPlaceRepository, locationRepository)
//
//        val result = service.updateResidingPlace(10)
//        Assert.assertEquals(result, correctResidingPlaceId)
//    }
//
//    @Test
//    fun testUpdateResidingPlaceFail() {
//        val errorResidingPlaceId = -1
//        val errorLocation = null
//        val errorResidingPlace = null
//
//        @MockK
//        val locationRepository = mockk<LocationRepository>()
//        @MockK
//        val residingPlaceRepository = mockk<ResidingPlaceRepository>()
//
//        every { residingPlaceRepository.getResidingPlaceById(10) } returns errorResidingPlace
//        every { locationRepository.getLocationById(5) } returns errorLocation
//        every { residingPlaceRepository.updateResidingPlace(10) } returns errorResidingPlaceId
//
//        val service = ResidingPlaceService(residingPlaceRepository, locationRepository)
//
//        val result = service.updateResidingPlace(10)
//        Assert.assertEquals(result, errorResidingPlaceId)
//    }
//
//    @Test
//    fun testDeleteResidingPlaceSuccess() {
//        val correctResidingPlaceId = 1
//        val correctResidingPlace = ResidingPlace()
//
//        @MockK
//        val locationRepository = mockk<LocationRepository>()
//        @MockK
//        val residingPlaceRepository = mockk<ResidingPlaceRepository>()
//
//        every { residingPlaceRepository.getResidingPlaceById(10) } returns correctResidingPlace
//        every { residingPlaceRepository.deleteResidingPlace(10) } returns correctResidingPlaceId
//
//        val service = ResidingPlaceService(residingPlaceRepository, locationRepository)
//
//        val result = service.deleteResidingPlace(10)
//        Assert.assertEquals(result, correctResidingPlaceId)
//    }
//
//    @Test
//    fun testDeleteResidingPlaceFail() {
//        val incorrectResidingPlaceId = -1
//        val incorrectResidingPlace = null
//
//        @MockK
//        val locationRepository = mockk<LocationRepository>()
//        @MockK
//        val residingPlaceRepository = mockk<ResidingPlaceRepository>()
//
//        every { residingPlaceRepository.getResidingPlaceById(10) } returns incorrectResidingPlace
//        every { residingPlaceRepository.deleteResidingPlace(10) } returns incorrectResidingPlaceId
//
//        val service = ResidingPlaceService(residingPlaceRepository, locationRepository)
//
//        val result = service.deleteResidingPlace(10)
//        Assert.assertEquals(result, incorrectResidingPlaceId)
//    }
//
//    @Test
//    fun testGetResidingPlacesSuccess() {
//        val correctResidingPlacesList = listOf<ResidingPlace>()
//
//        @MockK
//        val locationRepository = mockk<LocationRepository>()
//        @MockK
//        val residingPlaceRepository = mockk<ResidingPlaceRepository>()
//
//        every { residingPlaceRepository.getResidingPlaces() } returns correctResidingPlacesList
//
//        val service = ResidingPlaceService(residingPlaceRepository, locationRepository)
//
//        val result = service.getResidingPlaces()
//        Assert.assertEquals(result, correctResidingPlacesList)
//    }
//
//    @Test
//    fun testGetResidingPlaceByIdSuccess() {
//        val correctResidingPlace = ResidingPlace()
//
//        @MockK
//        val locationRepository = mockk<LocationRepository>()
//        @MockK
//        val residingPlaceRepository = mockk<ResidingPlaceRepository>()
//
//        every { residingPlaceRepository.getResidingPlaceById(10) } returns correctResidingPlace
//
//        val service = ResidingPlaceService(residingPlaceRepository, locationRepository)
//
//        val result = service.getResidingPlaceById(10)
//        Assert.assertEquals(result, correctResidingPlace)
//    }
//
//    @Test
//    fun testGetResidingPlaceByIdFail() {
//        val incorrectResidingPlace = null
//
//        @MockK
//        val locationRepository = mockk<LocationRepository>()
//        @MockK
//        val residingPlaceRepository = mockk<ResidingPlaceRepository>()
//
//        every { residingPlaceRepository.getResidingPlaceById(10) } returns incorrectResidingPlace
//
//        val service = ResidingPlaceService(residingPlaceRepository, locationRepository)
//
//        val result = service.getResidingPlaceById(10)
//        Assert.assertEquals(result, incorrectResidingPlace)
//    }
//}