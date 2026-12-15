package com.example.tmdb.data

data class TopMovie(
    val page: Int,
    val results: List<TopMovies>,
    val total_pages: Int,
    val total_results: Int
)
data class TopMovies(
    val id: Int,
    val overview: String,
    val poster_path: String,
    val title: String?,
    val release_date: String?
)