package com.example.tmdb.ui.screen.movie

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.example.tmdb.data.PopularMovies
import com.example.tmdb.service.BasePagingSource
import com.example.tmdb.service.PagingWrapper
import com.example.tmdb.service.PopularMovieAPI
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

@HiltViewModel
class PopularMovieViewModel @Inject constructor(private val popularMovieAPI: PopularMovieAPI) : ViewModel(){

    val popularMovieList: Flow<PagingData<PopularMovies>> = Pager(
        config = PagingConfig(
            pageSize = 20,
            enablePlaceholders = false
        ),
        pagingSourceFactory = {
            BasePagingSource(
                fetchData = { page ->
                    val response = popularMovieAPI.getDataMovie(page)
                    PagingWrapper(
                        items = response.results,
                        totalPages = response.total_pages
                    )
                },
                getId = { movie -> movie.id }
            )
        }
    ).flow.cachedIn(viewModelScope)
}