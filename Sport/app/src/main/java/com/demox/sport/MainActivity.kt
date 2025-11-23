package com.demox.sport

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.demox.presentation.ui.MainScreens
import com.demox.presentation.ui.mainNavScreens
import com.demox.sport.ui.theme.SportTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SportTheme {
                val navController = rememberNavController()

                Scaffold(
                    modifier = Modifier.fillMaxSize().systemBarsPadding(),
                ) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = MainScreens.MainScreen.route,
                        modifier = Modifier.padding(innerPadding),
                    ) {
                        mainNavScreens(navController)

                    }
                }
            }
        }
    }
}

