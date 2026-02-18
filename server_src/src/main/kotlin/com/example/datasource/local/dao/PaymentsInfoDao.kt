package com.example.datasource.local.dao

import com.example.datasource.local.entity.PaymentInfoEntity
import com.example.datasource.local.mapper.toPaymentInfoEntity
import com.example.datasource.local.table.PaymentsInfoTable
import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import java.util.*

abstract class PaymentsInfoDao() {
    fun insert(paymentInfoEntity: PaymentInfoEntity): UUID = PaymentsInfoTable.insert { insertStatement ->
        updateStatement(insertStatement, paymentInfoEntity)
    }[PaymentsInfoTable.id].value

    fun batchInsert(paymentInfoEntitiesList: List<PaymentInfoEntity>): List<UUID> =
        PaymentsInfoTable.batchInsert(paymentInfoEntitiesList) { paymentInfoEntity ->
            PaymentsInfoTable.updateStatement(this, paymentInfoEntity)
        }.map { res -> res[PaymentsInfoTable.id].value }

    fun read(id: UUID): PaymentInfoEntity? =
        PaymentsInfoTable.select { PaymentsInfoTable.id eq id }.singleOrNull()?.toPaymentInfoEntity()

    fun readAll(): List<PaymentInfoEntity> = PaymentsInfoTable.selectAll().map { it.toPaymentInfoEntity() }

    fun update(id: UUID, paymentInfoEntity: PaymentInfoEntity) =
        PaymentsInfoTable.update({ PaymentsInfoTable.id eq id }) { updateStatement ->
            updateStatement(updateStatement, paymentInfoEntity)
        }

    fun updateAll(paymentInfoEntityMap: Map<UUID, PaymentInfoEntity>) =
        paymentInfoEntityMap.forEach { (id, paymentInfoEntity) ->
            PaymentsInfoTable.update({ PaymentsInfoTable.id eq id }) { updateStatement ->
                updateStatement(
                    updateStatement,
                    paymentInfoEntity
                )
            }
        }

    fun delete(id: UUID) = PaymentsInfoTable.deleteWhere { PaymentsInfoTable.id eq id }

    fun deleteAll() = PaymentsInfoTable.deleteAll()
}