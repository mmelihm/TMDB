package com.example.tmdb.ui.screen.movie

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.example.tmdb.data.TopMovies
import com.example.tmdb.service.BasePagingSource
import com.example.tmdb.service.PagingWrapper
import com.example.tmdb.service.TopMovieAPI
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

@HiltViewModel
class TopMovieViewModel @Inject constructor(private val topMovieAPI: TopMovieAPI): ViewModel() {
    val topMovieList: Flow<PagingData<TopMovies>> = Pager(
        config = PagingConfig(
            pageSize = 20,
            enablePlaceholders = false
        ),
        pagingSourceFactory = {
            BasePagingSource(
                fetchData = { page ->
                    val response = topMovieAPI.getDataMovie(page)
                    PagingWrapper(
                        items = response.results,
                        totalPages = response.total_pages
                    )
                },
                getId = { movie -> movie.id}
            )
        }
    ).flow.cachedIn(viewModelScope)
}