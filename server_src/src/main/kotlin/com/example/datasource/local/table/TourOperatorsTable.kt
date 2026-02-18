package com.example.datasource.local.table

import com.example.datasource.local.entity.TourOperatorEntity
import org.jetbrains.exposed.dao.id.UUIDTable
import org.jetbrains.exposed.sql.statements.UpdateBuilder

object TourOperatorsTable : UUIDTable() {
    val name = varchar("name", 128)
    val email = varchar("email", 128)
    val phone = varchar("phone", 128)
    val addressId = reference("address_id", AddressesTable)
    val profilePicture = text("profile_picture")
    val rating = double("rating")

    fun updateStatement(st: UpdateBuilder<Int>, entity: TourOperatorEntity) {
        st[name] = entity.name
        st[email] = entity.email
        st[phone] = entity.phone
        st[addressId] = entity.addressId
        st[profilePicture] = entity.profilePicture
        st[rating] = entity.rating
    }
}