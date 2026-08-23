package com.example.paginglibrary2.utils

import android.transition.Scene
import com.example.paginglibrary2.data.local.entity.MovieDetailEntity

sealed class MovieDetailState{
    object Idle : MovieDetailState()
    object Loading : MovieDetailState()
    data class MovieDetailSuccess(val movieDetailEntity: MovieDetailEntity?) : MovieDetailState()
    data class MovieDetailError(val errorMessage : String) : MovieDetailState()
}

sealed class Screen(val screen : String){
    data object Home : Screen("Home")
    data object Detail : Screen("Detail/{imdbID}"){
        fun createRoute(imdbID : String) = "Detail/$imdbID"
    }
}