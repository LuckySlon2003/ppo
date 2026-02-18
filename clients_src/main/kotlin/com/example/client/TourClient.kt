package com.example.client

import com.example.model.TourRouteModel
import io.ktor.client.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
import io.ktor.http.*
import java.util.UUID


suspend fun TourClient(client: HttpClient, base: String) {
    var op: Int
    while (true) {
        println(
            "\nTour:\n" +
                    "0) Exit\n" +
                    "1) Add tour\n" +
                    "2) Get tour\n" +
                    "3) Update tour\n" +
                    "4) Delete tour\n"
        )
        print("Enter operation: ")
        op = readln().toInt()
        when (op) {
            0 -> break
            1 -> {
                println("Enter description: ")
                val description = readln()
                println("Enter tour operator id: ")
                val tourOperatorId = UUID.fromString(readln())

                val response = client.post("$base/tours") {
                    contentType(ContentType.Application.Json)
                    setBody(
                        TourRouteModel(
                            description = description,
                            tourOperatorId = tourOperatorId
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

                val response = client.get("$base/tours/$id")

                println("Body: ${response.bodyAsText()}")
                println("Status: ${response.status}")
            }
            3 -> {
                println("Enter id: ")
                val id = UUID.fromString(readln())
                println("Enter description: ")
                val description = readln()
                println("Enter tour operator id: ")
                val tourOperatorId = UUID.fromString(readln())

                val response = client.put("$base/tours/$id") {
                    contentType(ContentType.Application.Json)
                    setBody(
                        TourRouteModel(
                            id = id,
                            description = description,
                            tourOperatorId = tourOperatorId
                        )
                    )
                }

                println("Body: ${response.bodyAsText()}")
                println("Status: ${response.status}")
            }
            4 -> {
                print("Enter id: ")
                val id = UUID.fromString(readln())

                val response = client.delete("$base/tours/$id")

                println("Status: ${response.status}")
            }
        }
    }
}