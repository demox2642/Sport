package com.demox.feature.main.data.models

import com.demox.feature.main.domain.models.IntervalTrainingDataDomain
import com.demox.feature.main.domain.models.TrainingDataDomain

data class Training(
    val timer: Timer
)


fun Training.toTrainingDataDomain()= TrainingDataDomain(
    intervals = timer.intervals.map { it.toIntervalTrainingDataDomain() },
    timerId = timer.timer_id,
    title = timer.title,
    totalTime = timer.total_time
)

private fun Interval.toIntervalTrainingDataDomain() = IntervalTrainingDataDomain(
    time = this.time,
    title = this.title
)