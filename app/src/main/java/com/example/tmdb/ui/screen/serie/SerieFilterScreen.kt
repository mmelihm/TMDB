package com.example.tmdb.ui.screen.serie

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.example.tmdb.data.SerieFilters
import com.example.tmdb.ui.screen.movietv.MovieTvImageName

@Composable
fun SerieFilterScreen(serieFilters: SerieFilters, navController: NavController){
    MovieTvImageName(
        id = serieFilters.id,
        isMovie = false,
        navController = navController
    )
}