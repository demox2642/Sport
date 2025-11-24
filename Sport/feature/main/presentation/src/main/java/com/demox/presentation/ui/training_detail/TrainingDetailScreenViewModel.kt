package com.demox.presentation.ui.training_detail

import com.demox.presentation.ui.training_detail.models.TrainingDetailContract
import com.demox.presentation.vm.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject

@HiltViewModel
class TrainingDetailScreenViewModel @Inject constructor(

): BaseViewModel<TrainingDetailContract.State,TrainingDetailContract.Effect, TrainingDetailContract.Event>(initialState = TrainingDetailContract.State()) {
    override fun obtainEvent(viewEvent: TrainingDetailContract.Event) {
        when(viewEvent){
            is TrainingDetailContract.Event.SetDataScreen -> {
                viewState = viewState.copy(
                    intervals = viewEvent.intervals,
                    timerId = viewEvent.timerId,
                    title = viewEvent.title,
                    totalTime = viewEvent.totalTime,
                    loading = false,
                )
            }
        }
    }

}