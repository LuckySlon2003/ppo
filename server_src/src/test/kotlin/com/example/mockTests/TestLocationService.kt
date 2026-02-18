//package com.example.mockTests
//
//import com.example.domain.model.ResidingPlace
//import com.example.datasource.local.service.LocationService
//import com.example.domain.repository.ResidingPlaceRepository
//import com.example.domain.repository.LocationRepository
//import io.mockk.mockk
//import io.mockk.every
//import io.mockk.impl.annotations.MockK
//
//import org.junit.Assert
//import org.junit.Test
//
//class TestLocationService {
//    @Test
//    fun testAddLocationSuccess() {
//        val correctLocationId = 1
//
//        @MockK
//        val locationRepository = mockk<LocationRepository>()
//        @MockK
//        val tourRepository = mockk<ResidingPlaceRepository>()
//
//        every { locationRepository.createLocation("Turkey") } returns correctLocationId
//
//        val service = LocationService(locationRepository, tourRepository)
//
//        val result = service.addLocation("Turkey")
//        Assert.assertEquals(result, correctLocationId)
//    }
//
//    @Test
//    fun testAddLocationFail() {
//        val errorLocationId = 1
//
//        @MockK
//        val locationRepository = mockk<LocationRepository>()
//        @MockK
//        val tourRepository = mockk<ResidingPlaceRepository>()
//
//        every { locationRepository.createLocation("Turkey") } returns errorLocationId
//
//        val service = LocationService(locationRepository, tourRepository)
//
//        val result = service.addLocation("Turkey")
//        Assert.assertEquals(result, errorLocationId)
//    }
//
//    @Test
//    fun testUpdateLocationSuccess() {
//        val correctLocationId = 1
//        val correctLocation = Location()
//
//        @MockK
//        val tourRepository = mockk<ResidingPlaceRepository>()
//        @MockK
//        val locationRepository = mockk<LocationRepository>()
//
//        every { locationRepository.getLocationById(10) } returns correctLocation
//        every { locationRepository.updateLocation(10) } returns correctLocationId
//
//        val service = LocationService(locationRepository, tourRepository)
//
//        val result = service.updateLocation(10)
//        Assert.assertEquals(result, correctLocationId)
//    }
//
//    @Test
//    fun testUpdateLocationFail() {
//        val errorLocationId = -1
//        val errorLocation = null
//
//        @MockK
//        val tourRepository = mockk<ResidingPlaceRepository>()
//        @MockK
//        val locationRepository = mockk<LocationRepository>()
//
//        every { locationRepository.getLocationById(10) } returns errorLocation
//        every { locationRepository.updateLocation(10) } returns errorLocationId
//
//        val service = LocationService(locationRepository, tourRepository)
//
//        val result = service.updateLocation(10)
//        Assert.assertEquals(result, errorLocationId)
//    }
//
//    @Test
//    fun testDeleteLocationSuccess() {
//        val correctLocationId = 1
//        val correctLocation = Location()
//
//        @MockK
//        val tourRepository = mockk<ResidingPlaceRepository>()
//        @MockK
//        val locationRepository = mockk<LocationRepository>()
//
//        every { locationRepository.getLocationById(10) } returns correctLocation
//        every { locationRepository.deleteLocation(10) } returns correctLocationId
//
//        val service = LocationService(locationRepository, tourRepository)
//
//        val result = service.deleteLocation(10)
//        Assert.assertEquals(result, correctLocationId)
//    }
//
//    @Test
//    fun testDeleteLocationFail() {
//        val incorrectLocationId = -1
//        val incorrectLocation = null
//
//        @MockK
//        val tourRepository = mockk<ResidingPlaceRepository>()
//        @MockK
//        val locationRepository = mockk<LocationRepository>()
//
//        every { locationRepository.getLocationById(10) } returns incorrectLocation
//        every { locationRepository.deleteLocation(10) } returns incorrectLocationId
//
//        val service = LocationService(locationRepository, tourRepository)
//
//        val result = service.deleteLocation(10)
//        Assert.assertEquals(result, incorrectLocationId)
//    }
//
//    @Test
//    fun testGetLocationsSuccess() {
//        val correctLocationsList = listOf<Location>()
//
//        @MockK
//        val tourRepository = mockk<ResidingPlaceRepository>()
//        @MockK
//        val locationRepository = mockk<LocationRepository>()
//
//        every { locationRepository.getLocations() } returns correctLocationsList
//
//        val service = LocationService(locationRepository, tourRepository)
//
//        val result = service.getLocations()
//        Assert.assertEquals(result, correctLocationsList)
//    }
//
//    @Test
//    fun testGetLocationByIdSuccess() {
//        val correctLocation = Location()
//
//        @MockK
//        val tourRepository = mockk<ResidingPlaceRepository>()
//        @MockK
//        val locationRepository = mockk<LocationRepository>()
//
//        every { locationRepository.getLocationById(10) } returns correctLocation
//
//        val service = LocationService(locationRepository, tourRepository)
//
//        val result = service.getLocationById(10)
//        Assert.assertEquals(result, correctLocation)
//    }
//
//    @Test
//    fun testGetLocationByIdFail() {
//        val incorrectLocation = null
//
//        @MockK
//        val tourRepository = mockk<ResidingPlaceRepository>()
//        @MockK
//        val locationRepository = mockk<LocationRepository>()
//
//        every { locationRepository.getLocationById(10) } returns incorrectLocation
//
//        val service = LocationService(locationRepository, tourRepository)
//
//        val result = service.getLocationById(10)
//        Assert.assertEquals(result, incorrectLocation)
//    }
//
//    @Test
//    fun testGetResidingPlacesByOperatorIdSuccess() {
//        val correctLocationResidingPlaces = listOf<ResidingPlace>()
//
//        @MockK
//        val tourRepository = mockk<ResidingPlaceRepository>()
//        @MockK
//        val locationRepository = mockk<LocationRepository>()
//
//        every { tourRepository.getResidingPlaces() } returns correctLocationResidingPlaces
//
//        val service = LocationService(locationRepository, tourRepository)
//
//        val result = service.getResidingPlacesByLocationId(10)
//        Assert.assertEquals(result, correctLocationResidingPlaces)
//    }
//}