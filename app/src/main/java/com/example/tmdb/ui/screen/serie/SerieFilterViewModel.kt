package com.example.tmdb.ui.screen.serie

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.example.tmdb.data.SerieFilters
import com.example.tmdb.service.BasePagingSource
import com.example.tmdb.service.PagingWrapper
import com.example.tmdb.service.SerieFilterAPI
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import javax.inject.Inject

@HiltViewModel
class SerieFilterViewModel @Inject constructor(private val serieFilterAPI: SerieFilterAPI): ViewModel() {

    private val _selectedGenreId = MutableStateFlow<Int?>(null)

    fun updateGenre(genreId: Int) {
        _selectedGenreId.value = genreId
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    val seriefilterlist: Flow<PagingData<SerieFilters>> = _selectedGenreId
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
                                val response = serieFilterAPI.getSerieFilter(genreId, page)
                                PagingWrapper(
                                    items = response.results,
                                    totalPages = response.total_pages
                                )
                            }
                        },
                        getId = { serieFilters -> serieFilters.id}
                    )
                }
            ).flow
        }
        .cachedIn(viewModelScope)
}