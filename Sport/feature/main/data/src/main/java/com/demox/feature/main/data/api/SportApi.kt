package com.demox.feature.main.data.api


import com.demox.feature.main.data.models.Training
import retrofit2.http.GET
import retrofit2.http.Path


interface SportApi {

    @GET("api/v2/interval-timers/{id}")
    suspend fun getTrainingData(
        @Path("id") key: Long
    ): Training
}