package com.example.tmdb.data

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(tableName = "my_list",
    foreignKeys = [ForeignKey(
        entity = User::class,
        parentColumns = ["userId"],
        childColumns = ["userId"],
        onDelete = ForeignKey.CASCADE
    )],
    indices = [Index("userId")]
)
data class MyList (
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val userId: Int,
    val movieTvId: Int,
    val overview: String?,
    val poster_path: String?,
    val premire_date: String?,
    val movieTvName: String?,
    val media_type: String?
)