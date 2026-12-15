package com.example.tmdb.ui.screen.search

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.example.tmdb.data.Searchs
import com.example.tmdb.ui.screen.movietv.MovieTvImageName

@Composable
fun UserSearchScreen(searchs: Searchs, navController: NavController) {
    MovieTvImageName(
        id = searchs.id,
        isMovie = searchs.media_type == "movie",
        navController = navController
    )
}
