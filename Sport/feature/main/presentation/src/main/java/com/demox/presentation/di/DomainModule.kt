package com.demox.presentation.di

import com.demox.feature.main.domain.repository.SportRepository
import com.demox.feature.main.domain.usecase.GetTrainingDataUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent

@Module
@InstallIn(ViewModelComponent::class)
class DomainModule {

    @Provides
    fun providesGetTrainingDataUseCase(repository: SportRepository) =
        GetTrainingDataUseCase(repository)
}