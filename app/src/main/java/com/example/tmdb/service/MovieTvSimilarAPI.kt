package com.example.tmdb.service

import com.example.tmdb.data.MovieTvSimilar
import retrofit2.http.GET
import retrofit2.http.Path

interface MovieTvSimilarAPI {
    @GET("3/movie/{id}/similar")
    suspend fun getMovieSimilar(
        @Path("id") id: Int
    ) : MovieTvSimilar

    @GET("3/tv/{id}/similar")
    suspend fun getTvSimilar(
        @Path("id") id: Int
    ) : MovieTvSimilar
}