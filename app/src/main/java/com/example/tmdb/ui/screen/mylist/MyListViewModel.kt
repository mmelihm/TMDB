package com.example.tmdb.ui.screen.mylist

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tmdb.data.MyList
import com.example.tmdb.data.MyListDao
import com.example.tmdb.ui.screen.CurrentUser
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MyListViewModel @Inject constructor(private val myListDao: MyListDao): ViewModel() {

    val myList = mutableStateOf<List<MyList>>(emptyList())
    fun addList(
        id: Int,
        overview: String?,
        poster_path: String?,
        premire_date: String?,
        movieTvName: String?,
        media_type: String?
    ){
        CurrentUser.currentUser?.let { user ->
            viewModelScope.launch {
                val item = MyList(
                    userId = user.userId,
                    movieTvId = id,
                    overview = overview,
                    poster_path = poster_path,
                    premire_date = premire_date,
                    movieTvName = movieTvName,
                    media_type = media_type
                )
                myListDao.insertList(item)
                getMyList()
            }
        }
    }

    fun removeList(id: Int){
        CurrentUser.currentUser?.let { user ->
            viewModelScope.launch {
                myListDao.deleteList(movieTvId = id, userId = user.userId)
                getMyList()
            }
        }
    }

    fun getMyList(){
        CurrentUser.currentUser?.let { user ->
            viewModelScope.launch {
                myListDao.getAllMovies().collect { lists ->
                    myList.value = lists.filter { it.userId == user.userId }
                }
            }
        }
    }
}