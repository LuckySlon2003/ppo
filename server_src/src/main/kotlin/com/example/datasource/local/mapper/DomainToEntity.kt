package com.example.datasource.local.mapper

import com.example.datasource.local.entity.*
import com.example.domain.model.*

fun Address.toEntity(): AddressEntity = AddressEntity(
    country = country,
    locality = locality,
    street = street,
    houseNumber = houseNumber,
)

fun Booking.toEntity(): BookingEntity = BookingEntity(
    userId = userId,
    offerId = offerId,
    paymentId = paymentId,
    status = status,
    dateCreated = dateCreated,
)

fun History.toEntity(): HistoryEntity = HistoryEntity(
    userId = userId,
    description = description,
    departureDate = departureDate,
    returnDate = returnDate,
)

fun Offer.toEntity(): OfferEntity = OfferEntity(
    departureDate = departureDate,
    returnDate = returnDate,
    nightsCount = nightsCount,
    touristsCount = touristsCount,
    price = price,
    tourId = tourId,
)

fun Payment.toEntity(): PaymentEntity = PaymentEntity(
    status = status,
    price = price,
)

fun PaymentInfo.toEntity(): PaymentInfoEntity = PaymentInfoEntity(
    cardNumber = cardNumber,
    expirationDate = expirationDate,
    cardHolderName = cardHolderName,
    cvvCode = cvvCode,
    userId = userId,
)

fun ResidingPlace.toEntity(): ResidingPlaceEntity = ResidingPlaceEntity(
    name = name,
    description = description,
    addressId = addressId,
    rating = rating,
)

fun ResidingPlaceCharacteristics.toEntity(): ResidingPlaceCharacteristicsEntity =
    ResidingPlaceCharacteristicsEntity(
        checkInDate = checkInDate,
        checkOutDate = checkOutDate,
        roomCategory = roomCategory,
        mealsType = mealsType,
        conveniences = conveniences,
        residingPlaceId = residingPlaceId,
        offerId = residingPlaceId,
    )

fun Tour.toEntity(): TourEntity = TourEntity(
    description = description,
    tourOperatorId = tourOperatorId,
)

fun TourOperator.toEntity(): TourOperatorEntity = TourOperatorEntity(
    name = name,
    email = email,
    phone = phone,
    addressId = addressId,
    rating = rating,
    profilePicture = profilePicture,
)

fun TourResidingPlace.toEntity(): TourResidingPlaceEntity = TourResidingPlaceEntity(
    tourId = tourId,
    residingPlaceId = residingPlaceId,
)

fun User.toEntity(): UserEntity = UserEntity (
    name = name,
    surname = surname,
    email = email,
    phone = phone,
    password = password,
    profilePicture = profilePicture,
)