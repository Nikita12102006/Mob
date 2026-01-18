package com.example.podgotovkahtenie.ui.navigate

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.podgotovkahtenie.ui.FilmsScreen
import com.example.podgotovkahtenie.ui.auth.LoginScreen

@Composable
fun AppNavHost()
{
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {
        composable("login"){
            LoginScreen {
                navController.navigate("films"){
                    popUpTo("login"){inclusive = true}
                }
            }
        }
        composable("films")
        {
            FilmsScreen()
        }
    }
}