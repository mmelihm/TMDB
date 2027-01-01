package com.example.tmdb.ui.screen.serie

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
import com.example.tmdb.data.PopularSeries
import com.example.tmdb.data.SerieFilters
import com.example.tmdb.data.TopSeries
import com.example.tmdb.ui.components.ExitHome
import com.example.tmdb.ui.components.LoadingImage
import com.example.tmdb.ui.components.TitleText
import com.example.tmdb.ui.components.NavigateScreen
import com.example.tmdb.ui.components.handlePagingLoadState

@Composable
fun SeriesScreen(
    navController: NavController,
    populerSerieViewModel: PopulerSerieViewModel = hiltViewModel(),
    topSerieViewModel: TopSerieViewModel = hiltViewModel(),
    serieFilterViewModel: SerieFilterViewModel = hiltViewModel()
){

    val popularSerie: LazyPagingItems<PopularSeries> = populerSerieViewModel.popularSerieList.collectAsLazyPagingItems()
    val topSerie: LazyPagingItems<TopSeries> = topSerieViewModel.topSerieList.collectAsLazyPagingItems()
    var clickCheck by rememberSaveable { mutableStateOf(false) }
    val filteredseries: LazyPagingItems<SerieFilters> = serieFilterViewModel.seriefilterlist.collectAsLazyPagingItems()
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
                TitleText(text = "Series", modifier = Modifier)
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
            val loadcheck = popularSerie.loadState.refresh is LoadState.Loading || topSerie.loadState.refresh is LoadState.Loading || filteredseries.loadState.refresh is LoadState.Loading
            if (loadcheck){
                LoadingImage()
            } else {
                LazyColumn(state = listState) {
                    item {
                        SerieFilterButtons(
                            serieFilterViewModel = serieFilterViewModel,
                            clickCheck = { clickCheck = true })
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
                                            count = filteredseries.itemCount
                                        ) { index ->
                                            val serie = filteredseries[index]
                                            if (serie != null) {
                                                SerieFilterScreen(serie, navController)
                                            }
                                        }
                                        handlePagingLoadState(filteredseries)
                                    }
                                }
                            }
                            Spacer(modifier = Modifier.padding(10.dp))
                        } else {
                            Box(modifier = Modifier.fillMaxWidth()) {
                                Spacer(modifier = Modifier.padding(20.dp))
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
                            Spacer(modifier = Modifier.padding(20.dp))
                            Box(modifier = Modifier.fillMaxWidth()) {
                                TitleText("Top Rated Series", modifier = Modifier)
                                LazyRow(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    contentPadding = PaddingValues(horizontal = 16.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    items(
                                        count = topSerie.itemCount
                                    ) { index ->
                                        val serie = topSerie[index]
                                        if (serie != null) {
                                            TopSerieScreen(serie = serie, navController = navController)
                                        }
                                    }
                                    handlePagingLoadState(topSerie)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}