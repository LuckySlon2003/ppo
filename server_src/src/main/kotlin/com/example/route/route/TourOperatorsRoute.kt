package com.example.route.route

import io.ktor.server.routing.*
import org.koin.ktor.ext.inject
import com.example.domain.repository.ITourOperatorsRepository
import com.example.exceptions.InsertFailedException
import com.example.route.mapper.*
import com.example.route.model.TourOperatorRouteModel
import com.example.route.util.toUUID
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import com.example.route.util.logger


private const val TOUROPERATORS = "tourOperators"
private const val ID = "id"


fun Route.insertTourOperator() {
    val tourOperatorRep by inject<ITourOperatorsRepository>()
    post("/$TOUROPERATORS") {
        val tourOperator = call.receive<TourOperatorRouteModel>()

        val id = try {
            tourOperatorRep.insert(tourOperator.toDomain())
        }
        catch (e: InsertFailedException) {
            call.respond(HttpStatusCode.BadRequest, e.message.toString())
            logger().error("Incorrect request body: ${e.message}")
            null
        }

        if (id != null) {
            val locationUrl = "/$TOUROPERATORS/$id"
            call.response.headers.append(HttpHeaders.Location, locationUrl)
            call.respond(HttpStatusCode.Created)
            logger().info("Inserted tour operator with ID: $id")
        }
    }
}

fun Route.getTourOperator() {
    val tourOperatorRep by inject<ITourOperatorsRepository>()
    get("/$TOUROPERATORS/{$ID}") {
        val id = call.parameters[ID] ?: run {
            call.respond(HttpStatusCode.BadRequest)
            logger().error("GetTourOperator request error")
            return@get
        }

        val tourOperator = tourOperatorRep.read(id.toUUID()) ?: run {
            call.respond(HttpStatusCode.NotFound)
            logger().error("There is no tour operator with such ID: $id")
            return@get
        }

        call.respond(HttpStatusCode.OK, tourOperator.toRoute())
        logger().info("Get tour operator with ID: $id")
    }
}

fun Route.updateTourOperator() {
    val tourOperatorRep by inject<ITourOperatorsRepository>()
    put("/$TOUROPERATORS/{$ID}") {
        val tourOperator = call.receive<TourOperatorRouteModel>()
        val id = tourOperator.id ?: run {
            call.respond(HttpStatusCode.BadRequest)
            logger().error("UpdateTourOperator request error")
            return@put
        }

        tourOperatorRep.update(id, tourOperator.toDomain())
        call.respond(HttpStatusCode.OK)
        logger().info("Updated tour operator with ID: $id")
    }
}

fun Route.deleteTourOperator() {
    val tourOperatorRep by inject<ITourOperatorsRepository>()
    delete("/$TOUROPERATORS/{$ID}") {
        val id = call.parameters[ID] ?: run {
            call.respond(HttpStatusCode.BadRequest)
            logger().error("DeleteTourOperator request error")
            return@delete
        }

        tourOperatorRep.delete(id.toUUID())
        call.respond(HttpStatusCode.NoContent)
        logger().info("Deleted tour operator with ID: $id")
    }
}