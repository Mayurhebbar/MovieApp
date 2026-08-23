package com.example.paginglibrary2.data.network

import com.example.paginglibrary2.data.remote.model.MovieDetailDTO
import com.example.paginglibrary2.data.remote.model.MovieSearchDTO
import com.example.paginglibrary2.utils.Constants.API_KEY
import retrofit2.http.GET
import retrofit2.http.Query

interface MovieNetworkService {

    //https://www.omdbapi.com/?apikey=2db77176&s=%22avenger%22&page=1
    @GET("/")
    suspend fun getMovieSearchList(
        @Query("apikey") apikey : String = API_KEY,
        @Query("s") query : String,
        @Query("page") pageNo : String
    ) : MovieSearchDTO

    //https://www.omdbapi.com/?i=tt3896198&apikey=2db77176
    @GET("/")
    suspend fun getMovieDetails(
        @Query("apikey") apikey : String = API_KEY,
        @Query("i") imdbID : String
    ) : MovieDetailDTO
}