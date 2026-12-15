package com.example.tmdb.service

import com.example.tmdb.data.Search
import retrofit2.http.GET
import retrofit2.http.Query

interface SearchAPI {

    @GET("3/search/multi")
    suspend fun getSearch(
        @Query("query") query: String,
        @Query("page") page: Int
    ): Search
}