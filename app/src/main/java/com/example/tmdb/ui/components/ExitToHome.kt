package com.example.tmdb.ui.components

import androidx.activity.compose.BackHandler
import androidx.compose.runtime.Composable
import androidx.navigation.NavController

@Composable
fun ExitHome(
    navController: NavController,
    clearBackStack: Boolean = true
) {
    BackHandler(enabled = true) {
        navController.navigate("homescreen") {

            if (clearBackStack) {
                popUpTo(0) {
                    inclusive = true
                }
            }
            launchSingleTop = true
        }
    }
}