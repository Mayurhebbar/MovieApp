package com.example.paginglibrary2.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "movie_search")
data class SearchEntity(
    val Poster: String? = null,
    val Title: String? = null,
    val Type: String? = null,
    val Year: String? = null,
    @PrimaryKey
    val imdbID: String
)