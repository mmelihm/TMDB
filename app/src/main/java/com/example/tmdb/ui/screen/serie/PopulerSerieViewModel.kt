package com.example.tmdb.ui.screen.serie

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.example.tmdb.data.PopularSeries
import com.example.tmdb.service.BasePagingSource
import com.example.tmdb.service.PagingWrapper
import com.example.tmdb.service.PopulerSerieAPI
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

@HiltViewModel
class PopulerSerieViewModel @Inject constructor(private val populerSerieAPI: PopulerSerieAPI): ViewModel() {
    val popularSerieList: Flow<PagingData<PopularSeries>> = Pager(
        config = PagingConfig(
            pageSize = 20,
            enablePlaceholders = false
        ),
        pagingSourceFactory = {
            BasePagingSource(
                fetchData = { page ->
                    val response = populerSerieAPI.getDataSerie(page)
                    PagingWrapper(
                        items = response.results,
                        totalPages = response.total_pages
                    )
                },
                getId = { series -> series.id }
            )
        }
    ).flow.cachedIn(viewModelScope)
}