package com.example.route.mapper

import com.example.route.model.*
import com.example.domain.model.*


fun Address.toRoute(): AddressRouteModel = AddressRouteModel(
    id = id,
    country = country,
    locality = locality,
    street = street,
    houseNumber = houseNumber
)

fun Booking.toRoute(): BookingRouteModel = BookingRouteModel(
    id = id,
    userId = userId,
    offerId = offerId,
    paymentId = paymentId,
    status = status,
    dateCreated = dateCreated.toString()
)

fun History.toRoute(): HistoryRouteModel = HistoryRouteModel(
    id = id,
    userId = userId,
    description = description,
    departureDate = departureDate.toString(),
    returnDate = returnDate.toString()
)

fun Offer.toRoute(): OfferRouteModel = OfferRouteModel(
    id = id,
    departureDate = departureDate.toString(),
    returnDate = returnDate.toString(),
    nightsCount = nightsCount,
    touristsCount = touristsCount,
    price = price,
    tourId = tourId
)

fun Payment.toRoute(): PaymentRouteModel = PaymentRouteModel(
    id = id,
    status = status,
    price = price
)

fun PaymentInfo.toRoute(): PaymentInfoRouteModel = PaymentInfoRouteModel(
    id = id,
    cardNumber = cardNumber,
    expirationDate = expirationDate.toString(),
    cardHolderName = cardHolderName,
    cvvCode = cvvCode,
    userId = userId
)

fun ResidingPlace.toRoute(): ResidingPlaceRouteModel = ResidingPlaceRouteModel(
    id = id,
    name = name,
    description = description,
    addressId = addressId,
    rating = rating
)

fun ResidingPlaceCharacteristics.toRoute(): ResidingPlaceCharacteristicsRouteModel = ResidingPlaceCharacteristicsRouteModel(
    id = id,
    checkInDate = checkInDate.toString(),
    checkOutDate = checkOutDate.toString(),
    roomCategory = roomCategory,
    mealsType = mealsType,
    conveniences = conveniences,
    residingPlaceId = residingPlaceId,
    offerId = offerId
)

fun Tour.toRoute(): TourRouteModel = TourRouteModel(
    id = id,
    description = description,
    tourOperatorId = tourOperatorId
)

fun TourOperator.toRoute(): TourOperatorRouteModel = TourOperatorRouteModel(
    id = id,
    name = name,
    email = email,
    phone = phone,
    addressId = addressId,
    profilePicture = profilePicture,
    rating = rating
)

fun User.toRoute(): UserRouteModel = UserRouteModel(
    id = id,
    name = name,
    surname = surname,
    email = email,
    phone = phone,
    password = password,
    profilePicture = profilePicture
)
