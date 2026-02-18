package com.example.client

import com.example.model.UserRouteModel
import io.ktor.client.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
import io.ktor.http.*
import java.util.UUID


suspend fun UserClient(client: HttpClient, base: String) {
    var op: Int
    while (true) {
        println(
            "\nUser:\n" +
                    "0) Exit\n" +
                    "1) Add user\n" +
                    "2) Get user\n" +
                    "3) Update user\n" +
                    "4) Delete user\n"
        )
        print("Enter operation: ")
        op = readln().toInt()
        when (op) {
            0 -> break
            1 -> {
                println("Enter name: ")
                val name = readln()
                println("Enter surname: ")
                val surname = readln()
                println("Enter email: ")
                val email = readln()
                println("Enter phone: ")
                val phone = readln()
                println("Enter password: ")
                val password = readln()
                println("Enter profile picture: ")
                val profilePicture = readln()

                val response = client.post("$base/users") {
                    contentType(ContentType.Application.Json)
                    setBody(
                        UserRouteModel(
                            name = name,
                            surname = surname,
                            email = email,
                            phone = phone,
                            password = password,
                            profilePicture = profilePicture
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

                val response = client.get("$base/users/$id")

                println("Body: ${response.bodyAsText()}")
                println("Status: ${response.status}")
            }
            3 -> {
                println("Enter id: ")
                val id = UUID.fromString(readln())
                println("Enter name: ")
                val name = readln()
                println("Enter surname: ")
                val surname = readln()
                println("Enter email: ")
                val email = readln()
                println("Enter phone: ")
                val phone = readln()
                println("Enter password: ")
                val password = readln()
                println("Enter profile picture: ")
                val profilePicture = readln()

                val response = client.put("$base/users/$id") {
                    contentType(ContentType.Application.Json)
                    setBody(
                        UserRouteModel(
                            id = id,
                            name = name,
                            surname = surname,
                            email = email,
                            phone = phone,
                            password = password,
                            profilePicture = profilePicture
                        )
                    )
                }

                println("Body: ${response.bodyAsText()}")
                println("Status: ${response.status}")
            }
            4 -> {
                print("Enter id: ")
                val id = UUID.fromString(readln())

                val response = client.delete("$base/users/$id")

                println("Status: ${response.status}")
            }
        }
    }
}
