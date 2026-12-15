package com.example.tmdb.service

import com.example.tmdb.data.MoviTvTrailer
import retrofit2.http.GET
import retrofit2.http.Path

interface MoviTvTrailerAPI {
    @GET("3/movie/{id}/videos")
    suspend fun getMovieTrailer(
        @Path("id") id: Int
    ) : MoviTvTrailer

    @GET("3/tv/{id}/videos")
    suspend fun getTvTrailer(
        @Path("id") id: Int
    ) : MoviTvTrailer
}