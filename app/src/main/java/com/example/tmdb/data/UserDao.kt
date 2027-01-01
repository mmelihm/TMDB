package com.example.tmdb.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

@Dao
interface UserDao {
    @Insert
    suspend fun insertUser(user: User): Long

    @Delete
    suspend fun deleteUser(user: User)

    @Update
    suspend fun updateUser(user: User)

    @Query("SELECT * FROM users WHERE email =:email")
    suspend fun getUserByEmail(email: String): User?

    @Query("SELECT * FROM users WHERE email= :email")
    suspend fun login(email: String): User?
}