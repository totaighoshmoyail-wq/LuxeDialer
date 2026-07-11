package com.luxe.dialer.core.di

import android.content.Context
import androidx.room.Room
import com.luxe.dialer.data.local.LuxeDatabase
import com.luxe.dialer.data.local.dao.BlockedNumberDao
import com.luxe.dialer.data.local.dao.FavoriteDao
import com.luxe.dialer.data.local.dao.SpeedDialDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides @Singleton
    fun provideDatabase(@ApplicationContext ctx: Context): LuxeDatabase =
        Room.databaseBuilder(ctx, LuxeDatabase::class.java, LuxeDatabase.NAME)
            .fallbackToDestructiveMigration()
            .build()

    @Provides fun provideFavoriteDao(db: LuxeDatabase): FavoriteDao = db.favoriteDao()
    @Provides fun provideBlockedDao(db: LuxeDatabase): BlockedNumberDao = db.blockedNumberDao()
    @Provides fun provideSpeedDialDao(db: LuxeDatabase): SpeedDialDao = db.speedDialDao()
}
