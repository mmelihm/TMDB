package com.example.tmdb.ui.screen.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.example.tmdb.data.Searchs
import com.example.tmdb.service.BasePagingSource
import com.example.tmdb.service.PagingWrapper
import com.example.tmdb.service.SearchAPI
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import javax.inject.Inject

@HiltViewModel
class SearchViewModel @Inject constructor(
    private val searchAPI: SearchAPI
) : ViewModel() {
    private val _searchQuery = MutableStateFlow("")
    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }
    @OptIn(ExperimentalCoroutinesApi::class)
    val searchList: Flow<PagingData<Searchs>> = _searchQuery
        .flatMapLatest { query ->
            if (query.isEmpty()) {
                flowOf(PagingData.empty())
            } else {
                Pager(
                    config = PagingConfig(
                        pageSize = 20,
                        enablePlaceholders = false
                    ),
                    pagingSourceFactory = {
                        BasePagingSource(
                            fetchData = { page ->
                                val response = searchAPI.getSearch(query = query, page = page)
                                val searchlists = response.results.filter { result ->
                                    (result.media_type == "movie" || result.media_type == "tv") &&
                                            result.poster_path != null
                                }
                                PagingWrapper(
                                    items = searchlists,
                                    totalPages = response.total_pages
                                )
                            },
                            getId = { search -> search.id}
                        )
                    }
                ).flow
            }
        }
        .cachedIn(viewModelScope)
}