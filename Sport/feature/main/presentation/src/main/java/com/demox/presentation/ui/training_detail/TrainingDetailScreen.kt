package com.demox.presentation.ui.training_detail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.demox.presentation.models.TrainingData
import com.demox.presentation.ui.training_detail.models.TrainingDetail
import com.demox.presentation.ui.training_detail.models.TrainingDetailContract
import kotlinx.serialization.json.Json

@Composable
fun TrainingDetailScreen(navController: NavHostController,trainingData: TrainingData){
    val viewModel: TrainingDetailScreenViewModel = hiltViewModel()
    val decode =  Json.decodeFromString<TrainingDetail>(trainingData.trainingData)
    viewModel.obtainEvent(viewEvent = TrainingDetailContract.Event.SetDataScreen(
        intervals = decode.intervals,
        timerId = decode.timerId,
        title = decode.title,
        totalTime = decode.totalTime
    ))
    val screenState by viewModel.viewStates().collectAsState()
    TrainingDetailScreenContent(screenState = screenState, eventHandler = viewModel::obtainEvent )

}

@Composable
fun TrainingDetailScreenContent(
    screenState: TrainingDetailContract.State,
    eventHandler: (TrainingDetailContract.Event) -> Unit,
    ){
    Scaffold() {paddingValues->
        Column(modifier = Modifier.padding(paddingValues = paddingValues)
            .padding(horizontal = 10.dp)) {
            Row(modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center) {
                Text(screenState.title, style = MaterialTheme.typography.headlineMedium)
            }
            Spacer(modifier = Modifier.height(10.dp))
            Row(modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center) {
                Text("Общее время", style = MaterialTheme.typography.headlineSmall)
            }
            Spacer(modifier = Modifier.height(5.dp))
            Slider(
                value = screenState.totalTime.toFloat(),
                onValueChange = {  },
                enabled = false
            )
            Spacer(modifier = Modifier.height(5.dp))
            Row(modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center) {
                Text(screenState.totalTime.toString(), style = MaterialTheme.typography.headlineSmall)
            }

            screenState.intervals.forEach { intervalData ->
                IntervalTimeUI(
                    title = intervalData.title,
                    time = intervalData.time
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
        }
    }

}


@Composable
fun IntervalTimeUI(title: String, time: Int){
    Spacer(modifier = Modifier.height(10.dp))
    Row(modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center) {
        Text(title, style = MaterialTheme.typography.headlineSmall)
    }
    Spacer(modifier = Modifier.height(5.dp))
    Slider(
        value = time.toFloat(),
        onValueChange = {  },
        enabled = false
    )
    Spacer(modifier = Modifier.height(5.dp))
    Row(modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center) {
        Text(time.toString(), style = MaterialTheme.typography.headlineSmall)
    }
}