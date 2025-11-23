package com.demox.feature.main.data.api


import retrofit2.http.GET
import retrofit2.http.Path


interface SportApi {
    @GET("interval-timers/{id}")
    suspend fun getWeatherData(
        @Path("id") key: Long
    )
}