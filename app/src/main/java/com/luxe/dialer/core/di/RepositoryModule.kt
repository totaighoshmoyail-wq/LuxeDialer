package com.luxe.dialer.core.di

import com.luxe.dialer.data.calllog.CallLogRepositoryImpl
import com.luxe.dialer.data.contacts.ContactsRepositoryImpl
import com.luxe.dialer.data.favorites.FavoritesRepositoryImpl
import com.luxe.dialer.data.settings.SettingsRepositoryImpl
import com.luxe.dialer.domain.repository.CallLogRepository
import com.luxe.dialer.domain.repository.ContactsRepository
import com.luxe.dialer.domain.repository.FavoritesRepository
import com.luxe.dialer.domain.repository.SettingsRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds @Singleton
    abstract fun bindContactsRepository(impl: ContactsRepositoryImpl): ContactsRepository

    @Binds @Singleton
    abstract fun bindCallLogRepository(impl: CallLogRepositoryImpl): CallLogRepository

    @Binds @Singleton
    abstract fun bindFavoritesRepository(impl: FavoritesRepositoryImpl): FavoritesRepository

    @Binds @Singleton
    abstract fun bindSettingsRepository(impl: SettingsRepositoryImpl): SettingsRepository
}
