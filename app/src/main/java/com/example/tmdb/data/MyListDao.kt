package com.example.tmdb.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface MyListDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertList(myList: MyList)

    @Query("SELECT * FROM my_list")
    fun getAllMovies(): Flow<List<MyList>>

    @Query("DELETE FROM my_list WHERE movieTvId = :movieTvId AND userId = :userId")
    suspend fun deleteList(movieTvId: Int,userId: Int)
}