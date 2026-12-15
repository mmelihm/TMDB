package com.example.tmdb.data

data class MovieFilter(
    val page: Int,
    val results: List<MovieFilters>,
    val total_pages: Int,
    val total_results: Int
)
data class MovieFilters(
    val genre_ids: List<Int>,
    val id: Int,
    val overview: String,
    val poster_path: String,
    val title: String?,
    val release_date: String?
)
