package com.demox.feature.main.data.di

import com.demox.feature.main.data.api.SportApi
import com.demox.feature.main.data.repository.SportRepositoryImpl
import com.demox.feature.main.domain.repository.SportRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class FeatureMainDataModule {
    @Singleton
    @Provides
    fun provideSportApi(retrofit: Retrofit.Builder): SportApi {
        return retrofit.build()
            .create(SportApi::class.java)
    }

    @Singleton
    @Provides
    fun provideWeatherRepository(
        sportApi: SportApi,
    ): SportRepository {
        return SportRepositoryImpl(
            sportApi = sportApi
        )
    }
}