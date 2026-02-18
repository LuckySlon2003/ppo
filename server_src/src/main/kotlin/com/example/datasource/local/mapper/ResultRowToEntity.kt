package com.example.datasource.local.mapper

import com.example.datasource.local.entity.*
import com.example.datasource.local.table.*
import org.jetbrains.exposed.sql.ResultRow

fun ResultRow.toAddressEntity(): AddressEntity = AddressEntity(
    id = this@toAddressEntity[AddressesTable.id].value,
    country = this@toAddressEntity[AddressesTable.country],
    locality = this[AddressesTable.locality],
    street = this@toAddressEntity[AddressesTable.street],
    houseNumber = this@toAddressEntity[AddressesTable.houseNumber],
)

fun ResultRow.toBookingEntity(): BookingEntity = BookingEntity(
    id = this@toBookingEntity[BookingsTable.id].value,
    userId = this@toBookingEntity[BookingsTable.userId].value,
    offerId = this@toBookingEntity[BookingsTable.offerId].value,
    paymentId = this@toBookingEntity[BookingsTable.paymentId].value,
    status = this@toBookingEntity[BookingsTable.status],
    dateCreated = this@toBookingEntity[BookingsTable.dateCreated],
)

fun ResultRow.toHistoryEntity(): HistoryEntity = HistoryEntity(
    id = this@toHistoryEntity[HistoryTable.id].value,
    userId = this@toHistoryEntity[HistoryTable.userId].value,
    description = this@toHistoryEntity[HistoryTable.description],
    departureDate = this@toHistoryEntity[HistoryTable.departureDate],
    returnDate = this@toHistoryEntity[HistoryTable.returnDate],
)

fun ResultRow.toPaymentEntity(): PaymentEntity = PaymentEntity(
    id = this@toPaymentEntity[PaymentsTable.id].value,
    status = this@toPaymentEntity[PaymentsTable.status],
    price = this@toPaymentEntity[PaymentsTable.price],
)

fun ResultRow.toPaymentInfoEntity(): PaymentInfoEntity = PaymentInfoEntity(
    id = this@toPaymentInfoEntity[PaymentsTable.id].value,
    userId = this@toPaymentInfoEntity[PaymentsInfoTable.userId].value,
    cardNumber = this@toPaymentInfoEntity[PaymentsInfoTable.cardNumber],
    cardHolderName = this@toPaymentInfoEntity[PaymentsInfoTable.cardHolderName],
    expirationDate = this@toPaymentInfoEntity[PaymentsInfoTable.expirationDate],
    cvvCode = this@toPaymentInfoEntity[PaymentsInfoTable.cvvCode],
)

fun ResultRow.toResidingPlaceCharacteristicsEntity(): ResidingPlaceCharacteristicsEntity =
    ResidingPlaceCharacteristicsEntity(
        id = this@toResidingPlaceCharacteristicsEntity[ResidingPlacesCharacteristicsTable.id].value,
        checkInDate = this@toResidingPlaceCharacteristicsEntity[ResidingPlacesCharacteristicsTable.checkInDate],
        checkOutDate = this@toResidingPlaceCharacteristicsEntity[ResidingPlacesCharacteristicsTable.checkOutDate],
        roomCategory = this@toResidingPlaceCharacteristicsEntity[ResidingPlacesCharacteristicsTable.roomCategory],
        mealsType = this@toResidingPlaceCharacteristicsEntity[ResidingPlacesCharacteristicsTable.mealsType],
        conveniences = this@toResidingPlaceCharacteristicsEntity[ResidingPlacesCharacteristicsTable.conveniences],
        residingPlaceId = this@toResidingPlaceCharacteristicsEntity[ResidingPlacesCharacteristicsTable.residingPlaceId].value,
        offerId = this@toResidingPlaceCharacteristicsEntity[ResidingPlacesCharacteristicsTable.offerId].value,
    )

fun ResultRow.toResidingPlaceEntity(): ResidingPlaceEntity = ResidingPlaceEntity(
    id = this@toResidingPlaceEntity[ResidingPlacesTable.id].value,
    name = this@toResidingPlaceEntity[ResidingPlacesTable.name],
    description = this@toResidingPlaceEntity[ResidingPlacesTable.description],
    addressId = this@toResidingPlaceEntity[ResidingPlacesTable.addressId].value,
    rating = this@toResidingPlaceEntity[ResidingPlacesTable.rating],
)

fun ResultRow.toOfferEntity(): OfferEntity = OfferEntity(
    id = this@toOfferEntity[OffersTable.id].value,
    departureDate = this@toOfferEntity[OffersTable.departureDate],
    returnDate = this@toOfferEntity[OffersTable.returnDate],
    nightsCount = this@toOfferEntity[OffersTable.nightsCount],
    touristsCount = this@toOfferEntity[OffersTable.touristsCount],
    price = this@toOfferEntity[OffersTable.price],
    tourId = this@toOfferEntity[OffersTable.tourId].value,
)

fun ResultRow.toTourEntity(): TourEntity = TourEntity(
    id = this@toTourEntity[ToursTable.id].value,
    tourOperatorId = this@toTourEntity[ToursTable.tourOperatorId].value,
    description = this@toTourEntity[ToursTable.description],
)

fun ResultRow.toTourOperatorEntity(): TourOperatorEntity = TourOperatorEntity(
    id = this@toTourOperatorEntity[TourOperatorsTable.id].value,
    name = this@toTourOperatorEntity[TourOperatorsTable.name],
    email = this@toTourOperatorEntity[TourOperatorsTable.email],
    phone = this@toTourOperatorEntity[TourOperatorsTable.phone],
    addressId = this@toTourOperatorEntity[TourOperatorsTable.addressId].value,
    profilePicture = this@toTourOperatorEntity[TourOperatorsTable.profilePicture],
    rating = this@toTourOperatorEntity[TourOperatorsTable.rating],
)

fun ResultRow.toTourResidingPlaceEntity(): TourResidingPlaceEntity = TourResidingPlaceEntity(
    id = this@toTourResidingPlaceEntity[ToursResidingPlacesTable.id].value,
    tourId = this@toTourResidingPlaceEntity[ToursResidingPlacesTable.tourId].value,
    residingPlaceId = this@toTourResidingPlaceEntity[ToursResidingPlacesTable.residingPlaceId].value,
)

fun ResultRow.toUserEntity(): UserEntity = UserEntity (
    id = this[UsersTable.id].value,
    name = this[UsersTable.name],
    surname = this[UsersTable.surname],
    email = this[UsersTable.email],
    phone = this[UsersTable.phone],
    password = this[UsersTable.password],
    profilePicture = this[UsersTable.profilePicture],
)
