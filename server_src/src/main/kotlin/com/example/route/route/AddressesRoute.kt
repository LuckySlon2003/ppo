package com.example.route.route

import io.ktor.server.routing.*
import org.koin.ktor.ext.inject
import com.example.domain.repository.IAddressesRepository
import com.example.exceptions.InsertFailedException
import com.example.route.mapper.*
import com.example.route.model.AddressRouteModel
import com.example.route.util.toUUID
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import com.example.route.util.logger


private const val ADDRESSES = "addresses"
private const val ID = "id"


fun Route.insertAddress() {
    val addressRep by inject<IAddressesRepository>()
    post("/$ADDRESSES") {
        val address = call.receive<AddressRouteModel>()

        val id = try {
            addressRep.insert(address.toDomain())
        }
        catch (e: InsertFailedException) {
            call.respond(HttpStatusCode.BadRequest, e.message.toString())
            logger().error("Incorrect request body: ${e.message}")
            null
        }

        if (id != null) {
            val locationUrl = "/$ADDRESSES/$id"
            call.response.headers.append(HttpHeaders.Location, locationUrl)
            call.respond(HttpStatusCode.Created)
            logger().info("Inserted address with ID: $id")
        }
    }
}

fun Route.getAddress() {
    val addressRep by inject<IAddressesRepository>()
    get("/$ADDRESSES/{$ID}") {
        val id = call.parameters[ID] ?: run {
            call.respond(HttpStatusCode.BadRequest)
            logger().error("GetAddress request error")
            return@get
        }

        val address = addressRep.read(id.toUUID()) ?: run {
            call.respond(HttpStatusCode.NotFound)
            logger().error("There is no address with such ID: $id")
            return@get
        }

        call.respond(HttpStatusCode.OK, address.toRoute())
        logger().info("Get address with ID: $id")
    }
}

fun Route.updateAddress() {
    val addressRep by inject<IAddressesRepository>()
    put("/$ADDRESSES/{$ID}") {
        val address = call.receive<AddressRouteModel>()
        val id = address.id ?: run {
            call.respond(HttpStatusCode.BadRequest)
            logger().error("UpdateAddress request error")
            return@put
        }

        addressRep.update(id, address.toDomain())
        call.respond(HttpStatusCode.OK)
        logger().info("Updated address with ID: $id")
    }
}

fun Route.deleteAddress() {
    val addressRep by inject<IAddressesRepository>()
    delete("/$ADDRESSES/{$ID}") {
        val id = call.parameters[ID] ?: run {
            call.respond(HttpStatusCode.BadRequest)
            logger().error("DeleteAddress request error")
            return@delete
        }

        addressRep.delete(id.toUUID())
        call.respond(HttpStatusCode.NoContent)
        logger().info("Deleted address with ID: $id")
    }
}