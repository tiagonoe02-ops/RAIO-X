package com.raiox.network.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "scan_records")
data class ScanRecord(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val module: String,
    val target: String,
    val summary: String,
    val createdAt: Long = System.currentTimeMillis(),
    val isDemo: Boolean = true
)
