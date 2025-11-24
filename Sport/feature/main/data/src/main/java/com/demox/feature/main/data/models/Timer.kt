package com.demox.feature.main.data.models

data class Timer(
    val intervals: List<Interval>,
    val timer_id: Int,
    val title: String,
    val total_time: Int
)