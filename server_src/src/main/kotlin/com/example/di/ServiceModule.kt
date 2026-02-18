package com.example.di

import com.example.data.datasource.local.service.*
import com.example.datasource.local.dao.UsersDao
import com.example.datasource.local.service.*
import org.koin.dsl.module


val serviceModule = module {
    factory<IAddressesDaoService> { AddressesDaoService(get()) }
    factory<IBookingsDaoService> { BookingsDaoService(get(), get(), get()) }
    factory<IHistoryDaoService> { HistoryDaoService(get(), get()) }
    factory<IOffersDaoService> { OffersDaoService(get(), get()) }
    factory<IPaymentsDaoService> { PaymentsDaoService(get()) }
    factory<IResidingPlacesCharacteristicsDaoService> { ResidingPlacesCharacteristicsDaoService(get(), get(), get()) }
    factory<IResidingPlacesDaoService> { ResidingPlacesDaoService(get(), get()) }
    factory<ITourOperatorsDaoService> { TourOperatorsDaoService(get(), get()) }
    factory<IToursDaoService> { ToursDaoService(get(), get()) }
    factory<IUsersDaoService> { UsersDaoService(get()) }
}