package com.example.paginglibrary2.data.remote.model

data class MovieDetailDTO(
    val Actors: String? = null,
    val Awards: String? = null,
    val BoxOffice: String? = null,
    val Country: String? = null,
    val DVD: String? = null,
    val Director: String? = null,
    val Genre: String? = null,
    val Language: String? = null,
    val Metascore: String? = null,
    val Plot: String? = null,
    val Poster: String? = null,
    val Production: String? = null,
    val Rated: String? = null,
    val Ratings: List<RatingDTO>? = null,
    val Released: String,
    val Response: String? = null,
    val Runtime: String? = null,
    val Title: String,
    val Type: String? = null,
    val Website: String? = null,
    val Writer: String? = null,
    val Year: String? = null,
    val imdbID: String,
    val imdbRating: String? = null,
    val imdbVotes: String? = null
)