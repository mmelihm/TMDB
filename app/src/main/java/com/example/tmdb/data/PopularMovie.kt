package com.example.tmdb.data

data class PopularMovie(
    val page: Int,
    val results: List<PopularMovies>,
    val total_pages: Int,
    val total_results: Int
)
data class PopularMovies(
    val id: Int,
    val overview: String,
    val poster_path: String?,
    val title: String?,
    val release_date: String
)