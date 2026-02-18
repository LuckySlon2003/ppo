package com.example.route.route

import io.ktor.server.routing.*
import org.koin.ktor.ext.inject
import com.example.domain.repository.IUsersRepository
import com.example.exceptions.InsertFailedException
import com.example.route.mapper.*
import com.example.route.model.AuthRouteModel
import com.example.route.model.UserRouteModel
import com.example.route.util.toUUID
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import com.example.route.util.logger
import io.ktor.server.thymeleaf.*


private const val USERS = "users"
private const val ID = "id"
private const val REGISTER = "register"
private const val LOGIN = "login"
private const val FORM = "form"


fun Route.loginUser() {
    val userRep by inject<IUsersRepository>()
    post("/$LOGIN") {
        val authData = call.receive<AuthRouteModel>()

        val user = userRep.read(authData.email, authData.password) ?: run {
            call.respond(HttpStatusCode.NotFound)
            logger().error("There is no user with such email: ${authData.email}")
            return@post
        }

        //call.respond(ThymeleafContent("toursList", mapOf("user" to user)))
        call.respond(HttpStatusCode.OK)
        logger().info("Get user with email: ${authData.email}")
    }
}

fun Route.loginUserForm() {
    get("/$LOGIN/$FORM") {
        call.respond(ThymeleafContent("userLogin", emptyMap()))
    }
}

fun Route.registerUserForm() {
    get("/$REGISTER") {
        call.respond(ThymeleafContent("userRegistration", emptyMap()))
    }
}

fun Route.insertUser() {
    val userRep by inject<IUsersRepository>()
    post("/$USERS") {
        val user = call.receive<UserRouteModel>()

        val id = try {
            userRep.insert(user.toDomain())
        }
        catch (e: InsertFailedException) {
            call.respond(HttpStatusCode.BadRequest, e.message.toString())
            logger().error("Incorrect request body: ${e.message}")
            null
        }

        if (id != null) {
            val locationUrl = "/$USERS/$id"
            call.response.headers.append(HttpHeaders.Location, locationUrl)
            call.respond(HttpStatusCode.Created)
            logger().info("Inserted user with ID: $id")
        }
    }
}

fun Route.getUser() {
    val userRep by inject<IUsersRepository>()
    get("/$USERS/{$ID}") {
        val id = call.parameters[ID] ?: run {
            call.respond(HttpStatusCode.BadRequest)
            logger().error("GetUser request error")
            return@get
        }

        val user = userRep.read(id.toUUID()) ?: run {
            call.respond(HttpStatusCode.NotFound)
            logger().error("There is no user with such ID: $id")
            return@get
        }

        call.respond(HttpStatusCode.OK, user.toRoute())
        logger().info("Get user with ID: $id")
    }
}

fun Route.updateUser() {
    val userRep by inject<IUsersRepository>()
    put("/$USERS/{$ID}") {
        val user = call.receive<UserRouteModel>()
        val id = user.id ?: run {
            call.respond(HttpStatusCode.BadRequest)
            logger().error("UpdateUser request error")
            return@put
        }

        userRep.update(id, user.toDomain())
        call.respond(HttpStatusCode.OK)
        logger().info("Updated user with ID: $id")
    }
}

fun Route.deleteUser() {
    val userRep by inject<IUsersRepository>()
    delete("/$USERS/{$ID}") {
        val id = call.parameters[ID] ?: run {
            call.respond(HttpStatusCode.BadRequest)
            logger().error("DeleteUser request error")
            return@delete
        }

        userRep.delete(id.toUUID())
        call.respond(HttpStatusCode.NoContent)
        logger().info("Deleted user with ID: $id")
    }
}