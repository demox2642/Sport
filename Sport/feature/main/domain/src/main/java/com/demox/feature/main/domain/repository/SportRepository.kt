package com.demox.feature.main.domain.repository

interface SportRepository {
    suspend fun getTraining(trainingId:Long)

}