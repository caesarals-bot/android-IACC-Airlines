package com.ideasprojects.caesar_londono_20250809.di

import com.ideasprojects.caesar_londono_20250809.data.repository.PromotionRepositoryImpl
import com.ideasprojects.caesar_londono_20250809.domain.repository.PromotionRepository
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
    abstract fun bindPromotionRepository(impl: PromotionRepositoryImpl): PromotionRepository
}
