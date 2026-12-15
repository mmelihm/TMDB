package com.example.tmdb.service

import com.example.tmdb.data.PopularMovie
import retrofit2.http.GET
import retrofit2.http.Query

interface PopularMovieAPI {

    @GET("3/movie/popular")
    suspend fun getDataMovie(
        @Query("page") page: Int
    ) : PopularMovie
}