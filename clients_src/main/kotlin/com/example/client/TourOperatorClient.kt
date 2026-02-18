package com.example.client

import com.example.model.TourOperatorRouteModel
import io.ktor.client.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
import io.ktor.http.*
import java.util.UUID


suspend fun TourOperatorClient(client: HttpClient, base: String) {
    var op: Int
    while (true) {
        println(
            "\nTour Operator:\n" +
                    "0) Exit\n" +
                    "1) Add tour operator\n" +
                    "2) Get tour operator\n" +
                    "3) Update tour operator\n" +
                    "4) Delete tour operator\n"
        )
        print("Enter operation: ")
        op = readln().toInt()
        when (op) {
            0 -> break
            1 -> {
                println("Enter name: ")
                val name = readln()
                println("Enter email: ")
                val email = readln()
                println("Enter phone: ")
                val phone = readln()
                println("Enter address id: ")
                val addressId = UUID.fromString(readln())
                println("Enter profile picture: ")
                val profilePicture = readln()
                println("Enter rating: ")
                val rating = readln().toDouble()

                val response = client.post("$base/tourOperators") {
                    contentType(ContentType.Application.Json)
                    setBody(
                        TourOperatorRouteModel(
                            name = name,
                            email = email,
                            phone = phone,
                            addressId = addressId,
                            profilePicture = profilePicture,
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

                val response = client.get("$base/tourOperators/$id")

                println("Body: ${response.bodyAsText()}")
                println("Status: ${response.status}")
            }
            3 -> {
                println("Enter id: ")
                val id = UUID.fromString(readln())
                println("Enter name: ")
                val name = readln()
                println("Enter email: ")
                val email = readln()
                println("Enter phone: ")
                val phone = readln()
                println("Enter address id: ")
                val addressId = UUID.fromString(readln())
                println("Enter profile picture: ")
                val profilePicture = readln()
                println("Enter rating: ")
                val rating = readln().toDouble()

                val response = client.put("$base/tourOperators/$id") {
                    contentType(ContentType.Application.Json)
                    setBody(
                        TourOperatorRouteModel(
                            id = id,
                            name = name,
                            email = email,
                            phone = phone,
                            addressId = addressId,
                            profilePicture = profilePicture,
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

                val response = client.delete("$base/tourOperators/$id")

                println("Status: ${response.status}")
            }
        }
    }
}