package com.example.tmdb.ui.screen.movietv

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.tmdb.ui.components.TitleText
import com.example.tmdb.ui.screen.movietvsimilar.MovieTvSimilarScreen
import com.example.tmdb.ui.screen.movietvsimilar.MovieTvSimilarViewModel
import com.example.tmdb.ui.screen.mylist.MyListViewModel
import com.example.tmdb.ui.screen.platform.MovieTvPlatformScreen
import com.example.tmdb.ui.screen.platform.MovieTvPlatformViewModel
import com.example.tmdb.ui.screen.trailer.MoviTvTrailerViewModel
import com.example.tmdb.ui.screen.trailer.TrailerPlayer

object MovieTvDetailRoute {
    const val pattern = "movietvdetail/{id}/{isMovie}"

    fun create(id: Int, isMovie: Boolean): String = "movietvdetail/$id/$isMovie"
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun MovieTvDetailScreen(
    navController: NavController,
    id: Int,
    isMovie: Boolean,
    myListViewModel: MyListViewModel = hiltViewModel(),
    movieTvViewModel: MovieTvViewModel = hiltViewModel(),
    movieTvSimilarViewModel: MovieTvSimilarViewModel = hiltViewModel(),
    movieTvPlatformViewModel: MovieTvPlatformViewModel = hiltViewModel(),
    movieTvTrailerViewModel: MoviTvTrailerViewModel = hiltViewModel()
) {
    val imageBaseURL = "https://image.tmdb.org/t/p/w500"
    val movieTvDetailState = movieTvViewModel.getMovieTvDetailState(id)
    val movieTvDetail by movieTvDetailState.collectAsState()
    val movieTvSimilar = movieTvSimilarViewModel.movieTvSimilar.value
    val movieTvPlatform = movieTvPlatformViewModel.movieTvPlatform.value
    val movieTvTrailer = movieTvTrailerViewModel.movieTvTrailer.value
    var currentTrailerIndex by remember(movieTvTrailer) {
        mutableStateOf(movieTvTrailer.size - 1)
    }
    val selectedTrailer = movieTvTrailer.getOrNull(currentTrailerIndex)
    var trailerCheck by remember(movieTvTrailer) { mutableStateOf(true) }
    val isInList = myListViewModel.myList.value.any { it.movieTvId == id }

    LaunchedEffect(id, isMovie) {
        movieTvViewModel.fetchMovieTvDetail(id, isMovie)
        movieTvSimilarViewModel.fetchMovieTvDetail(id, isMovie)
        movieTvPlatformViewModel.fetchMovieTvPlatform(id, isMovie)
        movieTvTrailerViewModel.fetchMovieTvTrailer(id, isMovie)
        myListViewModel.getMyList()
    }

    Scaffold(
        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = { navController.popBackStack() }) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                }
                TitleText(
                    text = if (isMovie) "Movie Details" else "Series Details",
                    modifier = Modifier.weight(1f)
                )
                IconButton(
                    onClick = {
                        if (isInList) {
                            myListViewModel.removeList(id)
                            navController.popBackStack()
                        } else {
                            myListViewModel.addList(
                                id = id,
                                overview = movieTvDetail?.overview,
                                poster_path = movieTvDetail?.poster_path,
                                premire_date = movieTvDetail?.release_date
                                    ?: movieTvDetail?.first_air_date,
                                movieTvName = movieTvDetail?.title ?: movieTvDetail?.name,
                                media_type = if (isMovie) "movie" else "tv"
                            )
                        }
                    }
                ) {
                    Icon(
                        imageVector = if (isInList) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                        contentDescription = if (isInList) "Remove from My List" else "Add to My List"
                    )
                }
            }
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(innerPadding),
            contentPadding = PaddingValues(bottom = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            item {
                if (selectedTrailer != null && trailerCheck) {
                    TrailerPlayer(
                        trailer = selectedTrailer,
                        onPlaybackError = {
                            if (currentTrailerIndex < movieTvTrailer.size - 1) {
                                currentTrailerIndex++
                            } else {
                                trailerCheck = false
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(250.dp)
                    )
                } else {
                    AsyncImage(
                        model = "$imageBaseURL${movieTvDetail?.poster_path}",
                        contentDescription = movieTvDetail?.title ?: movieTvDetail?.name,
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(4f / 5f)
                    )
                }
            }
            item {
                Column(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
                    TitleText(
                        text = movieTvDetail?.let { detail ->
                            "${if (isMovie) "MOVIE" else "TV SERIES"}\n${detail.title ?: detail.name}"
                        },
                        modifier = Modifier.fillMaxWidth()
                    )
                    movieTvDetail?.overview?.let { Text(text = it) }
                    movieTvDetail?.genres
                        ?.takeIf { it.isNotEmpty() }
                        ?.joinToString { it.name }
                        ?.let { genres ->
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "Genres: $genres",
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onBackground
                            )
                        }
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "Premiere Date: ${movieTvDetail?.release_date ?: movieTvDetail?.first_air_date}",
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }
            }
            item {
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    items(movieTvPlatform) { platform ->
                        MovieTvPlatformScreen(platform)
                    }
                }
            }
            item {
                Text(
                    text = "Recommendations",
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp),
                    style = MaterialTheme.typography.titleMedium
                )
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    items(movieTvSimilar) { similar ->
                        MovieTvSimilarScreen(
                            movieTvSimilars = similar,
                            onClick = {
                                val similarIsMovie = when (similar.media_type) {
                                    "movie" -> true
                                    "tv" -> false
                                    else -> isMovie
                                }
                                navController.navigate(
                                    MovieTvDetailRoute.create(similar.id, similarIsMovie)
                                )
                            }
                        )
                    }
                }
            }
        }
    }
}
