package com.example.tmdb.ui.screen.serie

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.example.tmdb.data.PopularSeries
import com.example.tmdb.ui.screen.movietv.MovieTvImageName

@Composable
fun PopularSerieScreen(serie: PopularSeries, navController: NavController) {
    MovieTvImageName(
        id = serie.id,
        isMovie = false,
        navController = navController
    )
}