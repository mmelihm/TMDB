package com.example.tmdb.ui.screen.movie

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.example.tmdb.data.PopularMovies
import com.example.tmdb.ui.screen.movietv.MovieTvImageName

@Composable
fun PopularMovieScreen(movie: PopularMovies, navController: NavController) {
    MovieTvImageName(
        id = movie.id,
        isMovie = true,
        navController = navController
    )
}
