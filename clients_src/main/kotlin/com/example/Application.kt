package com.example

import com.example.client.*
import com.example.util.UUIDSerializer
import io.ktor.client.*
import io.ktor.client.engine.cio.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.coroutines.runBlocking
import kotlinx.serialization.json.Json
import kotlinx.serialization.modules.SerializersModule
import java.util.*


fun main() = runBlocking {
    val client = HttpClient(CIO) {
        install(ContentNegotiation) {
            json(
                Json {
                    prettyPrint = true
                    isLenient = true
                    serializersModule = SerializersModule {
                        contextual(UUID::class) { UUIDSerializer }
                    }
                }
            )
        }
    }

    val base = "http://localhost:8080"

    println(
        "Menu:\n" +
                "0) Exit\n" +
                "1) Address client\n" +
                "2) Booking client\n" +
                "3) Offer client\n" +
                "4) Payment client\n" +
                "5) Payment info client\n" +
                "6) Residing place characteristics client\n" +
                "7) Residing place client\n" +
                "8) Tour client\n" +
                "9) Tour operator client\n" +
                "10) User client\n"
    )

    print("Choose client: ")
    val clientNum = readln().toInt()

    when (clientNum) {
        1 -> AddressClient(client, base)
        2 -> BookingClient(client, base)
        3 -> OfferClient(client, base)
        4 -> PaymentClient(client, base)
        5 -> PaymentInfoClient(client, base)
        6 -> ResidingPlaceCharacteristicsClient(client, base)
        7 -> ResidingPlaceClient(client, base)
        8 -> TourClient(client, base)
        9 -> TourOperatorClient(client, base)
        10 -> UserClient(client, base)
    }
}