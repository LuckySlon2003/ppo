package com.example.route.route

import io.ktor.server.routing.*
import org.koin.ktor.ext.inject
import com.example.domain.repository.IHistoryRepository
import com.example.exceptions.InsertFailedException
import com.example.route.mapper.*
import com.example.route.model.HistoryRouteModel
import com.example.route.util.toUUID
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import com.example.route.util.logger
import io.ktor.server.thymeleaf.*


private const val HISTORY = "history"
private const val ID = "id"


fun Route.insertHistory() {
    val historyRep by inject<IHistoryRepository>()
    post("/$HISTORY") {
        val history = call.receive<HistoryRouteModel>()

        val id = try {
            historyRep.insert(history.toDomain())
        }
        catch (e: InsertFailedException) {
            call.respond(HttpStatusCode.BadRequest, e.message.toString())
            logger().error("Incorrect request body: ${e.message}")
            null
        }

        if (id != null) {
            val locationUrl = "/$HISTORY/$id"
            call.response.headers.append(HttpHeaders.Location, locationUrl)
            call.respond(HttpStatusCode.Created)
            logger().info("Inserted history with ID: $id")
        }
    }
}

fun Route.getHistory() {
    val historyRep by inject<IHistoryRepository>()
    get("/$HISTORY/{$ID}") {
        val id = call.parameters[ID] ?: run {
            call.respond(HttpStatusCode.BadRequest)
            logger().error("GetHistory request error")
            return@get
        }

        val history = historyRep.read(id.toUUID()) ?: run {
            call.respond(HttpStatusCode.NotFound)
            logger().error("There is no history with such ID: $id")
            return@get
        }

        call.respond(ThymeleafContent("historyInfo", mapOf("history" to history)))
//        call.respond(HttpStatusCode.OK, history.toRoute())
        logger().info("Get history with ID: $id")
    }
}

fun Route.updateHistory() {
    val historyRep by inject<IHistoryRepository>()
    put("/$HISTORY/{$ID}") {
        val history = call.receive<HistoryRouteModel>()
        val id = history.id ?: run {
            logger().error("UpdateHistory request error")
            call.respond(HttpStatusCode.BadRequest)
            return@put
        }

        historyRep.update(id, history.toDomain())
        call.respond(HttpStatusCode.OK)
        logger().info("Updated history with ID: $id")
    }
}

fun Route.deleteHistory() {
    val historyRep by inject<IHistoryRepository>()
    delete("/$HISTORY/{$ID}") {
        val id = call.parameters[ID] ?: run {
            call.respond(HttpStatusCode.BadRequest)
            logger().error("DeleteHistory request error")
            return@delete
        }

        historyRep.delete(id.toUUID())
        call.respond(HttpStatusCode.NoContent)
        logger().info("Deleted history with ID: $id")
    }
}