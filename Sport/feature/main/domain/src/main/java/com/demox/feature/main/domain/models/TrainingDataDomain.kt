package com.demox.feature.main.domain.models

data class TrainingDataDomain(
    val intervals: List<IntervalTrainingDataDomain>,
    val timerId: Int,
    val title: String,
    val totalTime: Int
)
