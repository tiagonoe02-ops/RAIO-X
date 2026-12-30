package com.raiox.network.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [ScanRecord::class],
    version = 1,
    exportSchema = true
)
abstract class RaioXDatabase : RoomDatabase() {
    abstract fun scanRecordDao(): ScanRecordDao
}
