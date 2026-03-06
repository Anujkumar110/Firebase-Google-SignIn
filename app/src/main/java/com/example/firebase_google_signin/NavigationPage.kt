package com.example.firebase_google_signin


import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController


@Composable
fun NavigationScreen() {

    val navController = rememberNavController()
    NavHost (navController, startDestination = "login") {
        composable ("login") { LoginScreen(navController) }
        composable ("register") { RegisterScreen(navController) }
        composable ("home") { HomeScreen(navController) }
    }
}