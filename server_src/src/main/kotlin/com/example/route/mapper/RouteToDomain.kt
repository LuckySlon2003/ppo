package com.example.route.mapper

import com.example.route.model.*
import com.example.domain.model.*
import kotlinx.datetime.LocalDate


fun AddressRouteModel.toDomain(): Address = Address(
    id = id,
    country = country,
    locality = locality,
    street = street,
    houseNumber = houseNumber
)

fun BookingRouteModel.toDomain(): Booking = Booking(
    id = id,
    userId = userId,
    offerId = offerId,
    paymentId = paymentId,
    status = status,
    dateCreated = LocalDate.parse(dateCreated)
)

fun HistoryRouteModel.toDomain(): History = History(
    id = id,
    userId = userId,
    description = description,
    departureDate = LocalDate.parse(departureDate),
    returnDate = LocalDate.parse(returnDate)
)

fun OfferRouteModel.toDomain(): Offer = Offer(
    id = id,
    departureDate = LocalDate.parse(departureDate),
    returnDate = LocalDate.parse(returnDate),
    nightsCount = nightsCount,
    touristsCount = touristsCount,
    price = price,
    tourId = tourId
)

fun PaymentRouteModel.toDomain(): Payment = Payment(
    id = id,
    status = status,
    price = price
)

fun PaymentInfoRouteModel.toDomain(): PaymentInfo = PaymentInfo(
    id = id,
    cardNumber = cardNumber,
    expirationDate = LocalDate.parse(expirationDate),
    cardHolderName = cardHolderName,
    cvvCode = cvvCode,
    userId = userId
)

fun ResidingPlaceRouteModel.toDomain(): ResidingPlace = ResidingPlace(
    id = id,
    name = name,
    description = description,
    addressId = addressId,
    rating = rating
)

fun ResidingPlaceCharacteristicsRouteModel.toDomain(): ResidingPlaceCharacteristics = ResidingPlaceCharacteristics(
    id = id,
    checkInDate = LocalDate.parse(checkInDate),
    checkOutDate = LocalDate.parse(checkOutDate),
    roomCategory = roomCategory,
    mealsType = mealsType,
    conveniences = conveniences,
    residingPlaceId = residingPlaceId,
    offerId = offerId
)

fun TourRouteModel.toDomain(): Tour = Tour(
    id = id,
    description = description,
    tourOperatorId = tourOperatorId
)

fun TourOperatorRouteModel.toDomain(): TourOperator = TourOperator(
    id = id,
    name = name,
    email = email,
    phone = phone,
    addressId = addressId,
    profilePicture = profilePicture,
    rating = rating
)

fun UserRouteModel.toDomain(): User = User(
    id = id,
    name = name,
    surname = surname,
    email = email,
    phone = phone,
    password = password,
    profilePicture = profilePicture
)
