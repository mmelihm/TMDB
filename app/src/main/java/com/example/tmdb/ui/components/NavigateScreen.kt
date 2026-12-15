package com.example.tmdb.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmarks
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Tv
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.navigation.NavController

@Composable
fun NavigateScreen(
    navController: NavController,
    onSearchDoubleClick: (() -> Unit)? = null
) {
    var lastClickTime by remember { mutableStateOf(0L) }
    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surface
    ) {
        NavigationBarItem(
            icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
            label = { Text("Home") },
            selected = false,
            onClick = {
                navController.navigate("homescreen"){
                    popUpTo(0) { inclusive = true }
                }
            }
        )
        NavigationBarItem(
            icon = { Icon(Icons.Filled.Tv, contentDescription = "Series") },
            label = { Text("Series") },
            selected = false,
            onClick = {
                navController.navigate("seriesscreen") {
                    popUpTo(0) { inclusive = true }
                }
            }
        )
        NavigationBarItem(
            icon = { Icon(Icons.Filled.Search, contentDescription = "Search") },
            label = { Text("Search") },
            selected = false,
            onClick = {
                val currentTime = System.currentTimeMillis()
                if (currentTime - lastClickTime < 400) {
                    if (navController.currentDestination?.route == "searchscreen") {
                        onSearchDoubleClick?.invoke()
                    }
                } else {
                    if (navController.currentDestination?.route != "searchscreen") {
                        navController.navigate("searchscreen") {
                            popUpTo(0) { inclusive = true }
                        }
                    }
                }
                lastClickTime = currentTime
            }
        )
        NavigationBarItem(
            icon = { Icon(Icons.Filled.Movie , contentDescription = "Movie") },
            label = { Text("Movie") },
            selected = false,
            onClick = {
                navController.navigate("moviesscreen"){
                popUpTo(0) { inclusive = true }
            }
            }
        )
        NavigationBarItem(
            icon = { Icon(Icons.Filled.Bookmarks, contentDescription = "My List") },
            label = { Text("My List") },
            selected = false,
            onClick = {
                navController.navigate("mylistscreen") {
                    popUpTo(0) { inclusive = true }
                }
            }
        )
    }
}
