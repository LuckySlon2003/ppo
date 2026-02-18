package com.example.datasource.local.table

import com.example.datasource.local.entity.AddressEntity
import org.jetbrains.exposed.dao.id.UUIDTable
import org.jetbrains.exposed.sql.statements.UpdateBuilder

object AddressesTable : UUIDTable() {
    val country = varchar("country", 128)
    val locality = varchar("locality", 128)
    val street = varchar("street", 128)
    val houseNumber = varchar("house_number", 128)

    fun updateStatement(st: UpdateBuilder<Int>, entity: AddressEntity) {
        st[country] = entity.country
        st[locality] = entity.locality
        st[street] = entity.street
        st[houseNumber] = entity.houseNumber
    }
}