package com.luxe.dialer.data.favorites

import com.luxe.dialer.core.util.PhoneNumberUtil
import com.luxe.dialer.data.local.dao.FavoriteDao
import com.luxe.dialer.data.local.entity.FavoriteEntity
import com.luxe.dialer.domain.repository.FavoritesRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FavoritesRepositoryImpl @Inject constructor(
    private val dao: FavoriteDao,
) : FavoritesRepository {

    override fun observeFavoriteNumbers(): Flow<Set<String>> =
        dao.observeAll().map { list -> list.map { it.normalizedNumber }.toSet() }

    override suspend fun toggleFavorite(number: String, name: String) {
        val key = PhoneNumberUtil.normalize(number)
        if (dao.exists(key)) dao.deleteByNumber(key)
        else dao.insert(FavoriteEntity(normalizedNumber = key, displayName = name))
    }

    override suspend fun isFavorite(number: String): Boolean =
        dao.exists(PhoneNumberUtil.normalize(number))
}
