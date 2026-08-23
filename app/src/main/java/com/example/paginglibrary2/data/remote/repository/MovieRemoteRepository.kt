package com.example.paginglibrary2.data.remote.repository

import com.example.paginglibrary2.data.remote.model.MovieDetailDTO
import com.example.paginglibrary2.data.remote.model.MovieSearchDTO

interface MovieRemoteRepository {

    suspend fun getMovieSearchList(query: String, pageNo : String) : MovieSearchDTO

    suspend fun getMovieDetails(imdbID: String) : MovieDetailDTO
}