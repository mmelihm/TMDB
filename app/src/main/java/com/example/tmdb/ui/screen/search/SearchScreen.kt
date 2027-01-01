package com.example.tmdb.ui.screen.search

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
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.paging.LoadState
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import com.example.tmdb.data.Searchs
import com.example.tmdb.data.Trends
import com.example.tmdb.ui.components.ExitHome
import com.example.tmdb.ui.components.LoadingImage
import com.example.tmdb.ui.components.TitleText
import com.example.tmdb.ui.components.NavigateScreen
@Composable
fun SearchScreen(
    navController: NavController,
    trendViewModel: TrendViewModel = hiltViewModel(),
    searchViewModel: SearchViewModel = hiltViewModel()
) {
    val trend: LazyPagingItems<Trends> = trendViewModel.trendList.collectAsLazyPagingItems()
    var searchQuery by rememberSaveable { mutableStateOf("") }
    val searchResults: LazyPagingItems<Searchs> = searchViewModel.searchList.collectAsLazyPagingItems()
    var iconClick by rememberSaveable { mutableStateOf(false) }

    val focusRequester = remember { FocusRequester() }
    val searchGridState = rememberLazyGridState()
    val trendGridState = rememberLazyGridState()

    ExitHome(navController)

    Scaffold(
        topBar = {
            Box(modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    TitleText(
                        text = "Search",
                        modifier = Modifier.weight(1f)
                    )
                    SearchTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        onSearchClick = { query ->
                            searchViewModel.updateSearchQuery(query)
                            iconClick = true
                        },
                        focusRequester = focusRequester
                    )
                }
            }
        },
        bottomBar = {
            NavigateScreen(
                navController = navController,
                onSearchDoubleClick = {
                    focusRequester.requestFocus()
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(color = MaterialTheme.colorScheme.background)
                .padding(innerPadding)
        ) {
            val loadcheck1 = trend.loadState.refresh is LoadState.Loading
            val loadcheck2 = searchResults.loadState.refresh is LoadState.Loading
            Column {
                Box(modifier = Modifier.fillMaxWidth()) {
                    Spacer(modifier = Modifier.padding(10.dp))
                    if (searchQuery.isNotEmpty() && iconClick) {
                        if (loadcheck2){
                            LoadingImage()
                        } else {
                            LazyVerticalGrid(
                                modifier = Modifier.height(700.dp),
                                columns = GridCells.Fixed(2),
                                state = searchGridState,
                                contentPadding = PaddingValues(10.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                items(
                                    count = searchResults.itemCount
                                ) { index ->
                                    val search = searchResults[index]
                                    if (search != null) {
                                        UserSearchScreen(search, navController)
                                    }
                                }
                            }
                        }
                    } else {
                        if (loadcheck1){
                            LoadingImage()
                        } else {
                            iconClick = false
                            LazyVerticalGrid(
                                modifier = Modifier.height(700.dp),
                                columns = GridCells.Fixed(2),
                                state = trendGridState,
                                contentPadding = PaddingValues(10.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                items(
                                    count = trend.itemCount
                                ) { index ->
                                    val trend = trend[index]
                                    if (trend != null) {
                                        TrendScreen(trend, navController)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
