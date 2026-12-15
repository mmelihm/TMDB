package com.example.tmdb.service

import com.example.tmdb.data.SerieFilter
import retrofit2.http.GET
import retrofit2.http.Query

interface SerieFilterAPI {
    @GET("3/discover/tv")
    suspend fun getSerieFilter(
        @Query("with_genres") with_genres: Int,
        @Query("page") page: Int
    ): SerieFilter
}