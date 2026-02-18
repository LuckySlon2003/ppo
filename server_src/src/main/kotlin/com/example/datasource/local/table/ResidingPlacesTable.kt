package com.example.datasource.local.table

import com.example.datasource.local.entity.ResidingPlaceEntity
import org.jetbrains.exposed.dao.id.UUIDTable
import org.jetbrains.exposed.sql.statements.UpdateBuilder

object ResidingPlacesTable : UUIDTable() {
    val name = varchar("name", 128)
    val description = text("description")
    val addressId = reference("address_id", AddressesTable)
    val rating = double("rating")

    fun updateStatement(st: UpdateBuilder<Int>, entity: ResidingPlaceEntity) {
        st[name] = entity.name
        st[description] = entity.description
        st[addressId] = entity.addressId
        st[rating] = entity.rating
    }
}