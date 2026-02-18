package com.example.datasource.local.dao

import com.example.datasource.local.entity.AddressEntity
import com.example.datasource.local.mapper.toAddressEntity
import com.example.datasource.local.table.AddressesTable
import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import java.util.*

abstract class AddressesDao() {
    fun insert(addressEntity: AddressEntity): UUID = AddressesTable.insert { insertStatement ->
        updateStatement(insertStatement, addressEntity)
    }[AddressesTable.id].value

    fun batchInsert(addressEntitiesList: List<AddressEntity>): List<UUID> =
        AddressesTable.batchInsert(addressEntitiesList) { addressEntity ->
            AddressesTable.updateStatement(this, addressEntity)
        }.map { res -> res[AddressesTable.id].value }

    fun read(id: UUID): AddressEntity? =
        AddressesTable.select { AddressesTable.id eq id }.singleOrNull()?.toAddressEntity()

    fun readAll(): List<AddressEntity> = AddressesTable.selectAll().map { it.toAddressEntity() }

    fun update(id: UUID, addressEntity: AddressEntity) =
        AddressesTable.update({ AddressesTable.id eq id }) { updateStatement ->
            updateStatement(updateStatement, addressEntity)
        }

    fun updateAll(addressEntityMap: Map<UUID, AddressEntity>) = addressEntityMap.forEach { (id, addressEntity) ->
        AddressesTable.update({ AddressesTable.id eq id }) { updateStatement ->
            updateStatement(
                updateStatement,
                addressEntity
            )
        }
    }

    fun delete(id: UUID) = AddressesTable.deleteWhere { AddressesTable.id eq id }

    fun deleteAll() = AddressesTable.deleteAll()
}