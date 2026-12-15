package com.example.tmdb.ui.screen.search

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.example.tmdb.data.Trends
import com.example.tmdb.ui.screen.movietv.MovieTvImageName

@Composable
fun TrendScreen(trends: Trends, navController: NavController) {
    MovieTvImageName(
        id = trends.id,
        isMovie = trends.media_type == "movie",
        navController = navController
    )
}