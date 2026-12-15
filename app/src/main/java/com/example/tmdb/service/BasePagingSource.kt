package com.example.tmdb.service

import androidx.paging.PagingSource
import androidx.paging.PagingState

data class PagingWrapper<T>(
    val items: List<T>,
    val totalPages: Int
)
class BasePagingSource<T : Any>(
    private val fetchData: suspend (Int) -> PagingWrapper<T>,
    private val getId: ((T) -> Int)? = null
) : PagingSource<Int, T>() {

    private val seenIds = mutableSetOf<Int>()

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, T> {
        return try {
            val currentPage = params.key ?: 1

            if (currentPage == 1) {
                seenIds.clear()
            }

            val response = fetchData(currentPage)

            val uniqueItems = if (getId != null) {
                response.items.filter { item ->
                    val id = getId.invoke(item)
                    seenIds.add(id)
                }
            } else {
                response.items
            }

            val nextKey = if (currentPage < response.totalPages) currentPage + 1 else null

            LoadResult.Page(
                data = uniqueItems,
                prevKey = if (currentPage == 1) null else currentPage - 1,
                nextKey = nextKey
            )
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, T>): Int? {
        return state.anchorPosition?.let { anchorPosition ->
            val anchorPage = state.closestPageToPosition(anchorPosition)
            anchorPage?.prevKey?.plus(1) ?: anchorPage?.nextKey?.minus(1)
        }
    }
}