package com.example.paginglibrary2.domain.model

data class MovieDetail(
    val Actors: String? = null,
    val Awards: String? = null,
    val BoxOffice: String? = null,
    val Director: String? = null,
    val Genre: String? = null,
    val Language: String? = null,
    val Poster: String? = null,
    val Production: String? = null,
    val Ratings: List<Rating>? = null,
    val Released: String,
    val Response: String? = null,
    val Runtime: String? = null,
    val Title: String,
    val Type: String? = null,
    val Writer: String? = null,
    val imdbID: String,
    val imdbRating: String? = null,
    val imdbVotes: String? = null
)
