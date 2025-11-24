package com.demox.presentation.ui.training_detail.models

import com.demox.presentation.models.IntervalData

class TrainingDetailContract {
    data class State(
        val intervals: List<IntervalData> = emptyList(),
        val timerId: Int = 0,
        val title: String = "",
        val totalTime: Int = 0,
        val loading: Boolean = true,
    )

    sealed class Effect {

    }

    sealed class Event {

        class SetDataScreen(
            val intervals: List<IntervalData>,
            val timerId: Int,
            val title: String,
            val totalTime: Int
        ): Event()
    }
}
