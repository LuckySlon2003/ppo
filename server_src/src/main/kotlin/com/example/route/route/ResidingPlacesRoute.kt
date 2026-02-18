package com.example.route.route

import io.ktor.server.routing.*
import org.koin.ktor.ext.inject
import com.example.domain.repository.IResidingPlacesRepository
import com.example.exceptions.InsertFailedException
import com.example.route.mapper.*
import com.example.route.model.ResidingPlaceRouteModel
import com.example.route.util.toUUID
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import com.example.route.util.logger


private const val RESIDINGPLACES = "residingPlaces"
private const val ID = "id"


fun Route.insertResidingPlace() {
    val residingPlaceRep by inject<IResidingPlacesRepository>()
    post("/$RESIDINGPLACES") {
        val residingPlace = call.receive<ResidingPlaceRouteModel>()

        val id = try {
            residingPlaceRep.insert(residingPlace.toDomain())
        }
        catch (e: InsertFailedException) {
            call.respond(HttpStatusCode.BadRequest, e.message.toString())
            logger().error("Incorrect request body: ${e.message}")
            null
        }

        if (id != null) {
            val locationUrl = "/$RESIDINGPLACES/$id"
            call.response.headers.append(HttpHeaders.Location, locationUrl)
            call.respond(HttpStatusCode.Created)
            logger().info("Inserted residing place with ID: $id")
        }
    }
}

fun Route.getResidingPlace() {
    val residingPlaceRep by inject<IResidingPlacesRepository>()
    get("/$RESIDINGPLACES/{$ID}") {
        val id = call.parameters[ID] ?: run {
            call.respond(HttpStatusCode.BadRequest)
            logger().error("GetResidingPlace request error")
            return@get
        }

        val residingPlace = residingPlaceRep.read(id.toUUID()) ?: run {
            call.respond(HttpStatusCode.NotFound)
            logger().error("There is no residing place with such ID: $id")
            return@get
        }

        call.respond(HttpStatusCode.OK, residingPlace.toRoute())
        logger().info("Get residing place with ID: $id")
    }
}

fun Route.updateResidingPlace() {
    val residingPlaceRep by inject<IResidingPlacesRepository>()
    put("/$RESIDINGPLACES/{$ID}") {
        val residingPlace = call.receive<ResidingPlaceRouteModel>()
        val id = residingPlace.id ?: run {
            call.respond(HttpStatusCode.BadRequest)
            logger().error("UpdateResidingPlace request error")
            return@put
        }

        residingPlaceRep.update(id, residingPlace.toDomain())
        call.respond(HttpStatusCode.OK)
        logger().info("Updated residing place with ID: $id")
    }
}

fun Route.deleteResidingPlace() {
    val residingPlaceRep by inject<IResidingPlacesRepository>()
    delete("/$RESIDINGPLACES/{$ID}") {
        val id = call.parameters[ID] ?: run {
            call.respond(HttpStatusCode.BadRequest)
            logger().error("DeleteResidingPlace request error")
            return@delete
        }

        residingPlaceRep.delete(id.toUUID())
        call.respond(HttpStatusCode.NoContent)
        logger().info("Deleted residing place with ID: $id")
    }
}