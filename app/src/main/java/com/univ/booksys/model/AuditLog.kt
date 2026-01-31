package com.univ.booksys.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "audit_logs")
data class AuditLog(
    @PrimaryKey(autoGenerate = true)
    val logId: Long = 0,
    val tableName: String,
    val action: String, // INSERT, UPDATE, DELETE
    val timestamp: Long = System.currentTimeMillis(),
    val details: String? = null
)
