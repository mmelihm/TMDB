package com.example.tmdb.service

import com.example.tmdb.data.MovieTvPlatform
import retrofit2.http.GET
import retrofit2.http.Path

interface MovieTvPlatformAPI {
    @GET("3/movie/{id}/watch/providers")
    suspend fun getMoviePlatform(
        @Path("id") id: Int
    ) : MovieTvPlatform

    @GET("3/tv/{id}/watch/providers")
    suspend fun getTvPlatform(
        @Path("id") id: Int
    ) : MovieTvPlatform
}