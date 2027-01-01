package com.example.tmdb.data

data class MovieTvDetail(
    val id: Int,
    val title: String?,
    val name: String?,
    val overview: String,
    val poster_path: String?,
    val release_date: String?,
    val first_air_date: String?,
    val media_type: String?,
    val genres: List<MovieTvGenre> = emptyList()
)

data class MovieTvGenre(
    val id: Int,
    val name: String
)
