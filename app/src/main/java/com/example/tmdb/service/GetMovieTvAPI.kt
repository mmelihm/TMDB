package com.example.tmdb.service

import com.example.tmdb.data.MovieTvDetail
import retrofit2.http.GET
import retrofit2.http.Path

interface GetMovieTvAPI {
    @GET("3/movie/{id}")
    suspend fun getMovieDetail(
        @Path("id") id: Int
    ): MovieTvDetail

    @GET("3/tv/{id}")
    suspend fun getTvDetail(
        @Path("id") id: Int
    ): MovieTvDetail
}