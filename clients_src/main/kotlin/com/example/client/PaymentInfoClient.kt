package com.example.client

import com.example.model.PaymentInfoRouteModel
import io.ktor.client.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
import io.ktor.http.*
import java.util.UUID


suspend fun PaymentInfoClient(client: HttpClient, base: String) {
    var op: Int
    while (true) {
        println(
            "\nPayment Info:\n" +
                    "0) Exit\n" +
                    "1) Add payment info\n" +
                    "2) Get payment info\n" +
                    "3) Update payment info\n" +
                    "4) Delete payment info\n"
        )
        print("Enter operation: ")
        op = readln().toInt()
        when (op) {
            0 -> break
            1 -> {
                println("Enter card number: ")
                val cardNumber = readln()
                println("Enter expiration date: ")
                val expirationDate = readln()
                println("Enter card holder name: ")
                val cardHolderName = readln()
                println("Enter CVV code: ")
                val cvvCode = readln().toInt()
                println("Enter user id: ")
                val userId = UUID.fromString(readln())

                val response = client.post("$base/paymentsInfo") {
                    contentType(ContentType.Application.Json)
                    setBody(
                        PaymentInfoRouteModel(
                            cardNumber = cardNumber,
                            expirationDate = expirationDate,
                            cardHolderName = cardHolderName,
                            cvvCode = cvvCode,
                            userId = userId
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

                val response = client.get("$base/paymentsInfo/$id")

                println("Body: ${response.bodyAsText()}")
                println("Status: ${response.status}")
            }
            3 -> {
                println("Enter id: ")
                val id = UUID.fromString(readln())
                println("Enter card number: ")
                val cardNumber = readln()
                println("Enter expiration date: ")
                val expirationDate = readln()
                println("Enter card holder name: ")
                val cardHolderName = readln()
                println("Enter CVV code: ")
                val cvvCode = readln().toInt()
                println("Enter user id: ")
                val userId = UUID.fromString(readln())

                val response = client.put("$base/paymentsInfo/$id") {
                    contentType(ContentType.Application.Json)
                    setBody(
                        PaymentInfoRouteModel(
                            id = id,
                            cardNumber = cardNumber,
                            expirationDate = expirationDate,
                            cardHolderName = cardHolderName,
                            cvvCode = cvvCode,
                            userId = userId
                        )
                    )
                }

                println("Body: ${response.bodyAsText()}")
                println("Status: ${response.status}")
            }
            4 -> {
                print("Enter id: ")
                val id = UUID.fromString(readln())

                val response = client.delete("$base/paymentsInfo/$id")

                println("Status: ${response.status}")
            }
        }
    }
}
