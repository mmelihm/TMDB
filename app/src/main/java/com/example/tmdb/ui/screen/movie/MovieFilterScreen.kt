package com.example.tmdb.ui.screen.movie

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.example.tmdb.data.MovieFilters
import com.example.tmdb.ui.screen.movietv.MovieTvImageName

@Composable
fun MovieFilterScreen(movieFilters: MovieFilters, navController: NavController){
    MovieTvImageName(
        id = movieFilters.id,
        isMovie = true,
        navController = navController
    )
}