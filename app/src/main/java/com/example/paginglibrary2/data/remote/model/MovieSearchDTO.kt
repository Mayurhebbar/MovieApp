package com.example.paginglibrary2.data.remote.model

data class MovieSearchDTO(
    val Response: String,
    val Search: List<SearchDTO>?,
    val totalResults: String?
)