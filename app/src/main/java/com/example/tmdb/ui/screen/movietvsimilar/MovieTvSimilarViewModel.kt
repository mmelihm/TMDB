package com.example.tmdb.ui.screen.movietvsimilar

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tmdb.data.MovieTvSimilars
import com.example.tmdb.service.MovieTvSimilarAPI
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.collections.filter

@HiltViewModel
class MovieTvSimilarViewModel @Inject constructor(private val movieTvSimilarAPI: MovieTvSimilarAPI) : ViewModel(){

    val movieTvSimilar = mutableStateOf<List<MovieTvSimilars>>(listOf())
    var media_type = ""
    fun fetchMovieTvDetail(id: Int, isMovie: Boolean) {
        viewModelScope.launch {
            try {
                val result = if (isMovie) {
                    media_type = "movie"
                    movieTvSimilarAPI.getMovieSimilar(id)
                } else {
                    media_type = "tv"
                    movieTvSimilarAPI.getTvSimilar(id)
                }
                movieTvSimilar.value = result.results.filter { it.poster_path != null }
            } catch (e: Exception) {
                movieTvSimilar.value = emptyList()
            }
        }
    }
}