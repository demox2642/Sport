package com.demox.feature.main.data.repository

import com.demox.feature.main.data.api.SportApi
import com.demox.feature.main.domain.repository.SportRepository
import javax.inject.Inject

class SportRepositoryImpl @Inject constructor(

    private val sportApi: SportApi
): SportRepository {


    override suspend fun getTraining(trainingId: Long) {
        val response = sportApi.getWeatherData(trainingId)
    }


}