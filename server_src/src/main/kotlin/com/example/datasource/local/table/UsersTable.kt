package com.example.datasource.local.table

import com.example.datasource.local.entity.UserEntity
import org.jetbrains.exposed.dao.id.UUIDTable
import org.jetbrains.exposed.sql.statements.UpdateBuilder

object UsersTable : UUIDTable() {
    val name = varchar("name", 128)
    val surname = varchar("surname", 128)
    val email = varchar("email", 128)
    val phone = varchar("phone", 128)
    val password = varchar("password", 128)
    val profilePicture = text("profile_picture")

    fun updateStatement(st: UpdateBuilder<Int>, entity: UserEntity) {
        st[name] = entity.name
        st[surname] = entity.surname
        st[email] = entity.email
        st[phone] = entity.phone
        st[password] = entity.password
        st[profilePicture] = entity.profilePicture
    }
}