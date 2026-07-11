package com.luxe.dialer.domain.repository

import kotlinx.coroutines.flow.Flow

interface FavoritesRepository {
    fun observeFavoriteNumbers(): Flow<Set<String>>
    suspend fun toggleFavorite(number: String, name: String)
    suspend fun isFavorite(number: String): Boolean
}
