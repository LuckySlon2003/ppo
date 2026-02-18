package com.example.datasource.local.dao

import com.example.datasource.local.entity.PaymentEntity
import com.example.datasource.local.mapper.toPaymentEntity
import com.example.datasource.local.table.PaymentsTable
import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import java.util.*

abstract class PaymentsDao() {
    fun insert(paymentEntity: PaymentEntity): UUID = PaymentsTable.insert { insertStatement ->
        updateStatement(insertStatement, paymentEntity)
    }[PaymentsTable.id].value

    fun batchInsert(paymentEntitiesList: List<PaymentEntity>): List<UUID> =
        PaymentsTable.batchInsert(paymentEntitiesList) { paymentEntity ->
            PaymentsTable.updateStatement(this, paymentEntity)
        }.map { res -> res[PaymentsTable.id].value }

    fun read(id: UUID): PaymentEntity? =
        PaymentsTable.select { PaymentsTable.id eq id }.singleOrNull()?.toPaymentEntity()

    fun readAll(): List<PaymentEntity> = PaymentsTable.selectAll().map { it.toPaymentEntity() }

    fun update(id: UUID, paymentEntity: PaymentEntity) =
        PaymentsTable.update({ PaymentsTable.id eq id }) { updateStatement ->
            updateStatement(updateStatement, paymentEntity)
        }

    fun updateAll(paymentEntityMap: Map<UUID, PaymentEntity>) = paymentEntityMap.forEach { (id, paymentEntity) ->
        PaymentsTable.update({ PaymentsTable.id eq id }) { updateStatement ->
            updateStatement(
                updateStatement,
                paymentEntity
            )
        }
    }

    fun delete(id: UUID) = PaymentsTable.deleteWhere { PaymentsTable.id eq id }

    fun deleteAll() = PaymentsTable.deleteAll()
}