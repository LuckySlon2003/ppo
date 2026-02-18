package com.example.client

import com.example.model.OfferRouteModel
import io.ktor.client.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
import io.ktor.http.*
import java.util.UUID


suspend fun OfferClient(client: HttpClient, base: String) {
    var op: Int
    while (true) {
        println(
            "\nOffer:\n" +
                    "0) Exit\n" +
                    "1) Add offer\n" +
                    "2) Get offer\n" +
                    "3) Update offer\n" +
                    "4) Delete offer\n"
        )
        print("Enter operation: ")
        op = readln().toInt()
        when (op) {
            0 -> break
            1 -> {
                println("Enter departure date: ")
                val departureDate = readln()
                println("Enter return date: ")
                val returnDate = readln()
                println("Enter nights count: ")
                val nightsCount = readln().toInt()
                println("Enter tourists count: ")
                val touristsCount = readln().toInt()
                println("Enter price: ")
                val price = readln().toDouble()
                println("Enter tour id: ")
                val tourId = UUID.fromString(readln())

                val response = client.post("$base/offers") {
                    contentType(ContentType.Application.Json)
                    setBody(
                        OfferRouteModel(
                            departureDate = departureDate,
                            returnDate = returnDate,
                            nightsCount = nightsCount,
                            touristsCount = touristsCount,
                            price = price,
                            tourId = tourId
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

                val response = client.get("$base/offers/$id")

                println("Body: ${response.bodyAsText()}")
                println("Status: ${response.status}")
            }
            3 -> {
                println("Enter id: ")
                val id = UUID.fromString(readln())
                println("Enter departure date: ")
                val departureDate = readln()
                println("Enter return date: ")
                val returnDate = readln()
                println("Enter nights count: ")
                val nightsCount = readln().toInt()
                println("Enter tourists count: ")
                val touristsCount = readln().toInt()
                println("Enter price: ")
                val price = readln().toDouble()
                println("Enter tour id: ")
                val tourId = UUID.fromString(readln())

                val response = client.put("$base/offers/$id") {
                    contentType(ContentType.Application.Json)
                    setBody(
                        OfferRouteModel(
                            id = id,
                            departureDate = departureDate,
                            returnDate = returnDate,
                            nightsCount = nightsCount,
                            touristsCount = touristsCount,
                            price = price,
                            tourId = tourId
                        )
                    )
                }

                println("Body: ${response.bodyAsText()}")
                println("Status: ${response.status}")
            }
            4 -> {
                print("Enter id: ")
                val id = UUID.fromString(readln())

                val response = client.delete("$base/offers/$id")

                println("Status: ${response.status}")
            }
        }
    }
}