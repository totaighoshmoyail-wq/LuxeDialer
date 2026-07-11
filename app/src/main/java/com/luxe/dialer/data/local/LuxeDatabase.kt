package com.luxe.dialer.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.luxe.dialer.data.local.dao.BlockedNumberDao
import com.luxe.dialer.data.local.dao.FavoriteDao
import com.luxe.dialer.data.local.dao.SpeedDialDao
import com.luxe.dialer.data.local.entity.BlockedNumberEntity
import com.luxe.dialer.data.local.entity.FavoriteEntity
import com.luxe.dialer.data.local.entity.SpeedDialEntity

@Database(
    entities = [FavoriteEntity::class, BlockedNumberEntity::class, SpeedDialEntity::class],
    version = 1,
    exportSchema = false,
)
abstract class LuxeDatabase : RoomDatabase() {
    abstract fun favoriteDao(): FavoriteDao
    abstract fun blockedNumberDao(): BlockedNumberDao
    abstract fun speedDialDao(): SpeedDialDao

    companion object { const val NAME = "luxe_dialer.db" }
}
