package com.example.tmdb.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.paging.LoadState
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import com.example.tmdb.data.PopularMovies
import com.example.tmdb.data.PopularSeries
import com.example.tmdb.ui.components.ExitHome
import com.example.tmdb.ui.components.LoadingImage
import com.example.tmdb.ui.components.NavigateScreen
import com.example.tmdb.ui.components.TitleText
import com.example.tmdb.ui.components.handlePagingLoadState
import com.example.tmdb.ui.screen.movie.PopularMovieScreen
import com.example.tmdb.ui.screen.serie.PopularSerieScreen
import com.example.tmdb.ui.screen.movie.PopularMovieViewModel
import com.example.tmdb.ui.screen.serie.PopulerSerieViewModel

@Composable
fun HomeScreen(
    navController: NavController,
    popularMovieViewModel: PopularMovieViewModel = hiltViewModel(),
    populerSerieViewModel: PopulerSerieViewModel = hiltViewModel()
) {
    val popularMovie: LazyPagingItems<PopularMovies> = popularMovieViewModel.popularMovieList.collectAsLazyPagingItems()
    val popularSerie: LazyPagingItems<PopularSeries> = populerSerieViewModel.popularSerieList.collectAsLazyPagingItems()
    val listState = rememberLazyListState()
    ExitHome(navController)
    Scaffold(
        topBar = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding(),
                contentAlignment = Alignment.Center
            ) {
                TitleText(text = "Home", modifier = Modifier)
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
            val loadcheck = popularSerie.loadState.refresh is LoadState.Loading || popularMovie.loadState.refresh is LoadState.Loading
            if (loadcheck) {
                LoadingImage()
            } else {
                LazyColumn(state = listState) {
                    item {
                        Box(modifier = Modifier.fillMaxWidth()) {
                            TitleText(text = "Popular Movie", modifier = Modifier)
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
                    }
                    item {
                        Box(modifier = Modifier.fillMaxWidth()) {
                            TitleText(text = "Popular Series", modifier = Modifier)
                            Spacer(modifier = Modifier.padding(10.dp))
                            LazyRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                contentPadding = PaddingValues(horizontal = 16.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                items(
                                    count = popularSerie.itemCount
                                ) { index ->
                                    val serie = popularSerie[index]
                                    if (serie != null) {
                                        PopularSerieScreen(serie = serie, navController = navController)
                                    }
                                }
                                handlePagingLoadState(popularSerie)
                            }
                        }
                    }
                }
            }
        }
    }
}