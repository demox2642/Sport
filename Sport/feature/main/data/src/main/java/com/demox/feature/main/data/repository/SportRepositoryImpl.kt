package com.demox.feature.main.data.repository

import com.demox.feature.main.data.api.SportApi
import com.demox.feature.main.data.models.toTrainingDataDomain
import com.demox.feature.main.domain.repository.SportRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject

class SportRepositoryImpl @Inject constructor(

    private val sportApi: SportApi
): SportRepository {


    override suspend fun getTraining(trainingId: Long) = flow {
        emit(sportApi.getTrainingData(trainingId).toTrainingDataDomain())
    } .flowOn(Dispatchers.IO)

}