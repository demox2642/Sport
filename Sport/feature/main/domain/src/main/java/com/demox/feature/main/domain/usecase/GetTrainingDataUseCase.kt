package com.demox.feature.main.domain.usecase

import com.demox.feature.main.domain.repository.SportRepository

class GetTrainingDataUseCase(private val repository: SportRepository)  {
    suspend fun getTraining(trainingId: Long)  = repository.getTraining(trainingId)
}
