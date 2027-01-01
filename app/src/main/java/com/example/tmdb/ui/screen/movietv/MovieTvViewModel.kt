package com.example.tmdb.ui.screen.movietv

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tmdb.data.MovieTvDetail
import com.example.tmdb.service.GetMovieTvAPI
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class MovieTvViewModel @Inject constructor(private val getMovieTvAPI: GetMovieTvAPI): ViewModel(){

    private val _movieTvDetails = mutableMapOf<Int, MutableStateFlow<MovieTvDetail?>>()
    fun getMovieTvDetailState(id: Int): StateFlow<MovieTvDetail?> {
        return _movieTvDetails.getOrPut(id) { MutableStateFlow(null) }
    }
    fun fetchMovieTvDetail(id: Int, isMovie: Boolean) {
        val movieTvDetail = _movieTvDetails.getOrPut(id) { MutableStateFlow(null) }
        var media_type = ""
        viewModelScope.launch {
            try {
                val result = if (isMovie) {
                    media_type = "movie"
                    getMovieTvAPI.getMovieDetail(id)
                } else {
                    media_type = "tv"
                    getMovieTvAPI.getTvDetail(id)
                }

                movieTvDetail.value = MovieTvDetail(
                    id = result.id,
                    title = result.title,
                    overview = result.overview,
                    poster_path = result.poster_path,
                    release_date = result.release_date,
                    media_type = media_type,
                    name = result.name,
                    first_air_date = result.first_air_date,
                    genres = result.genres
                )
            } catch (e: Exception) {
                movieTvDetail.value = null
            }
        }
    }
}