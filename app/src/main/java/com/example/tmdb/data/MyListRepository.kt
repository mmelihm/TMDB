package com.example.tmdb.data

interface MyListRepository {
    suspend fun insertList(myList: MyList)
}