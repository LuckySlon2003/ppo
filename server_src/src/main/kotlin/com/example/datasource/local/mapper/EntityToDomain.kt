package com.example.datasource.local.mapper

import com.example.datasource.local.entity.*
import com.example.domain.model.*

fun AddressEntity.toDomain(): Address = Address(
    id = id,
    country = country,
    locality = locality,
    street = street,
    houseNumber = houseNumber,
)

fun BookingEntity.toDomain(): Booking = Booking(
    id = id,
    userId = userId,
    offerId = offerId,
    paymentId = paymentId,
    status = status,
    dateCreated = dateCreated,
)

fun HistoryEntity.toDomain(): History = History(
    id = id,
    userId = userId,
    description = description,
    departureDate = departureDate,
    returnDate = returnDate,
)

fun OfferEntity.toDomain(): Offer = Offer(
    id = id,
    departureDate = departureDate,
    returnDate = returnDate,
    nightsCount = nightsCount,
    touristsCount = touristsCount,
    price = price,
    tourId = tourId,
)

fun PaymentEntity.toDomain(): Payment = Payment(
    id = id,
    status = status,
    price = price,
)

fun PaymentInfoEntity.toDomain(): PaymentInfo = PaymentInfo(
    id = id,
    userId = userId,
    cardNumber = cardNumber,
    expirationDate = expirationDate,
    cardHolderName = cardHolderName,
    cvvCode = cvvCode,
)

fun ResidingPlaceEntity.toDomain(): ResidingPlace = ResidingPlace(
    id = id,
    name = name,
    description = description,
    addressId = addressId,
    rating = rating,
)

fun ResidingPlaceCharacteristicsEntity.toDomain(): ResidingPlaceCharacteristics = ResidingPlaceCharacteristics(
        id = id,
        checkInDate = checkInDate,
        checkOutDate = checkOutDate,
        roomCategory = roomCategory,
        mealsType = mealsType,
        conveniences = conveniences,
        residingPlaceId = residingPlaceId,
        offerId = offerId,
    )

fun TourEntity.toDomain(): Tour = Tour(
    id = id,
    description = description,
    tourOperatorId = tourOperatorId,
)

fun TourOperatorEntity.toDomain(): TourOperator = TourOperator(
    id = id,
    name = name,
    email = email,
    phone = phone,
    addressId = addressId,
    profilePicture = profilePicture,
    rating = rating,
)

fun TourResidingPlaceEntity.toDomain(): TourResidingPlace = TourResidingPlace(
    id = id,
    tourId = tourId,
    residingPlaceId = residingPlaceId,
)

fun UserEntity.toDomain(): User = User(
    id = id,
    name = name,
    surname = surname,
    email = email,
    phone = phone,
    password = password,
    profilePicture = profilePicture,
)