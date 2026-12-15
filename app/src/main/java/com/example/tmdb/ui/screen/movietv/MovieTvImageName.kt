package com.example.tmdb.ui.screen.movietv

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.tmdb.ui.components.TitleText

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun MovieTvImageName(
    id: Int,
    isMovie: Boolean,
    navController: NavController,
    movieTvViewModel: MovieTvViewModel = hiltViewModel()
) {
    val imageBaseURL = "https://image.tmdb.org/t/p/w500"
    val movieTvDetailState = movieTvViewModel.getMovieTvDetailState(id)
    val movieTvDetail by movieTvDetailState.collectAsState()

    LaunchedEffect(id, isMovie) {
        movieTvViewModel.fetchMovieTvDetail(id, isMovie)
    }

    Column(
        modifier = Modifier
            .width(170.dp)
            .clickable {
                navController.navigate(MovieTvDetailRoute.create(id, isMovie))
            },
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Spacer(modifier = Modifier.padding(20.dp))
        AsyncImage(
            model = "$imageBaseURL${movieTvDetail?.poster_path}",
            contentDescription = movieTvDetail?.title ?: movieTvDetail?.name,
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(4f / 5f)
        )
        Spacer(modifier = Modifier.padding(10.dp))
        TitleText(
            text = movieTvDetail?.title ?: movieTvDetail?.name,
            modifier = Modifier.fillMaxWidth()
        )
    }
}
