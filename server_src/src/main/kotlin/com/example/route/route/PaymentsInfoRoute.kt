package com.example.route.route

import io.ktor.server.routing.*
import org.koin.ktor.ext.inject
import com.example.domain.repository.IPaymentsInfoRepository
import com.example.exceptions.InsertFailedException
import com.example.route.mapper.*
import com.example.route.model.PaymentInfoRouteModel
import com.example.route.util.toUUID
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import com.example.route.util.logger


private const val PAYMENTSINFO = "paymentsInfo"
private const val ID = "id"


fun Route.insertPaymentInfo() {
    val paymentInfoRep by inject<IPaymentsInfoRepository>()
    post("/$PAYMENTSINFO") {
        val paymentInfo = call.receive<PaymentInfoRouteModel>()

        val id = try {
            paymentInfoRep.insert(paymentInfo.toDomain())
        }
        catch (e: InsertFailedException) {
            call.respond(HttpStatusCode.BadRequest, e.message.toString())
            logger().error("Incorrect request body: ${e.message}")
            null
        }

        if (id != null) {
            val locationUrl = "/$PAYMENTSINFO/$id"
            call.response.headers.append(HttpHeaders.Location, locationUrl)
            call.respond(HttpStatusCode.Created)
            logger().info("Inserted payment info with ID: $id")
        }
    }
}

fun Route.getPaymentInfo() {
    val paymentInfoRep by inject<IPaymentsInfoRepository>()
    get("/$PAYMENTSINFO/{$ID}") {
        val id = call.parameters[ID] ?: run {
            call.respond(HttpStatusCode.BadRequest)
            logger().error("GetPaymentInfo request error")
            return@get
        }

        val paymentInfo = paymentInfoRep.read(id.toUUID()) ?: run {
            call.respond(HttpStatusCode.NotFound)
            logger().error("There is no payment info with such ID: $id")
            return@get
        }

        call.respond(HttpStatusCode.OK, paymentInfo.toRoute())
        logger().info("Get payment info with ID: $id")
    }
}

fun Route.updatePaymentInfo() {
    val paymentInfoRep by inject<IPaymentsInfoRepository>()
    put("/$PAYMENTSINFO/{$ID}") {
        val paymentInfo = call.receive<PaymentInfoRouteModel>()
        val id = paymentInfo.id ?: run {
            call.respond(HttpStatusCode.BadRequest)
            logger().error("UpdatePaymentInfo request error")
            return@put
        }

        paymentInfoRep.update(id, paymentInfo.toDomain())
        call.respond(HttpStatusCode.OK)
        logger().info("Updated payment info with ID: $id")
    }
}

fun Route.deletePaymentInfo() {
    val paymentInfoRep by inject<IPaymentsInfoRepository>()
    delete("/$PAYMENTSINFO/{$ID}") {
        val id = call.parameters[ID] ?: run {
            call.respond(HttpStatusCode.BadRequest)
            logger().error("DeletePaymentInfo request error")
            return@delete
        }

        paymentInfoRep.delete(id.toUUID())
        call.respond(HttpStatusCode.NoContent)
        logger().info("Deleted payment info with ID: $id")
    }
}