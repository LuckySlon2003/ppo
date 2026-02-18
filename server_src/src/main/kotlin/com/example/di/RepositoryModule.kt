package com.example.di

import com.example.data.repository.*
import com.example.domain.repository.*
import org.koin.dsl.module

val repositoryModule = module {
    factory<IAddressesRepository> { AddressesRepository(get()) }
    factory<IBookingsRepository> { BookingsRepository(get()) }
    factory<IHistoryRepository> { HistoryRepository(get()) }
    factory<IOffersRepository> { OffersRepository(get()) }
    factory<IPaymentsRepository> { PaymentsRepository(get()) }
    factory<IResidingPlacesCharacteristicsRepository> { ResidingPlacesCharacteristicsRepository(get()) }
    factory<IResidingPlacesRepository> { ResidingPlacesRepository(get()) }
    factory<ITourOperatorsRepository> { TourOperatorsRepository(get()) }
    factory<IToursRepository> { ToursRepository(get()) }
    factory<IUsersRepository> { UsersRepository(get()) }
}