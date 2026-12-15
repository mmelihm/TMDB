package com.example.tmdb.ui.screen.serie

import com.example.tmdb.data.TopSeries
import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.example.tmdb.ui.screen.movietv.MovieTvImageName

@Composable
fun TopSerieScreen(serie: TopSeries, navController: NavController) {
    MovieTvImageName(
        id = serie.id,
        isMovie = false,
        navController = navController
    )
}