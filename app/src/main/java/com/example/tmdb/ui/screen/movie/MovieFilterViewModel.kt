package com.example.tmdb.ui.screen.movie

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.example.tmdb.data.MovieFilters
import com.example.tmdb.service.BasePagingSource
import com.example.tmdb.service.MovieFilterAPI
import com.example.tmdb.service.PagingWrapper
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import javax.inject.Inject

@HiltViewModel
class MovieFilterViewModel @Inject constructor(
    private val movieFilterAPI: MovieFilterAPI
) : ViewModel() {

    private val _selectedGenreId = MutableStateFlow<Int?>(null)

    fun updateGenre(genreId: Int) {
        _selectedGenreId.value = genreId
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    val moviefilterlist: Flow<PagingData<MovieFilters>> = _selectedGenreId
        .flatMapLatest { genreId ->
            Pager(
                config = PagingConfig(
                    pageSize = 20,
                    enablePlaceholders = false
                ),
                pagingSourceFactory = {
                    BasePagingSource(
                        fetchData = { page ->
                            if (genreId == null) {
                                PagingWrapper(
                                    items = emptyList(),
                                    totalPages = 0
                                )
                            } else {
                                val response = movieFilterAPI.getMovieFilter(genreId, page)
                                PagingWrapper(
                                    items = response.results,
                                    totalPages = response.total_pages
                                )
                            }
                        },
                        getId = { movie -> movie.id }
                    )
                }
            ).flow
        }
        .cachedIn(viewModelScope)
}