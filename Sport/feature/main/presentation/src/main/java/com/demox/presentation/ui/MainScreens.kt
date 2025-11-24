package com.demox.presentation.ui

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.demox.presentation.models.TrainingData
import com.demox.presentation.ui.main.MainScreen
import com.demox.presentation.ui.training_detail.TrainingDetailScreen


sealed class MainScreens(
    val route: String,
) {
    object MainScreen : MainScreens("main_screen")
}

fun NavGraphBuilder.mainNavScreens(navController: NavHostController) {
    composable(MainScreens.MainScreen.route) {
        MainScreen(
            navController
        )
    }

    composable<TrainingData> {backStackEntry ->
        val trainingData: TrainingData = backStackEntry.toRoute()
        TrainingDetailScreen(
            navController = navController,
            trainingData = trainingData
        )

    }


}