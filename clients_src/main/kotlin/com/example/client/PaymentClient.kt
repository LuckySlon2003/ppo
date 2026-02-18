package com.example.client

import com.example.model.PaymentRouteModel
import io.ktor.client.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
import io.ktor.http.*
import java.util.UUID

suspend fun PaymentClient(client: HttpClient, base: String) {
    var op: Int
    while (true) {
        println(
            "\nPayment:\n" +
                    "0) Exit\n" +
                    "1) Add payment\n" +
                    "2) Get payment\n" +
                    "3) Update payment\n" +
                    "4) Delete payment\n"
        )
        print("Enter operation: ")
        op = readln().toInt()
        when (op) {
            0 -> break
            1 -> {
                println("Enter status: ")
                val status = readln()
                println("Enter price: ")
                val price = readln().toDouble()

                val response = client.post("$base/payments") {
                    contentType(ContentType.Application.Json)
                    setBody(
                        PaymentRouteModel(
                            status = status,
                            price = price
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

                val response = client.get("$base/payments/$id")

                println("Body: ${response.bodyAsText()}")
                println("Status: ${response.status}")
            }
            3 -> {
                println("Enter id: ")
                val id = UUID.fromString(readln())
                println("Enter status: ")
                val status = readln()
                println("Enter price: ")
                val price = readln().toDouble()

                val response = client.put("$base/payments/$id") {
                    contentType(ContentType.Application.Json)
                    setBody(
                        PaymentRouteModel(
                            id = id,
                            status = status,
                            price = price
                        )
                    )
                }

                println("Body: ${response.bodyAsText()}")
                println("Status: ${response.status}")
            }
            4 -> {
                print("Enter id: ")
                val id = UUID.fromString(readln())

                val response = client.delete("$base/payments/$id")

                println("Status: ${response.status}")
            }
        }
    }
}
