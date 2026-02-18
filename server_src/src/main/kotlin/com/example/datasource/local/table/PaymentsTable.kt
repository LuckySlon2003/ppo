package com.example.datasource.local.table

import com.example.datasource.local.entity.PaymentEntity
import org.jetbrains.exposed.dao.id.UUIDTable
import org.jetbrains.exposed.sql.statements.UpdateBuilder

object PaymentsTable : UUIDTable() {
    val status = varchar("status", 128)
    val price = double("price")

    fun updateStatement(st: UpdateBuilder<Int>, entity: PaymentEntity) {
        st[status] = entity.status
        st[price] = entity.price
    }
}