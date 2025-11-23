package com.demox.presentation.ui.main

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.demox.core.presentation.ui.AlertDialog
import com.demox.presentation.ui.main.models.MainScreenContract

@Composable
fun MainScreen(navController: NavHostController) {
    val viewModel: MainScreenViewModel = hiltViewModel()
    val screenState by viewModel.viewStates().collectAsState()


        MainScreenContent(
            screenState = screenState,
            eventHandler = viewModel::obtainEvent)
}

@Composable
fun MainScreenContent(
    screenState: MainScreenContract.State,
    eventHandler: (MainScreenContract.Event) -> Unit,
    ){

        Scaffold(
            modifier = Modifier.fillMaxSize()
        ) { paddingValues ->
            Box(modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center){
                if (screenState.loading){
                    CircularProgressIndicator()
                }else {
                    SearchTrainingUI(
                        screenState = screenState,
                        eventHandler = eventHandler
                    )
                }

            }


        }

        if (screenState.showError){
            AlertDialog(message = screenState.error.toString(),
                closeDialog = {eventHandler(MainScreenContract.Event.ShowError(show = false,error = null)) })
        }
    }

@Composable
fun SearchTrainingUI(
    screenState: MainScreenContract.State,
    eventHandler: (MainScreenContract.Event) -> Unit,
){

    Column(
        modifier = Modifier.padding(horizontal = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Интервальные тренировки", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(10.dp))
        Text("Введите ID тренировки для начала", style = MaterialTheme.typography.bodyMedium, color = Color.Gray)
        Spacer(modifier = Modifier.height(10.dp))
        OutlinedTextField(
            modifier = Modifier.fillMaxWidth(),
            value = screenState.searchText,
            label = {
                if (screenState.searchText.isEmpty()){
                    Text("Введите ID")
                }
            },
            onValueChange = {
              eventHandler(
                  MainScreenContract.Event.ChangeSearchText(it)
              )
            }
        )
        Spacer(modifier = Modifier.height(10.dp))
        Button(
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Color.Black),
            onClick = {
                eventHandler(
                    MainScreenContract.Event.SearchTraining()
                )
            }
        ) {
            Text("Загрузить", color = Color.White)
        }
    }

}
