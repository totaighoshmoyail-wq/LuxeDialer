package com.luxe.dialer.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorites")
data class FavoriteEntity(
    @PrimaryKey val normalizedNumber: String,
    val displayName: String,
    val addedAt: Long = System.currentTimeMillis(),
)
