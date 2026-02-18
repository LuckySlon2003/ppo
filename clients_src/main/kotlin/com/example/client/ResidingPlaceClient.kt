package com.example.client

import com.example.model.ResidingPlaceRouteModel
import io.ktor.client.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
import io.ktor.http.*
import java.util.UUID


suspend fun ResidingPlaceClient(client: HttpClient, base: String) {
    var op: Int
    while (true) {
        println(
            "\nResiding Place:\n" +
                    "0) Exit\n" +
                    "1) Add residing place\n" +
                    "2) Get residing place\n" +
                    "3) Update residing place\n" +
                    "4) Delete residing place\n"
        )
        print("Enter operation: ")
        op = readln().toInt()
        when (op) {
            0 -> break
            1 -> {
                println("Enter name: ")
                val name = readln()
                println("Enter description: ")
                val description = readln()
                println("Enter address id: ")
                val addressId = UUID.fromString(readln())
                println("Enter rating: ")
                val rating = readln().toDouble()

                val response = client.post("$base/residingPlaces") {
                    contentType(ContentType.Application.Json)
                    setBody(
                        ResidingPlaceRouteModel(
                            name = name,
                            description = description,
                            addressId = addressId,
                            rating = rating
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

                val response = client.get("$base/residingPlaces/$id")

                println("Body: ${response.bodyAsText()}")
                println("Status: ${response.status}")
            }
            3 -> {
                println("Enter id: ")
                val id = UUID.fromString(readln())
                println("Enter name: ")
                val name = readln()
                println("Enter description: ")
                val description = readln()
                println("Enter address id: ")
                val addressId = UUID.fromString(readln())
                println("Enter rating: ")
                val rating = readln().toDouble()

                val response = client.put("$base/residingPlaces/$id") {
                    contentType(ContentType.Application.Json)
                    setBody(
                        ResidingPlaceRouteModel(
                            id = id,
                            name = name,
                            description = description,
                            addressId = addressId,
                            rating = rating
                        )
                    )
                }

                println("Body: ${response.bodyAsText()}")
                println("Status: ${response.status}")
            }
            4 -> {
                print("Enter id: ")
                val id = UUID.fromString(readln())

                val response = client.delete("$base/residingPlaces/$id")

                println("Status: ${response.status}")
            }
        }
    }
}
