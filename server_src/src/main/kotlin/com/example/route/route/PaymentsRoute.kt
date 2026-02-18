package com.example.route.route

import io.ktor.server.routing.*
import org.koin.ktor.ext.inject
import com.example.domain.repository.IPaymentsRepository
import com.example.exceptions.InsertFailedException
import com.example.route.mapper.*
import com.example.route.model.PaymentRouteModel
import com.example.route.util.toUUID
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import com.example.route.util.logger


private const val PAYMENTS = "payments"
private const val ID = "id"


fun Route.insertPayment() {
    val paymentRep by inject<IPaymentsRepository>()
    post("/$PAYMENTS") {
        val payment = call.receive<PaymentRouteModel>()

        val id = try {
            paymentRep.insert(payment.toDomain())
        }
        catch (e: InsertFailedException) {
            call.respond(HttpStatusCode.BadRequest, e.message.toString())
            logger().error("Incorrect request body: ${e.message}")
            null
        }

        if (id != null) {
            val locationUrl = "/$PAYMENTS/$id"
            call.response.headers.append(HttpHeaders.Location, locationUrl)
            call.respond(HttpStatusCode.Created)
            logger().info("Inserted payment with ID: $id")
        }
    }
}

fun Route.getPayment() {
    val paymentRep by inject<IPaymentsRepository>()
    get("/$PAYMENTS/{$ID}") {
        val id = call.parameters[ID] ?: run {
            call.respond(HttpStatusCode.BadRequest)
            logger().error("GetPayment request error")
            return@get
        }

        val payment = paymentRep.read(id.toUUID()) ?: run {
            call.respond(HttpStatusCode.NotFound)
            logger().error("There is no payment with such ID: $id")
            return@get
        }

        call.respond(HttpStatusCode.OK, payment.toRoute())
        logger().info("Get payment with ID: $id")
    }
}

fun Route.updatePayment() {
    val paymentRep by inject<IPaymentsRepository>()
    put("/$PAYMENTS/{$ID}") {
        val payment = call.receive<PaymentRouteModel>()
        val id = payment.id ?: run {
            call.respond(HttpStatusCode.BadRequest)
            logger().error("UpdatePayment request error")
            return@put
        }

        paymentRep.update(id, payment.toDomain())
        call.respond(HttpStatusCode.OK)
        logger().info("Updated payment with ID: $id")
    }
}

fun Route.deletePayment() {
    val paymentRep by inject<IPaymentsRepository>()
    delete("/$PAYMENTS/{$ID}") {
        val id = call.parameters[ID] ?: run {
            call.respond(HttpStatusCode.BadRequest)
            logger().error("DeletePayment request error")
            return@delete
        }

        paymentRep.delete(id.toUUID())
        call.respond(HttpStatusCode.NoContent)
        logger().info("Deleted payment with ID: $id")
    }
}