package com.example.customComposeLayout.benchmark

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

class BenchmarkActivity : ComponentActivity() {
    @OptIn(ExperimentalComposeUiApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            MaterialTheme {
                val navController = rememberNavController()


                NavHost(navController,startDestination = "Home"){
                    composable("Home"){
                        HomeScreen(navController)
                    }
//                    composable("Details"){
//                        DetailsScreen(null)
//                    }

                    composable(
                        route = "Details?text={title}",
                        arguments = listOf(
                            navArgument("title") {
                                type = NavType.StringType
                                defaultValue = ""
                            }
                        )
                    ) { backStackEntry ->
                        val text = backStackEntry.arguments?.getString("title")?:""
                        DetailsScreen(text)
                    }
                }


            }}
    }
}