package com.example.client

import com.example.model.AddressRouteModel
import io.ktor.client.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
import io.ktor.http.*
import java.util.*


suspend fun AddressClient(client: HttpClient, base: String) {
    var op: Int
    while (true) {
        println(
            "Address:\n" +
                    "0) Exit\n" +
                    "1) Add address\n" +
                    "2) Get address\n" +
                    "3) Update address\n" +
                    "4) Delete address\n"
        )
        print("Enter operation: ")
        op = readln().toInt()
        when (op) {
            0 -> break;
            1 -> {
                println("Enter country: ")
                val country = readln()
                println("Enter locality: ")
                val locality = readln()
                println("Enter street: ")
                val street = readln()
                println("Enter house number: ")
                val houseNumber = readln()

                val response = client.post("$base/addresses") {
                    contentType(ContentType.Application.Json)
                    setBody(
                        AddressRouteModel(
                            country = country,
                            locality = locality,
                            street = street,
                            houseNumber = houseNumber
                        )
                    )
                }

                println("Location: ${response.headers[HttpHeaders.Location]}")
                println("Status: ${response.status}")
            }
            2 -> {
                print("Enter id: ")
                val id = UUID.fromString(readln())

                val response = client.get("$base/addresses/$id")

                println("Address: ${response.bodyAsText()}")
                println("Status: ${response.status}")
            }
            3 -> {
                println("Enter id: ")
                val id = readln()
                println("Enter country: ")
                val country = readln()
                println("Enter locality: ")
                val locality = readln()
                println("Enter street: ")
                val street = readln()
                println("Enter house number: ")
                val houseNumber = readln()

                val response = client.put("$base/addresses") {
                    contentType(ContentType.Application.Json)
                    setBody(
                        AddressRouteModel(
                            id = UUID.fromString(id),
                            country = country,
                            locality = locality,
                            street = street,
                            houseNumber = houseNumber
                        )
                    )
                }

                println("Status: ${response.status}")
            }
            4 -> {
                print("Enter id: ")
                val id = UUID.fromString(readln())

                val response = client.delete("$base/addresses/$id")

                println("Status: ${response.status}")
            }
        }
    }
}