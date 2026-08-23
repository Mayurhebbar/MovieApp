package com.example.paginglibrary2.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity("movie_detail")
data class MovieDetailEntity(
    val Actors: String? = null,
    val Awards: String? = null,
    val BoxOffice: String? = null,
    val Director: String? = null,
    val Genre: String? = null,
    val Language: String? = null,
    val Poster: String? = null,
    val Production: String? = null,
    val Ratings: List<RatingEntity>? = null,
    val Released: String,
    val Response: String? = null,
    val Runtime: String? = null,
    val Title: String,
    val Type: String? = null,
    val Writer: String? = null,
    @PrimaryKey
    val imdbID: String,
    val imdbRating: String? = null,
    val imdbVotes: String? = null
)