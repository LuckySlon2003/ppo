package com.example.di

import com.example.datasource.local.dao.*
import org.koin.dsl.module

val daoModule = module {
    factory<AddressesDao> { object : AddressesDao() {} }
    factory<BookingsDao> { object : BookingsDao() {} }
    factory<HistoryDao> { object : HistoryDao() {} }
    factory<OffersDao> { object : OffersDao() {} }
    factory<PaymentsDao> { object : PaymentsDao() {} }
    factory<PaymentsInfoDao> { object : PaymentsInfoDao() {} }
    factory<ResidingPlacesCharacteristicsDao> { object : ResidingPlacesCharacteristicsDao() {} }
    factory<ResidingPlacesDao> { object : ResidingPlacesDao() {} }
    factory<TourOperatorsDao> { object : TourOperatorsDao() {} }
    factory<ToursDao> { object : ToursDao() {} }
    factory<ToursResidingPlacesDao> { object : ToursResidingPlacesDao() {} }
    factory<UsersDao> { object : UsersDao() {} }
}