package com.example.client

import com.example.model.ResidingPlaceCharacteristicsRouteModel
import io.ktor.client.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
import io.ktor.http.*
import java.util.UUID


suspend fun ResidingPlaceCharacteristicsClient(client: HttpClient, base: String) {
    var op: Int
    while (true) {
        println(
            "\nResiding Place Characteristics:\n" +
                    "0) Exit\n" +
                    "1) Add residing place characteristic\n" +
                    "2) Get residing place characteristic\n" +
                    "3) Update residing place characteristic\n" +
                    "4) Delete residing place characteristic\n"
        )
        print("Enter operation: ")
        op = readln().toInt()
        when (op) {
            0 -> break
            1 -> {
                println("Enter check-in date: ")
                val checkInDate = readln()
                println("Enter check-out date: ")
                val checkOutDate = readln()
                println("Enter room category: ")
                val roomCategory = readln()
                println("Enter meals type: ")
                val mealsType = readln()
                println("Enter conveniences: ")
                val conveniences = readln()
                println("Enter residing place id: ")
                val residingPlaceId = UUID.fromString(readln())
                println("Enter offer id: ")
                val offerId = UUID.fromString(readln())

                val response = client.post("$base/residingPlacesCharacteristics") {
                    contentType(ContentType.Application.Json)
                    setBody(
                        ResidingPlaceCharacteristicsRouteModel(
                            checkInDate = checkInDate,
                            checkOutDate = checkOutDate,
                            roomCategory = roomCategory,
                            mealsType = mealsType,
                            conveniences = conveniences,
                            residingPlaceId = residingPlaceId,
                            offerId = offerId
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

                val response = client.get("$base/residingPlacesCharacteristics/$id")

                println("Body: ${response.bodyAsText()}")
                println("Status: ${response.status}")
            }
            3 -> {
                println("Enter id: ")
                val id = UUID.fromString(readln())
                println("Enter check-in date: ")
                val checkInDate = readln()
                println("Enter check-out date: ")
                val checkOutDate = readln()
                println("Enter room category: ")
                val roomCategory = readln()
                println("Enter meals type: ")
                val mealsType = readln()
                println("Enter conveniences: ")
                val conveniences = readln()
                println("Enter residing place id: ")
                val residingPlaceId = UUID.fromString(readln())
                println("Enter offer id: ")
                val offerId = UUID.fromString(readln())

                val response = client.put("$base/residingPlacesCharacteristics/$id") {
                    contentType(ContentType.Application.Json)
                    setBody(
                        ResidingPlaceCharacteristicsRouteModel(
                            id = id,
                            checkInDate = checkInDate,
                            checkOutDate = checkOutDate,
                            roomCategory = roomCategory,
                            mealsType = mealsType,
                            conveniences = conveniences,
                            residingPlaceId = residingPlaceId,
                            offerId = offerId
                        )
                    )
                }

                println("Body: ${response.bodyAsText()}")
                println("Status: ${response.status}")
            }
            4 -> {
                print("Enter id: ")
                val id = UUID.fromString(readln())

                val response = client.delete("$base/residingPlacesCharacteristics/$id")

                println("Status: ${response.status}")
            }
        }
    }
}