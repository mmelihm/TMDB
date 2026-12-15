package com.example.tmdb.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query

@Dao
interface UserDao {
    @Insert
    suspend fun insertUser(user: User): Long

    @Delete
    suspend fun deleteUser(user: User)

    @Query("SELECT * FROM users WHERE email =:email")
    suspend fun register(email: String): User?

    @Query("SELECT * FROM users WHERE email= :email AND password= :password")
    suspend fun login(email: String,password: String): User?
}