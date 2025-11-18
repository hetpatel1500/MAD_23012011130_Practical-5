package com.example.mad_23012011130_practical_5

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.mad_23012011130_practical_5.Screen.LoginUI
import com.example.mad_23012011130_practical_5.Screen.RegisterUI

@Composable
fun AppNavigation(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = "login"
    ) {
        composable("login") {
            LoginUI(navController)
        }

        composable("register") {
            RegisterUI(navController)
        }
    }
}