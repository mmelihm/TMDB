package com.example.tmdb.ui.screen.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.example.tmdb.data.Trends
import com.example.tmdb.service.BasePagingSource
import com.example.tmdb.service.PagingWrapper
import com.example.tmdb.service.TrendAPI
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

@HiltViewModel
class TrendViewModel @Inject constructor(private val trendAPI: TrendAPI): ViewModel() {
    val trendList: Flow<PagingData<Trends>> = Pager(
        config = PagingConfig(
            pageSize = 20,
            enablePlaceholders = false
        ),
        pagingSourceFactory = {
            BasePagingSource(
                fetchData =  { page ->
                    val response = trendAPI.getTrend(page)
                    PagingWrapper(
                        items = response.results,
                        totalPages = response.total_pages
                    )
                },
                getId = { trend -> trend.id }
            )
        }
    ).flow.cachedIn(viewModelScope)
}