package com.test.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.test.app.ui.navigation.Screen
import com.test.app.ui.screens.ResultScreen
import com.test.app.ui.screens.SumScreen
import com.test.app.ui.theme.TestAppTheme
import com.test.app.ui.viewmodel.SumViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TestAppTheme {
                AsyncSumApp()
            }
        }
    }
}

@Composable
fun AsyncSumApp() {
    val navController = rememberNavController()
    val viewModel: SumViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = Screen.Result.route,
        modifier = Modifier.fillMaxSize()
    ) {
        composable(Screen.Result.route) {
            ResultScreen(
                viewModel = viewModel,
                onNavigateToSum = {
                    navController.navigate(Screen.Sum.route)
                }
            )
        }
        composable(Screen.Sum.route) {
            SumScreen(
                viewModel = viewModel,
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
