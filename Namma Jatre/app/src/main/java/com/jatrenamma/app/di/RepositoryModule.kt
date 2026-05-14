package com.jatrenamma.app.di

import com.jatrenamma.app.data.repository.EventRepositoryImpl
import com.jatrenamma.app.data.repository.LostFoundRepositoryImpl
import com.jatrenamma.app.data.repository.MapRepositoryImpl
import com.jatrenamma.app.data.repository.SafetyRepositoryImpl
import com.jatrenamma.app.data.repository.StoryRepositoryImpl
import com.jatrenamma.app.domain.repository.EventRepository
import com.jatrenamma.app.domain.repository.LostFoundRepository
import com.jatrenamma.app.domain.repository.MapRepository
import com.jatrenamma.app.domain.repository.SafetyRepository
import com.jatrenamma.app.domain.repository.StoryRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindEventRepository(impl: EventRepositoryImpl): EventRepository

    @Binds
    @Singleton
    abstract fun bindLostFoundRepository(impl: LostFoundRepositoryImpl): LostFoundRepository

    @Binds
    @Singleton
    abstract fun bindMapRepository(impl: MapRepositoryImpl): MapRepository

    @Binds
    @Singleton
    abstract fun bindSafetyRepository(impl: SafetyRepositoryImpl): SafetyRepository

    @Binds
    @Singleton
    abstract fun bindStoryRepository(impl: StoryRepositoryImpl): StoryRepository
}
