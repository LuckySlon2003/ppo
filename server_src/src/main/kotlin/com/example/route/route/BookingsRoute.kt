package com.example.route.route

import io.ktor.server.routing.*
import org.koin.ktor.ext.inject
import com.example.domain.repository.IBookingsRepository
import com.example.exceptions.InsertFailedException
import com.example.route.mapper.*
import com.example.route.model.BookingRouteModel
import com.example.route.util.toUUID
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import com.example.route.util.logger
import io.ktor.server.thymeleaf.*


private const val BOOKINGS = "bookings"
private const val ID = "id"


fun Route.insertBooking() {
    val bookingRep by inject<IBookingsRepository>()
    post("/$BOOKINGS") {
        val booking = call.receive<BookingRouteModel>()

        val id = try {
            bookingRep.insert(booking.toDomain())
        }
        catch (e: InsertFailedException) {
            call.respond(HttpStatusCode.BadRequest, e.message.toString())
            logger().error("Incorrect request body: ${e.message}")
            null
        }

        if (id != null) {
            val locationUrl = "/$BOOKINGS/$id"
            call.response.headers.append(HttpHeaders.Location, locationUrl)
            call.respond(HttpStatusCode.Created)
            logger().info("Inserted booking with ID: $id")
        }
    }
}

fun Route.getBooking() {
    val bookingRep by inject<IBookingsRepository>()
    get("/$BOOKINGS/{$ID}") {
        val id = call.parameters[ID] ?: run {
            call.respond(HttpStatusCode.BadRequest)
            logger().error("GetBooking request error")
            return@get
        }

        val booking = bookingRep.read(id.toUUID()) ?: run {
            call.respond(HttpStatusCode.NotFound)
            logger().error("There is no booking with such ID: $id")
            return@get
        }

        call.respond(ThymeleafContent("bookingInfo", mapOf("booking" to booking)))
//        call.respond(HttpStatusCode.OK, booking.toRoute())
        logger().info("Get booking with ID: $id")
    }
}

fun Route.updateBooking() {
    val bookingRep by inject<IBookingsRepository>()
    put("/$BOOKINGS/{$ID}") {
        val booking = call.receive<BookingRouteModel>()
        val id = booking.id ?: run {
            logger().error("UpdateBooking request error")
            call.respond(HttpStatusCode.BadRequest)
            return@put
        }

        bookingRep.update(id, booking.toDomain())
        call.respond(HttpStatusCode.OK)
        logger().info("Updated booking with ID: $id")
    }
}

fun Route.deleteBooking() {
    val bookingRep by inject<IBookingsRepository>()
    delete("/$BOOKINGS/{$ID}") {
        val id = call.parameters[ID] ?: run {
            call.respond(HttpStatusCode.BadRequest)
            logger().error("DeleteBooking request error")
            return@delete
        }

        bookingRep.delete(id.toUUID())
        call.respond(HttpStatusCode.NoContent)
        logger().info("Deleted booking with ID: $id")
    }
}