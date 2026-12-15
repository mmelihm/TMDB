package com.example.tmdb.service

import com.example.tmdb.data.TopMovie
import retrofit2.http.GET
import retrofit2.http.Query

interface TopMovieAPI {

    @GET("3/movie/top_rated")
    suspend fun getDataMovie(
        @Query("page") page: Int
    ) : TopMovie
}