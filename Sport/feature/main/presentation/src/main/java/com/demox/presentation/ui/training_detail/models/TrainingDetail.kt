package com.demox.presentation.ui.training_detail.models

import com.demox.presentation.models.IntervalData
import kotlinx.serialization.Serializable

@Serializable
data class TrainingDetail(
    val intervals: List<IntervalData>,
    val timerId: Int ,
    val title: String ,
    val totalTime: Int,
)
