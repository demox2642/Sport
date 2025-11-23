package com.demox.presentation.ui.main.models


class MainScreenContract {
    data class State(
        val searchText:String ="",
        val loading: Boolean = false,
        val showError: Boolean = false,
        val error: String? = null,
    )

    sealed class Effect {

    }

    sealed class Event {
        class ShowError(
            val show: Boolean = true,
            val error: String? = null,
        ) : Event()

        class HiddenError(
            val show: Boolean = false,
            val error: String? = null,
        ) : Event()

        class ChangeLoadingState(
            val loadingState: Boolean,
        ) : Event()

        class SearchTraining : Event()

        class ChangeSearchText(
            val searchText: String
        ): Event()


    }
}