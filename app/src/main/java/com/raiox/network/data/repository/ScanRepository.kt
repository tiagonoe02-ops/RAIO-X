package com.raiox.network.data.repository

import com.raiox.network.data.local.ScanRecord
import com.raiox.network.data.local.ScanRecordDao
import com.raiox.network.data.preferences.UserPreferences
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ScanRepository @Inject constructor(
    private val scanRecordDao: ScanRecordDao,
    private val userPreferences: UserPreferences
) {
    val history: Flow<List<ScanRecord>> = scanRecordDao.observeAll()
    val demoMode: Flow<Boolean> = userPreferences.demoMode

    suspend fun saveDemoEntry(module: String, target: String, summary: String) {
        scanRecordDao.insert(
            ScanRecord(
                module = module,
                target = target,
                summary = summary,
                isDemo = true
            )
        )
    }

    suspend fun setDemoMode(enabled: Boolean) {
        userPreferences.setDemoMode(enabled)
    }
}
