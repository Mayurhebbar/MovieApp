package com.example.paginglibrary2.data.remote

import com.example.paginglibrary2.data.network.MovieNetworkService
import com.example.paginglibrary2.data.remote.model.MovieDetailDTO
import com.example.paginglibrary2.data.remote.model.MovieSearchDTO
import com.example.paginglibrary2.data.remote.repository.MovieRemoteRepository
import javax.inject.Inject

class MovieRemoteDataSource @Inject constructor(val movieNetworkService: MovieNetworkService) : MovieRemoteRepository {
    override suspend fun getMovieSearchList(query: String, pageNo : String): MovieSearchDTO {
        return movieNetworkService.getMovieSearchList(query = query, pageNo = pageNo)
    }

    override suspend fun getMovieDetails(imdbID: String): MovieDetailDTO {
        return movieNetworkService.getMovieDetails(imdbID = imdbID)
    }
}