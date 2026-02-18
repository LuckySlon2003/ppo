package com.example.client

import com.example.model.BookingRouteModel
import io.ktor.client.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
import io.ktor.http.*
import java.util.*


suspend fun BookingClient(client: HttpClient, base: String) {
    var op: Int
    while (true) {
        println(
            "\nBooking:\n" +
                    "0) Exit\n" +
                    "1) Add booking\n" +
                    "2) Get booking\n" +
                    "3) Update booking\n" +
                    "4) Delete booking\n"
        )
        print("Enter operation: ")
        op = readln().toInt()
        when (op) {
            0 -> break
            1 -> {
                println("Enter user id: ")
                val userId = UUID.fromString(readln())
                println("Enter offer id: ")
                val offerId = UUID.fromString(readln())
                println("Enter payment id: ")
                val paymentId = UUID.fromString(readln())
                println("Enter status: ")
                val status = readln()
                println("Enter date created: ")
                val dateCreated = readln()

                val response = client.post("$base/bookings") {
                    contentType(ContentType.Application.Json)
                    setBody(
                        BookingRouteModel(
                            userId = userId,
                            offerId = offerId,
                            paymentId = paymentId,
                            status = status,
                            dateCreated = dateCreated
                        )
                    )
                }

                println("Body: ${response.bodyAsText()}")
                println("Location: ${response.headers[HttpHeaders.Location]}")
                println("Status: ${response.status}")
            }
            2 -> {
                print("Enter id: ")
                val id = UUID.fromString(readln())

                val response = client.get("$base/bookings/$id")

                println("Body: ${response.bodyAsText()}")
                println("Status: ${response.status}")
            }
            3 -> {
                println("Enter id: ")
                val id = UUID.fromString(readln())
                println("Enter user id: ")
                val userId = UUID.fromString(readln())
                println("Enter offer id: ")
                val offerId = UUID.fromString(readln())
                println("Enter payment id: ")
                val paymentId = UUID.fromString(readln())
                println("Enter status: ")
                val status = readln()
                println("Enter date created: ")
                val dateCreated = readln()

                val response = client.put("$base/bookings/$id") {
                    contentType(ContentType.Application.Json)
                    setBody(
                        BookingRouteModel(
                            id = id,
                            userId = userId,
                            offerId = offerId,
                            paymentId = paymentId,
                            status = status,
                            dateCreated = dateCreated
                        )
                    )
                }

                println("Body: ${response.bodyAsText()}")
                println("Status: ${response.status}")
            }
            4 -> {
                print("Enter id: ")
                val id = UUID.fromString(readln())

                val response = client.delete("$base/bookings/$id")

                println("Status: ${response.status}")
            }
        }
    }
}