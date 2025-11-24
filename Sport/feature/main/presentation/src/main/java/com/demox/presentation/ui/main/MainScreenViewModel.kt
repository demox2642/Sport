package com.demox.presentation.ui.main

import android.util.Log
import androidx.lifecycle.viewModelScope
import com.demox.feature.main.domain.usecase.GetTrainingDataUseCase
import com.demox.presentation.models.IntervalData
import com.demox.presentation.ui.main.models.MainScreenContract
import com.demox.presentation.vm.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.supervisorScope
import javax.inject.Inject

@HiltViewModel
class MainScreenViewModel @Inject constructor(
    private val getTrainingDataUseCase: GetTrainingDataUseCase
): BaseViewModel<MainScreenContract.State, MainScreenContract.Effect, MainScreenContract.Event>(initialState = MainScreenContract.State()) {

    private val coroutineExceptionHandler =
        CoroutineExceptionHandler { coroutineContext, exception ->

            Log.e("MainScreenViewModel","ERROR: $exception")
            obtainEvent(MainScreenContract.Event.ShowError(
                show = true,
                error = exception.toString()
            ))
        }


    override fun obtainEvent(viewEvent: MainScreenContract.Event) {
        when(viewEvent){

            is MainScreenContract.Event.ShowError -> {
                viewState = viewState.copy(error = viewEvent.error, showError = viewEvent.show, loading = false)
            }
            is MainScreenContract.Event.HiddenError->{
                viewState = viewState.copy(error = viewEvent.error, showError = viewEvent.show, loading = false)
            }

            is MainScreenContract.Event.ChangeLoadingState -> {
                viewState = viewState.copy(loading = viewEvent.loadingState)
            }

            is MainScreenContract.Event.SearchTraining -> {
                searchTraining()
            }
            is MainScreenContract.Event.ChangeSearchText -> {
                viewState = viewState.copy(searchText = viewEvent.searchText)
            }

            is MainScreenContract.Event.OpenTrainingScreen ->    setEffect {
                Log.e("MainScreenViewModel","MainScreenContract.Event.OpenTrainingScreen")
                MainScreenContract.Effect.OpenTraining(
                    intervals = viewEvent.intervals,
                    timerId = viewEvent.timerId,
                    title = viewEvent.title,
                    totalTime = viewEvent.totalTime
                )
            }
        }
    }

    private fun searchTraining(){

        viewModelScope.launch(Dispatchers.IO) {
            supervisorScope {
                launch(coroutineExceptionHandler) {
                    obtainEvent( MainScreenContract.Event.ChangeLoadingState(true))
                    getTrainingDataUseCase.getTraining(viewState.searchText.toLong()).collect { trening->



                        obtainEvent(MainScreenContract.Event.OpenTrainingScreen(
                            intervals = trening.intervals.map { IntervalData(
                                time = it.time,
                                title = it.title
                            ) },
                            timerId = trening.timerId,
                            title = trening.title,
                            totalTime = trening.totalTime
                        ))
                        obtainEvent( MainScreenContract.Event.ChangeLoadingState(false))
                    }


                }
            }
        }
    }

}