package com.example.tmdb.data

data class MovieTvSimilar(
    val page: Int,
    val results: List<MovieTvSimilars>,
    val total_pages: Int,
    val total_results: Int
)
data class MovieTvSimilars(
    val id: Int,
    val title: String?,
    val name: String?,
    val overview: String,
    val poster_path: String?,
    val release_date: String?,
    val first_air_date: String?,
    val media_type: String?
)