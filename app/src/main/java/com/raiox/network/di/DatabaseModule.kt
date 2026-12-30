package com.raiox.network.di

import android.content.Context
import androidx.room.Room
import com.raiox.network.data.local.RaioXDatabase
import com.raiox.network.data.local.ScanRecordDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): RaioXDatabase =
        Room.databaseBuilder(
            context,
            RaioXDatabase::class.java,
            "raiox_database"
        ).build()

    @Provides
    fun provideScanRecordDao(database: RaioXDatabase): ScanRecordDao =
        database.scanRecordDao()
}
