package com.example.tmdb.service

import com.example.tmdb.data.MovieFilter
import retrofit2.http.GET
import retrofit2.http.Query

interface MovieFilterAPI {
    @GET("3/discover/movie")
    suspend fun getMovieFilter(
        @Query("with_genres") with_genres: Int,
        @Query("page") page: Int
    ): MovieFilter
}