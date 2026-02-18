package com.example.route.route

import io.ktor.server.routing.*
import org.koin.ktor.ext.inject
import com.example.domain.repository.IToursRepository
import com.example.exceptions.InsertFailedException
import com.example.route.mapper.*
import com.example.route.model.TourRouteModel
import com.example.route.util.toUUID
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import com.example.route.util.logger


private const val TOURS = "tours"
private const val ID = "id"


fun Route.insertTour() {
    val tourRep by inject<IToursRepository>()
    post("/$TOURS") {
        val tour = call.receive<TourRouteModel>()

        val id = try {
            tourRep.insert(tour.toDomain())
        }
        catch (e: InsertFailedException) {
            call.respond(HttpStatusCode.BadRequest, e.message.toString())
            logger().error("Incorrect request body: ${e.message}")
            null
        }

        if (id != null) {
            val locationUrl = "/$TOURS/$id"
            call.response.headers.append(HttpHeaders.Location, locationUrl)
            call.respond(HttpStatusCode.Created)
            logger().info("Inserted tour operator with ID: $id")
        }
    }
}

fun Route.getTour() {
    val tourRep by inject<IToursRepository>()
    get("/$TOURS/{$ID}") {
        val id = call.parameters[ID] ?: run {
            call.respond(HttpStatusCode.BadRequest)
            logger().error("GetTour request error")
            return@get
        }

        val tour = tourRep.read(id.toUUID()) ?: run {
            call.respond(HttpStatusCode.NotFound)
            logger().error("There is no tour with such ID: $id")
            return@get
        }

        call.respond(HttpStatusCode.OK, tour.toRoute())
        logger().info("Get tour operator with ID: $id")
    }
}

fun Route.updateTour() {
    val tourRep by inject<IToursRepository>()
    put("/$TOURS/{$ID}") {
        val tour = call.receive<TourRouteModel>()
        val id = tour.id ?: run {
            call.respond(HttpStatusCode.BadRequest)
            logger().error("UpdateTour request error")
            return@put
        }

        tourRep.update(id, tour.toDomain())
        call.respond(HttpStatusCode.OK)
        logger().info("Updated tour operator with ID: $id")
    }
}

fun Route.deleteTour() {
    val tourRep by inject<IToursRepository>()
    delete("/$TOURS/{$ID}") {
        val id = call.parameters[ID] ?: run {
            call.respond(HttpStatusCode.BadRequest)
            logger().error("DeleteTour request error")
            return@delete
        }

        tourRep.delete(id.toUUID())
        call.respond(HttpStatusCode.NoContent)
        logger().info("Deleted tour operator with ID: $id")
    }
}