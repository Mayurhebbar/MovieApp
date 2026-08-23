package com.example.paginglibrary2.presentation.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.cachedIn
import com.example.paginglibrary2.domain.repository.MovieRepository
import com.example.paginglibrary2.utils.MovieDetailState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MovieViewModel @Inject constructor(
    val movieRepository: MovieRepository
) : ViewModel() {

    private var _movieDetailState = MutableStateFlow<MovieDetailState>(MovieDetailState.Idle)
    val movieDetailState = _movieDetailState.asStateFlow()

    private var _query = MutableStateFlow("")
    val query = _query.asStateFlow()

    @OptIn(FlowPreview::class, ExperimentalCoroutinesApi::class)
    val movieSearchDetail = _query
        .debounce(500)
        .distinctUntilChanged()
        .flatMapLatest { query ->
            movieRepository.getMovieSearchList(query)
        }
        .cachedIn(viewModelScope)

    fun updateQuery(query : String){
        _query.value = query
    }

    fun fetchMovieDetail(imdbID : String){
        _movieDetailState.value = MovieDetailState.Loading
        viewModelScope.launch(Dispatchers.IO) {
            try {
                _movieDetailState.value = MovieDetailState.MovieDetailSuccess(movieRepository.getMovieDetail(imdbID = imdbID))
            } catch (exception : Exception){
                Log.d("MovieViewModel", "Error in Movie Detail : ${exception.message}")
                _movieDetailState.value = MovieDetailState.MovieDetailError(exception.message ?: "Unknown Error")
            }
        }
    }

}