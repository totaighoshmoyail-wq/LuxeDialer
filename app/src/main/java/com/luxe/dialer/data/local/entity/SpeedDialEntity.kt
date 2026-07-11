package com.luxe.dialer.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "speed_dial")
data class SpeedDialEntity(
    @PrimaryKey val slot: Int,          // 1..9
    val number: String,
    val displayName: String,
)
