package com.example.datasource.local.dao

import com.example.datasource.local.entity.HistoryEntity
import com.example.datasource.local.mapper.toHistoryEntity
import com.example.datasource.local.table.HistoryTable
import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import java.util.*

abstract class HistoryDao() {
    fun insert(historyEntity: HistoryEntity): UUID = HistoryTable.insert { insertStatement ->
        updateStatement(insertStatement, historyEntity)
    }[HistoryTable.id].value

    fun batchInsert(historyEntitiesList: List<HistoryEntity>): List<UUID> =
        HistoryTable.batchInsert(historyEntitiesList) { historyEntity ->
            HistoryTable.updateStatement(this, historyEntity)
        }.map { res -> res[HistoryTable.id].value }

    fun read(id: UUID): HistoryEntity? =
        HistoryTable.select { HistoryTable.id eq id }.singleOrNull()?.toHistoryEntity()

    fun readAll(): List<HistoryEntity> = HistoryTable.selectAll().map { it.toHistoryEntity() }

    fun update(id: UUID, historyEntity: HistoryEntity) =
        HistoryTable.update({ HistoryTable.id eq id }) { updateStatement ->
            updateStatement(updateStatement, historyEntity)
        }

    fun updateAll(historyEntityMap: Map<UUID, HistoryEntity>) = historyEntityMap.forEach { (id, historyEntity) ->
        HistoryTable.update({ HistoryTable.id eq id }) { updateStatement ->
            updateStatement(
                updateStatement,
                historyEntity
            )
        }
    }

    fun delete(id: UUID) = HistoryTable.deleteWhere { HistoryTable.id eq id }

    fun deleteAll() = HistoryTable.deleteAll()
}