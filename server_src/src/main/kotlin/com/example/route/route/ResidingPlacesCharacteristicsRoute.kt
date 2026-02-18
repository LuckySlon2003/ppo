package com.example.route.route

import io.ktor.server.routing.*
import org.koin.ktor.ext.inject
import com.example.domain.repository.IResidingPlacesCharacteristicsRepository
import com.example.exceptions.InsertFailedException
import com.example.route.mapper.*
import com.example.route.model.ResidingPlaceCharacteristicsRouteModel
import com.example.route.util.toUUID
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import com.example.route.util.logger


private const val RESIDINGPLACESCHARACTERISTICS = "residingPlacesCharacteristics"
private const val ID = "id"


fun Route.insertResidingPlaceCharacteristics() {
    val residingPlaceCharacteristicsRep by inject<IResidingPlacesCharacteristicsRepository>()
    post("/$RESIDINGPLACESCHARACTERISTICS") {
        val residingPlaceCharacteristics = call.receive<ResidingPlaceCharacteristicsRouteModel>()

        val id = try {
            residingPlaceCharacteristicsRep.insert(residingPlaceCharacteristics.toDomain())
        }
        catch (e: InsertFailedException) {
            call.respond(HttpStatusCode.BadRequest, e.message.toString())
            logger().error("Incorrect request body: ${e.message}")
            null
        }

        if (id != null) {
            val locationUrl = "/$RESIDINGPLACESCHARACTERISTICS/$id"
            call.response.headers.append(HttpHeaders.Location, locationUrl)
            call.respond(HttpStatusCode.Created)
            logger().info("Inserted RPC with ID: $id")
        }
    }
}

fun Route.getResidingPlaceCharacteristics() {
    val residingPlaceCharacteristicsRep by inject<IResidingPlacesCharacteristicsRepository>()
    get("/$RESIDINGPLACESCHARACTERISTICS/{$ID}") {
        val id = call.parameters[ID] ?: run {
            call.respond(HttpStatusCode.BadRequest)
            logger().error("GetRPC request error")
            return@get
        }

        val residingPlaceCharacteristics = residingPlaceCharacteristicsRep.read(id.toUUID()) ?: run {
            call.respond(HttpStatusCode.NotFound)
            logger().error("There is no RPC with such ID: $id")
            return@get
        }

        call.respond(HttpStatusCode.OK, residingPlaceCharacteristics.toRoute())
        logger().info("Get RPC with ID: $id")
    }
}

fun Route.updateResidingPlaceCharacteristics() {
    val residingPlaceCharacteristicsRep by inject<IResidingPlacesCharacteristicsRepository>()
    put("/$RESIDINGPLACESCHARACTERISTICS/{$ID}") {
        val residingPlaceCharacteristics = call.receive<ResidingPlaceCharacteristicsRouteModel>()
        val id = residingPlaceCharacteristics.id ?: run {
            call.respond(HttpStatusCode.BadRequest)
            logger().error("UpdateRPC request error")
            return@put
        }

        residingPlaceCharacteristicsRep.update(id, residingPlaceCharacteristics.toDomain())
        call.respond(HttpStatusCode.OK)
        logger().info("Updated RPC with ID: $id")
    }
}

fun Route.deleteResidingPlaceCharacteristics() {
    val residingPlaceCharacteristicsRep by inject<IResidingPlacesCharacteristicsRepository>()
    delete("/$RESIDINGPLACESCHARACTERISTICS/{$ID}") {
        val id = call.parameters[ID] ?: run {
            call.respond(HttpStatusCode.BadRequest)
            logger().error("DeleteRPC request error")
            return@delete
        }

        residingPlaceCharacteristicsRep.delete(id.toUUID())
        call.respond(HttpStatusCode.NoContent)
        logger().info("Deleted RPC with ID: $id")
    }
}