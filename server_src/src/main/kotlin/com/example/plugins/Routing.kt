package com.example.plugins

import io.ktor.server.application.*
import io.ktor.server.routing.*
import com.example.route.route.*
import io.ktor.server.auth.*
import io.ktor.server.http.content.*


fun Application.configureRouting() {
    configureAddressesRouting()
    configureBookingsRouting()
    configureHistoryRouting()
    configureOffersRouting()
    configurePaymentsInfoRouting()
    configurePaymentsRouting()
    configureResidingPlacesCharacteristicsRouting()
    configureResidingPlacesRouting()
    configureTourOperatorsRouting()
    configureToursRouting()
    configureUsersRouting()

    configureStartRouting()
}

private fun Application.configureStartRouting() {
    routing {
        staticResources("/static", "static")
        staticResources("/login/static", "static")
        staticResources("/offers/static", "static")
        staticResources("/bookings/static", "static")
        staticResources("/tours/static", "static")
        staticResources("/addresses/static", "static")
        mainPage()
    }
}

private fun Application.configureAddressesRouting() {
    routing {
        authenticate(AUTH_BASIC) {
            insertAddress()
            getAddress()
            updateAddress()
            deleteAddress()
        }
    }
}

private fun Application.configureBookingsRouting() {
    routing {
        authenticate(AUTH_BASIC) {
            insertBooking()
            getBooking()
            updateBooking()
            deleteBooking()
        }
    }
}

private fun Application.configureHistoryRouting() {
    routing {
        authenticate(AUTH_BASIC) {
            insertHistory()
            getHistory()
            updateHistory()
            deleteHistory()
        }
    }
}

private fun Application.configureOffersRouting() {
    routing {
        authenticate(AUTH_BASIC) {
            offersMainPage()
            insertOffer()
            getOffer()
            getOffers()
            updateOffer()
            deleteOffer()
        }
    }
}

private fun Application.configurePaymentsInfoRouting() {
    routing {
        authenticate(AUTH_BASIC) {
            insertPaymentInfo()
            getPaymentInfo()
            updatePaymentInfo()
            deletePaymentInfo()
        }
    }
}

private fun Application.configurePaymentsRouting() {
    routing {
        authenticate(AUTH_BASIC) {
            insertPayment()
            getPayment()
            updatePayment()
            deletePayment()
        }
    }
}

private fun Application.configureResidingPlacesCharacteristicsRouting() {
    routing {
        authenticate(AUTH_BASIC) {
            insertResidingPlaceCharacteristics()
            getResidingPlaceCharacteristics()
            updateResidingPlaceCharacteristics()
            deleteResidingPlaceCharacteristics()
        }
    }
}

private fun Application.configureResidingPlacesRouting() {
    routing {
        authenticate(AUTH_BASIC) {
            insertResidingPlace()
            getResidingPlace()
            updateResidingPlace()
            deleteResidingPlace()
        }
    }
}

private fun Application.configureTourOperatorsRouting() {
    routing {
        authenticate(AUTH_BASIC) {
            insertTourOperator()
            getTourOperator()
            updateTourOperator()
            deleteTourOperator()
        }
    }
}

private fun Application.configureToursRouting() {
    routing {
        authenticate(AUTH_BASIC) {
            insertTour()
            getTour()
            updateTour()
            deleteTour()
        }
    }
}

private fun Application.configureUsersRouting() {
    routing {
        loginUser()
        loginUserForm()
        registerUserForm()
        authenticate(AUTH_BASIC) {
            insertUser()
            getUser()
            updateUser()
            deleteUser()
        }
    }
}