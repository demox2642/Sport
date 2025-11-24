package com.demox.feature.main.domain.repository

import com.demox.feature.main.domain.models.TrainingDataDomain
import kotlinx.coroutines.flow.Flow

interface SportRepository {
    suspend fun getTraining(trainingId:Long): Flow<TrainingDataDomain>

}