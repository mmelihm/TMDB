package com.example.tmdb.ui.screen.movie

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.paging.LoadState
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import com.example.tmdb.data.MovieFilters
import com.example.tmdb.data.PopularMovies
import com.example.tmdb.data.TopMovies
import com.example.tmdb.ui.components.ExitHome
import com.example.tmdb.ui.components.LoadingImage
import com.example.tmdb.ui.components.TitleText
import com.example.tmdb.ui.components.NavigateScreen
import com.example.tmdb.ui.components.handlePagingLoadState

@Composable
fun MoviesScreen(
    navController: NavController,
    popularMovieViewModel: PopularMovieViewModel = hiltViewModel(),
    topMovieViewModel: TopMovieViewModel = hiltViewModel(),
    movieFilterViewModel: MovieFilterViewModel =hiltViewModel()
) {

    val popularMovie: LazyPagingItems<PopularMovies> =
        popularMovieViewModel.popularMovieList.collectAsLazyPagingItems()
    val topMovie: LazyPagingItems<TopMovies> =
        topMovieViewModel.topMovieList.collectAsLazyPagingItems()
    val filteredmovies: LazyPagingItems<MovieFilters> =
        movieFilterViewModel.moviefilterlist.collectAsLazyPagingItems()
    var clickCheck by rememberSaveable { mutableStateOf(false) }
    val listState = rememberLazyListState()
    val filteredGridState = rememberLazyGridState()

    ExitHome(navController)
    Scaffold(
        topBar = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding(),
                contentAlignment = Alignment.Center
            ) {
                TitleText(text = "Movies", modifier = Modifier)
            }
        },
        bottomBar = {
            NavigateScreen(navController)
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(color = MaterialTheme.colorScheme.background)
                .padding(innerPadding)
        ) {
            Spacer(modifier = Modifier.padding(10.dp))
            val loadcheck =
                popularMovie.loadState.refresh is LoadState.Loading || topMovie.loadState.refresh is LoadState.Loading || filteredmovies.loadState.refresh is LoadState.Loading
            if (loadcheck) {
                LoadingImage()
            } else {
                LazyColumn(state = listState) {
                    item {
                        MovieFilterButtons(
                            movieFilterViewModel = movieFilterViewModel,
                            clickCheck = { clickCheck = true }
                        )
                        if (clickCheck) {
                            Box(modifier = Modifier.fillMaxWidth()) {
                                Spacer(modifier = Modifier.padding(10.dp))
                                Column(modifier = Modifier.fillMaxWidth()) {
                                    LazyVerticalGrid(
                                        modifier = Modifier.height(700.dp),
                                        columns = GridCells.Fixed(2),
                                        state = filteredGridState,
                                        contentPadding = PaddingValues(10.dp),
                                        verticalArrangement = Arrangement.spacedBy(8.dp),
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        items(
                                            count = filteredmovies.itemCount
                                        ) { index ->
                                            val movie = filteredmovies[index]
                                            if (movie != null) {
                                                MovieFilterScreen(movie, navController)
                                            }
                                        }
                                    }
                                }
                            }
                            Spacer(modifier = Modifier.padding(10.dp))
                        } else {
                            Box(modifier = Modifier.fillMaxWidth()) {
                                Spacer(modifier = Modifier.padding(20.dp))
                                TitleText(text = "Popular Movies", modifier = Modifier)
                                Spacer(modifier = Modifier.padding(10.dp))
                                LazyRow(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    contentPadding = PaddingValues(horizontal = 16.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    items(
                                        count = popularMovie.itemCount
                                    ) { index ->
                                        val movie = popularMovie[index]
                                        if (movie != null) {
                                            PopularMovieScreen(movie = movie, navController = navController)
                                        }
                                    }
                                    handlePagingLoadState(popularMovie)
                                }
                            }
                            Spacer(modifier = Modifier.padding(20.dp))
                            Box(modifier = Modifier.fillMaxWidth()) {
                                TitleText("Top Rated Movies", modifier = Modifier)
                                LazyRow(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    contentPadding = PaddingValues(horizontal = 16.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    items(
                                        count = topMovie.itemCount
                                    ) { index ->
                                        val movie = topMovie[index]
                                        if (movie != null) {
                                            TopMovieScreen(movie = movie, navController = navController)
                                        }
                                    }
                                    handlePagingLoadState(topMovie)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}