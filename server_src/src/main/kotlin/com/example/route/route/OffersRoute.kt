package com.example.route.route

import io.ktor.server.routing.*
import org.koin.ktor.ext.inject
import com.example.domain.repository.IOffersRepository
import com.example.domain.repository.ITourOperatorsRepository
import com.example.domain.repository.IToursRepository
import com.example.exceptions.InsertFailedException
import com.example.route.mapper.*
import com.example.route.model.OfferRouteModel
import com.example.route.util.toUUID
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import com.example.route.util.logger
import io.ktor.server.thymeleaf.*


private const val OFFERS = "offers"
private const val ID = "id"
private const val ALL = "all"


fun Route.offersMainPage() {
    get("/$OFFERS") {
        call.respond(ThymeleafContent("offersList", emptyMap()))
    }
}

fun Route.insertOffer() {
    val offerRep by inject<IOffersRepository>()
    post("/$OFFERS") {
        val offer = call.receive<OfferRouteModel>()

        val id = try {
            offerRep.insert(offer.toDomain())
        }
        catch (e: InsertFailedException) {
            call.respond(HttpStatusCode.BadRequest, e.message.toString())
            logger().error("Incorrect request body: ${e.message}")
            null
        }

        if (id != null) {
            val locationUrl = "/$OFFERS/$id"
            call.response.headers.append(HttpHeaders.Location, locationUrl)
            call.respond(HttpStatusCode.Created)
            logger().info("Inserted offer with ID: $id")
        }
    }
}

fun Route.getOffer() {
    val offerRep by inject<IOffersRepository>()
    val tourRep by inject<IToursRepository>()
    val tourOperatorRep by inject<ITourOperatorsRepository>()

    get("/$OFFERS/{$ID}") {
        val id = call.parameters[ID] ?: run {
            call.respond(HttpStatusCode.BadRequest)
            logger().error("GetOffer request error")
            return@get
        }

        val offer = offerRep.read(id.toUUID()) ?: run {
            call.respond(HttpStatusCode.NotFound)
            logger().error("There is no offer with such ID: $id")
            return@get
        }

        val tour = tourRep.read(offer.tourId) ?: run {
            call.respond(HttpStatusCode.NotFound)
            logger().error("(Get offer) There is no tour with such ID: ${offer.tourId}")
            return@get
        }

        val tourOp = tourOperatorRep.read(tour.tourOperatorId) ?: run {
            call.respond(HttpStatusCode.NotFound)
            logger().error("(Get offer) There is no tour operator with such ID: ${tour.tourOperatorId}")
            return@get
        }

        call.respond(ThymeleafContent("offerInfo", mapOf("offer" to offer, "tour" to tour, "tourOp" to tourOp)))
//        call.respond(HttpStatusCode.OK, offer.toRoute())
        logger().info("Get offer with ID: $id")
    }
}

fun Route.getOffers() {
    val offerRep by inject<IOffersRepository>()
    get("/$OFFERS/$ALL") {
        val offers = offerRep.readAll()
        if (offers.isEmpty()) {
            call.respond(HttpStatusCode.NotFound)
            logger().error("No offers found")
            return@get
        }
        call.respond(HttpStatusCode.OK, offers.map { it.toRoute() })
        logger().info("Get offers")
    }
}

fun Route.updateOffer() {
    val offerRep by inject<IOffersRepository>()
    put("/$OFFERS/{$ID}") {
        val offer = call.receive<OfferRouteModel>()
        val id = offer.id ?: run {
            call.respond(HttpStatusCode.BadRequest)
            logger().error("UpdateOffer request error")
            return@put
        }

        offerRep.update(id, offer.toDomain())
        call.respond(HttpStatusCode.OK)
        logger().info("Updated offer with ID: $id")
    }
}

fun Route.deleteOffer() {
    val offerRep by inject<IOffersRepository>()
    delete("/$OFFERS/{$ID}") {
        val id = call.parameters[ID] ?: run {
            call.respond(HttpStatusCode.BadRequest)
            logger().error("DeleteOffer request error")
            return@delete
        }

        offerRep.delete(id.toUUID())
        call.respond(HttpStatusCode.NoContent)
        logger().info("Deleted offer with ID: $id")
    }
}