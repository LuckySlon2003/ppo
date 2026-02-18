package com.example.datasource.local.table

import com.example.datasource.local.entity.PaymentInfoEntity
import org.jetbrains.exposed.dao.id.UUIDTable
import org.jetbrains.exposed.sql.kotlin.datetime.date
import org.jetbrains.exposed.sql.statements.UpdateBuilder

object PaymentsInfoTable : UUIDTable() {
    val userId = reference("user_id", UsersTable)
    val cardNumber = varchar("card_number", 128)
    val expirationDate = date("expiration_date")
    val cardHolderName = varchar("card_holder_name", 128)
    val cvvCode = integer("cvv_code")

    fun updateStatement(st: UpdateBuilder<Int>, entity: PaymentInfoEntity) {
        st[userId] = entity.userId
        st[cardNumber] = entity.cardNumber
        st[expirationDate] = entity.expirationDate
        st[cardHolderName] = entity.cardHolderName
        st[cvvCode] = entity.cvvCode
    }
}